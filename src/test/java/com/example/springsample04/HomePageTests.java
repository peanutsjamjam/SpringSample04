package com.example.springsample04;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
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
		mockMvc.perform(get("/").param("date", "2019-05-01"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("令和1年5月1日")));
	}

	@Test
	void 日付を指定しなくても表示される() throws Exception {
		mockMvc.perform(get("/"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("年")));
	}

}
