package com.example.bihin.config;

import java.util.UUID;

import com.example.bihin.domain.AppUser;
import com.example.bihin.domain.Category;
import com.example.bihin.domain.Item;
import com.example.bihin.repository.AppUserRepository;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

// 起動時に固定のデータを入れる
@Component
public class DataInitializer implements CommandLineRunner {

	private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

	private final ItemRepository items;

	private final CategoryRepository categories;

	private final AppUserRepository users;

	private final PasswordEncoder passwordEncoder;

	private final String initialPassword;

	private final Environment environment;

	// @Value: application.properties の app.initial-password（＝環境変数 APP_PASSWORD）を受け取る
	// Environment: いま有効なプロファイル（dev か prod か）を調べるのに使う
	public DataInitializer(ItemRepository items, CategoryRepository categories, AppUserRepository users,
			PasswordEncoder passwordEncoder, @Value("${app.initial-password:}") String initialPassword,
			Environment environment) {
		this.items = items;
		this.categories = categories;
		this.users = users;
		this.passwordEncoder = passwordEncoder;
		this.initialPassword = initialPassword;
		this.environment = environment;
	}

	@Override
	public void run(String... args) {
		saveUsers();
		// カテゴリは、名前ごとに「無ければ作る」。備品を全部消した DB にもカテゴリは残っているので、
		// 「備品が無ければカテゴリも入れる」と書くと、同じ名前を二重に入れようとして起動が止まる
		Category video = category("映像機器");
		Category camera = category("撮影機材");
		Category tool = category("工具");

		// 備品は、1件も無いときだけ入れる
		if (items.count() > 0) {
			return;
		}
		items.save(new Item("プロジェクター", "PJ-001", video));
		items.save(new Item("デジタルカメラ", "CAM-001", camera));
		items.save(new Item("電動ドライバー", "TOOL-001", tool));
		items.save(new Item("三脚", "CAM-002", camera));
	}

	// いなければ作る（利用者の saveUser と同じ考え方）
	private Category category(String name) {
		return categories.findByName(name).orElseGet(() -> categories.save(new Category(name)));
	}

	// 初期の利用者3人。パスワードはコードに書かず、起動時に環境変数から受け取る
	private void saveUsers() {
		String password = initialPassword;
		if (password.isBlank() && environment.matchesProfiles("prod")) {
			// 本番では、パスワードを自動で作らない・ログにも出さない。利用者には触らず、設定を促すだけ
			log.warn("APP_PASSWORD が設定されていません。初期の利用者は作成・更新しません。"
					+ "公開先の環境変数に APP_PASSWORD を設定して、起動し直してください");
			return;
		}
		if (password.isBlank()) {
			// 未設定なら、起動のたびにランダムな値を作って端末に1回だけ出す（開発用）
			password = UUID.randomUUID().toString();
			// パスワードをログに出すのは、開発用（dev）のこの1か所だけ。本番では上の分岐で止まり、ここへは来ない
			log.warn("APP_PASSWORD が未設定のため、初期の利用者のパスワードを自動で作りました: {}", password);
		}
		saveUser("admin", "管理者", "ADMIN", password);
		saveUser("sato", "佐藤", "USER", password);
		saveUser("tanaka", "田中", "USER", password);
	}

	// いなければ作る。パスワードは起動のたびに、ハッシュにして入れ直す
	private void saveUser(String username, String displayName, String role, String password) {
		AppUser user = users.findByUsername(username)
			.orElseGet(() -> new AppUser(username, displayName, role));
		user.setPasswordHash(passwordEncoder.encode(password));
		users.save(user);
	}

}
