package com.example.bihin;

import java.time.LocalDate;
import java.util.List;

import com.example.bihin.domain.AdminUser;
import com.example.bihin.domain.Item;
import com.example.bihin.domain.ItemStatus;
import com.example.bihin.domain.Loan;
import com.example.bihin.domain.User;
import com.example.bihin.repository.ItemRepository;
import com.example.bihin.repository.LoanRepository;
import com.example.bihin.repository.ReservationRepository;
import com.example.bihin.repository.UserRepository;
import com.example.bihin.service.ItemNotAvailableException;
import com.example.bihin.service.ItemReservedException;
import com.example.bihin.service.LoanService;
import com.example.bihin.service.ReservationService;
import com.example.bihin.service.ReturnNotAllowedException;

public class Main {

    public static void main(String[] args) {
        // 置き場所と、ルールを守るクラスを用意する
        ItemRepository items = new ItemRepository();
        UserRepository users = new UserRepository();
        LoanRepository loans = new LoanRepository();
        ReservationRepository reservations = new ReservationRepository();
        LoanService loanService =
                new LoanService(loans, items, users, reservations);
        ReservationService reservationService =
                new ReservationService(reservations, items, users);

        // 備品4件と利用者3人を登録する
        Item projector = items.save(new Item("プロジェクター", "映像機器", 48000, ItemStatus.ON_LOAN));
        Item camera = items.save(new Item("デジタルカメラ", "撮影機材", 65000, ItemStatus.ON_LOAN));
        Item driver = items.save(new Item("電動ドライバー", "工具", 12000, ItemStatus.AVAILABLE));
        Item tripod = items.save(new Item("三脚", "撮影機材", 8000, ItemStatus.AVAILABLE));
        User admin = users.save(new AdminUser("admin", "管理者"));
        User sato = users.save(new User("sato", "佐藤"));
        User tanaka = users.save(new User("tanaka", "田中"));

        List<Item> all = List.of(projector, camera, driver, tripod);
        show(all);

        // 結果が毎回同じになるように、今日を 2026/10/07 に決めておく
        LocalDate today = LocalDate.of(2026, 10, 7);
        Long tripodId = tripod.getId();

        // 田中さんが、三脚を 10/10〜10/12 で予約する
        reservationService.reserve(tripodId, tanaka.getId(),
                LocalDate.of(2026, 10, 10), LocalDate.of(2026, 10, 12), today);
        System.out.println("田中さんが三脚を予約しました");

        // 佐藤さんが、期限を決めずに借りる（今日から7日 = 10/14 まで）→ 予約と重なる
        try {
            loanService.borrow(tripodId, sato.getId(), null, today);
        } catch (ItemReservedException e) {
            System.out.println("佐藤さん：" + e.getMessage());
        }

        // 期限を 10/09 にすれば、予約の前に返せるので借りられる
        Loan loan = loanService.borrow(tripodId, sato.getId(),
                LocalDate.of(2026, 10, 9), today);
        System.out.println("佐藤さんが三脚を借りました（三脚は"
                + textOf(tripod.getStatus()) + "）");

        // 貸出中の三脚は、田中さんには借りられない
        try {
            loanService.borrow(tripodId, tanaka.getId(), null, today);
        } catch (ItemNotAvailableException e) {
            System.out.println("田中さん：" + e.getMessage());
        }

        // 返せるのは、借りた本人か管理者だけ
        try {
            loanService.giveBack(loan.getId(), tanaka, today);
        } catch (ReturnNotAllowedException e) {
            System.out.println("田中さん：" + e.getMessage());
        }
        loanService.giveBack(loan.getId(), admin, today);
        System.out.println("管理者が三脚の返却を受け付けました（三脚は"
                + textOf(tripod.getStatus()) + "）");
    }

    static void show(List<Item> items) {
        System.out.println("備品一覧（" + items.size() + "件）");
        for (Item item : items) {
            System.out.println(item.getId() + " " + item
                    + "：" + textOf(item.getStatus()));
        }
    }

    static String textOf(ItemStatus status) {
        return switch (status) {
            case AVAILABLE -> "利用可能";
            case ON_LOAN -> "貸出中";
            case RETIRED -> "廃棄済み";
        };
    }

}
