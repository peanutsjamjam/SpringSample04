package com.example.springsample04;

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
 * SpringSample03 の WarekiService が本当に読み込まれて、画面に和暦が出ることを確かめる。
 */
@SpringBootTest
@AutoConfigureMockMvc
class HomePageTests {

	@Autowired
	MockMvc mockMvc;

	@Test
	void 指定した日付が和暦で表示される() throws Exception {
		mockMvc.perform(get("/wareki-test").param("date", "2019-05-01"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("令和1年5月1日")));
	}

	@Test
	void 日付を指定しなくても表示される() throws Exception {
		mockMvc.perform(get("/wareki-test"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("年")));
	}

	@Test
	void トップページに各ページへのリンクがある() throws Exception {
		mockMvc.perform(get("/"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("href=\"/wareki-test\"")))
				.andExpect(content().string(containsString("href=\"/thymeleaf-test01\"")))
				.andExpect(content().string(containsString("href=\"/thymeleaf-test02\"")));
	}

	@Test
	void thymeleafTest01のページが表示される() throws Exception {
		mockMvc.perform(get("/thymeleaf-test01"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("thymeleaf-test01")));
	}

	@Test
	void thymeleafTest01を開いたときは合計の欄が空で表示される() throws Exception {
		mockMvc.perform(get("/thymeleaf-test01"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("name=\"tx_num1\"")))
				.andExpect(content().string(containsString("<textarea id=\"tx_sum\" rows=\"1\" readonly></textarea>")));
	}

	@Test
	void thymeleafTest01で2つの数を送信すると合計が表示される() throws Exception {
		mockMvc.perform(post("/thymeleaf-test01").param("tx_num1", "12").param("tx_num2", "30"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("<textarea id=\"tx_sum\" rows=\"1\" readonly>42</textarea>")))
				.andExpect(content().string(containsString("value=\"12\"")))
				.andExpect(content().string(containsString("value=\"30\"")));
	}

	@Test
	void thymeleafTest01で空欄は0として計算される() throws Exception {
		mockMvc.perform(post("/thymeleaf-test01").param("tx_num1", "").param("tx_num2", "-5"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("<textarea id=\"tx_sum\" rows=\"1\" readonly>-5</textarea>")));
	}

	@Test
	void thymeleafTest01にsubのfragmentが取り込まれる() throws Exception {
		mockMvc.perform(get("/thymeleaf-test01"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("thymeleaf-sub01.html の fragment")));
	}

}
