package com.example.bihin.config;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import com.example.bihin.domain.AppUser;
import com.example.bihin.repository.AppUserRepository;
import com.example.bihin.repository.CategoryRepository;
import com.example.bihin.repository.ItemRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.mock.env.MockEnvironment;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

// 初期の利用者の作り方（本番と開発の違い）。Spring を起動せず、DataInitializer を直接動かす
// OutputCaptureExtension: 端末への出力を捕まえて、中身を確かめられるようにする
@ExtendWith(OutputCaptureExtension.class)
class DataInitializerTest {

	ItemRepository items = mock(ItemRepository.class);

	CategoryRepository categories = mock(CategoryRepository.class);

	AppUserRepository users = mock(AppUserRepository.class);

	PasswordEncoder encoder = new BCryptPasswordEncoder();

	DataInitializer initializer(String password, String profile) {
		// 備品はすでにある（＝備品とカテゴリの投入はしない）ことにして、利用者の部分だけを見る
		when(items.count()).thenReturn(4L);
		when(users.findByUsername(any())).thenReturn(Optional.empty());
		MockEnvironment environment = new MockEnvironment();
		environment.setActiveProfiles(profile);
		return new DataInitializer(items, categories, users, encoder, password, environment);
	}

	@Test
	void 本番でAPP_PASSWORDが無ければ利用者に触らずパスワードも出力しない(CapturedOutput output) {
		initializer("", "prod").run();

		verify(users, never()).save(any());
		assertThat(output.getOut()).contains("APP_PASSWORD が設定されていません");
		assertThat(output.getOut()).doesNotContain("自動で作りました");
	}

	@Test
	void 本番でAPP_PASSWORDがあれば三人をその値で用意し値は出力しない(CapturedOutput output) {
		String password = java.util.UUID.randomUUID().toString();

		initializer(password, "prod").run();

		verify(users, times(3)).save(any(AppUser.class));
		assertThat(output.getOut()).doesNotContain(password);
	}

	@Test
	void 開発でAPP_PASSWORDが無ければランダムな値を作って一回だけ出力する(CapturedOutput output) {
		initializer("", "dev").run();

		verify(users, times(3)).save(any(AppUser.class));
		assertThat(output.getOut()).containsOnlyOnce("自動で作りました");
	}

}
