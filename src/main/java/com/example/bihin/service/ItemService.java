package com.example.bihin.service;

import java.util.List;
import java.util.NoSuchElementException;

import com.example.bihin.domain.Category;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;
import com.example.bihin.repository.LoanRepository;
import com.example.bihin.repository.ReservationRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// 備品に関する業務の入口。Controller は画面のことだけ、Repository は保存のことだけを知る
@Service
@Transactional
public class ItemService {

	private static final Logger log = LoggerFactory.getLogger(ItemService.class);

	private final ItemRepository repository;

	private final CategoryRepository categories;

	private final LoanRepository loans;

	private final ReservationRepository reservations;

	public ItemService(ItemRepository repository, CategoryRepository categories, LoanRepository loans,
			ReservationRepository reservations) {
		this.repository = repository;
		this.categories = categories;
		this.loans = loans;
		this.reservations = reservations;
	}

	// 状態が未指定なら名前だけ、指定があれば名前と状態の両方で絞る
	public Page<Item> search(String q, ItemStatus status, Pageable pageable) {
		// DEBUG: 開発中に流れを追うためのログ。本番（INFO 以上）では出ない
		// 検索語は人が自由に打つ欄なので、そのままは出さない（名前などが入りうる）。長さだけ出す
		log.debug("検索: qLength={} status={} page={}", q == null ? 0 : q.length(), status, pageable.getPageNumber());
		if (status == null) {
			return repository.searchByName(q, pageable);
		}
		return repository.searchByNameAndStatus(q, status, pageable);
	}

	public Item get(Long id) {
		return repository.findByIdWithCategory(id).orElseThrow();
	}

	public List<Category> allCategories() {
		return categories.findAll();
	}

	// 登録・編集・削除は管理者だけ。URL の設定をすり抜けても、ここで止まる
	@PreAuthorize("hasRole('ADMIN')")
	public Item create(String name, String assetCode, Long categoryId, ItemStatus status, String note) {
		if (status == ItemStatus.ON_LOAN) {
			throw new InvalidStatusChangeException("「貸出中」にできるのは、詳細画面の「借りる」だけです");
		}
		// DB の一意制約に当たる前に確かめて、利用者に分かる言葉で返す
		if (repository.existsByAssetCode(assetCode)) {
			throw new DuplicateAssetCodeException(assetCode);
		}
		// 無い番号のカテゴリは「ページが無い」（404）ではなく、カテゴリの欄の入力の誤りとして返す
		Category category = categories.findById(categoryId).orElseThrow(CategoryNotFoundException::new);
		Item item = new Item(name, assetCode, category);
		item.setStatus(status);
		item.setNote(blankToNull(note));
		return repository.save(item);
	}

	// 取り出した Entity を書き換えるだけで、トランザクションの終わりに UPDATE される
	// version: 編集画面を開いたときの版番号。いまの版と違えば、開いている間にほかの人が更新している
	@PreAuthorize("hasRole('ADMIN')")
	public Item update(Long id, String name, String assetCode, Long categoryId, ItemStatus status, String note,
			Long version) {
		Item item = get(id);
		// 古い画面の内容で上書きしない（後から保存した人が、先に保存した人の変更を黙って消すのを防ぐ）。
		// 同じ瞬間に2人が保存したときは、ここを両方が通っても、確定のときに @Version が片方を失敗させる。
		// 版番号を付けずに直接送られた更新（version が null）も、同じ扱いで断る
		if (!item.getVersion().equals(version)) {
			throw new ObjectOptimisticLockingFailureException(Item.class, id);
		}
		checkStatusChange(item.getStatus(), status);
		if (repository.existsByAssetCodeAndIdNot(assetCode, id)) {
			throw new DuplicateAssetCodeException(assetCode);
		}
		item.setName(name);
		item.setAssetCode(assetCode);
		item.setCategory(categories.findById(categoryId).orElseThrow(CategoryNotFoundException::new));
		item.setStatus(status);
		item.setNote(blankToNull(note));
		return item;
	}

	// 備考の欄を空のまま送ると、空の文字（""）が届く。「書いていない」は null にそろえて保存する
	private String blankToNull(String note) {
		return note == null || note.isBlank() ? null : note;
	}

	// 編集画面で変えてよい状態は「利用可能 → 廃棄」だけ。貸出中との行き来は「借りる」「返却する」が受け持つ
	private void checkStatusChange(ItemStatus current, ItemStatus next) {
		if (current == next) {
			return;
		}
		if (current == ItemStatus.ON_LOAN) {
			throw new InvalidStatusChangeException("貸出中の備品の状態は、編集では変えられません（返却すると利用可能に戻ります）");
		}
		if (current == ItemStatus.RETIRED) {
			throw new InvalidStatusChangeException("廃棄済みの備品は、ほかの状態に戻せません");
		}
		if (next == ItemStatus.ON_LOAN) {
			throw new InvalidStatusChangeException("「貸出中」にできるのは、詳細画面の「借りる」だけです");
		}
	}

	@PreAuthorize("hasRole('ADMIN')")
	public void delete(Long id) {
		// deleteById は、無い番号でも何も言わない。無い番号は「見つからない」（404）として返す
		if (!repository.existsById(id)) {
			throw new NoSuchElementException();
		}
		// 貸出や予約から参照されている備品を消すと、DB の外部キー制約でエラーになる。先に確かめる
		if (loans.existsByItemId(id) || reservations.existsByItemId(id)) {
			throw new ItemInUseException();
		}
		repository.deleteById(id);
	}

}
