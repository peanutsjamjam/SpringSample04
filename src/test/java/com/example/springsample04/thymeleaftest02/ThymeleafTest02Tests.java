package com.example.springsample04.thymeleaftest02;

import static org.hamcrest.Matchers.containsString;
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
 * thymeleaf-test02（掛け算のページ）の表示と計算を確かめる。
 */
@SpringBootTest
@AutoConfigureMockMvc
class ThymeleafTest02Tests {

	@Autowired
	MockMvc mockMvc;

	@Test
	void 開いたときは積の欄が空で表示される() throws Exception {
		mockMvc.perform(get("/thymeleaf-test02"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("name=\"tx_num1\"")))
				.andExpect(content().string(containsString("<textarea id=\"tx_product\" rows=\"1\" readonly></textarea>")));
	}

	@Test
	void 二つの数を送信すると積が表示される() throws Exception {
		mockMvc.perform(post("/thymeleaf-test02").param("tx_num1", "12").param("tx_num2", "30"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("<textarea id=\"tx_product\" rows=\"1\" readonly>360</textarea>")))
				.andExpect(content().string(containsString("value=\"12\"")))
				.andExpect(content().string(containsString("value=\"30\"")));
	}

	@Test
	void intの範囲を超える積も正しく計算される() throws Exception {
		mockMvc.perform(post("/thymeleaf-test02").param("tx_num1", "100000").param("tx_num2", "100000"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("readonly>10000000000</textarea>")));
	}

	@Test
	void 子画面のfragmentが取り込まれて最初の値が入っている() throws Exception {
		mockMvc.perform(get("/thymeleaf-test02"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("id=\"thymeleafSub01Form\"")))
				.andExpect(content().string(containsString("value=\"Taro\"")))
				.andExpect(content().string(containsString("value=\"Yamada\"")));
	}

	@Test
	void 計算した後の画面にも子画面のfragmentが表示される() throws Exception {
		mockMvc.perform(post("/thymeleaf-test02").param("tx_num1", "2").param("tx_num2", "3"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("id=\"thymeleafSub01Form\"")));
	}

}
