package com.example.springsample04.thymeleafsub01;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

/**
 * 子画面（thymeleaf-sub01）の表示と、入力チェックを確かめる。
 */
@SpringBootTest
@AutoConfigureMockMvc
class ThymeleafSub01Tests {

	@Autowired
	MockMvc mockMvc;

	@Test
	void 親の画面に子画面のformが最初の値つきで表示される() throws Exception {
		mockMvc.perform(get("/thymeleaf-test01"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("id=\"tx_subFname\"")))
				.andExpect(content().string(containsString("value=\"Taro\"")))
				.andExpect(content().string(containsString("value=\"Yamada\"")));
	}

	@Test
	void メッセージの場所は最初から空で表示される() throws Exception {
		mockMvc.perform(get("/thymeleaf-test01"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("<p class=\"message\" id=\"thymeleafSub01Message\"></p>")));
	}

	@Test
	void 空欄で送信するとその欄のエラーメッセージが出る() throws Exception {
		mockMvc.perform(post("/thymeleaf-sub01").param("tx_fname", "").param("tx_lname", "Yamada"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("first name を入力してください")))
				.andExpect(content().string(not(containsString("last name を入力してください"))))
				.andExpect(content().string(not(containsString("登録しました"))));
	}

	@Test
	void 長すぎる値で送信するとエラーメッセージが出る() throws Exception {
		mockMvc.perform(post("/thymeleaf-sub01").param("tx_fname", "Hanako").param("tx_lname", "12345678901"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("last name は 10 文字以内で入力してください")));
	}

	@Test
	void 正しい値で送信すると登録のメッセージが出る() throws Exception {
		mockMvc.perform(post("/thymeleaf-sub01").param("tx_fname", "Hanako").param("tx_lname", "Sato"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("Hanako Sato を登録しました")))
				.andExpect(content().string(containsString("value=\"Hanako\"")));
	}

	@Test
	void 送信の結果は子画面のfragmentだけが返る() throws Exception {
		mockMvc.perform(post("/thymeleaf-sub01").param("tx_fname", "Hanako").param("tx_lname", "Sato"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("id=\"thymeleafSub01\"")))
				.andExpect(content().string(not(containsString("<html"))));
	}

}
