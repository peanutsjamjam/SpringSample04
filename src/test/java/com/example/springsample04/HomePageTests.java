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
 * トップページと test01 のページが表示されることを確かめる。
 */
@SpringBootTest
@AutoConfigureMockMvc
class HomePageTests {

	@Autowired
	MockMvc mockMvc;

	@Test
	void トップページに各ページへのリンクがある() throws Exception {
		mockMvc.perform(get("/"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("href=\"/test01\"")))
				.andExpect(content().string(containsString("href=\"/test02\"")));
	}

	@Test
	void test01のページが表示される() throws Exception {
		mockMvc.perform(get("/test01"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("test01")));
	}

	@Test
	void test01を開いたときは合計の欄が空で表示される() throws Exception {
		mockMvc.perform(get("/test01"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("name=\"tx_num1\"")))
				.andExpect(content().string(containsString("<textarea id=\"tx_sum\" rows=\"1\" readonly></textarea>")));
	}

	@Test
	void test01で2つの数を送信すると合計が表示される() throws Exception {
		mockMvc.perform(post("/test01").param("tx_num1", "12").param("tx_num2", "30"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("<textarea id=\"tx_sum\" rows=\"1\" readonly>42</textarea>")))
				.andExpect(content().string(containsString("value=\"12\"")))
				.andExpect(content().string(containsString("value=\"30\"")));
	}

	@Test
	void test01で空欄は0として計算される() throws Exception {
		mockMvc.perform(post("/test01").param("tx_num1", "").param("tx_num2", "-5"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("<textarea id=\"tx_sum\" rows=\"1\" readonly>-5</textarea>")));
	}

	@Test
	void test01にsubのfragmentが取り込まれる() throws Exception {
		mockMvc.perform(get("/test01"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("sub01.html の fragment")));
	}

}
