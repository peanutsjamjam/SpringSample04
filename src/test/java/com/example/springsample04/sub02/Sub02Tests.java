package com.example.springsample04.sub02;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

/**
 * 子画面（sub02）の表示と、三角形の面積の計算、入力チェックを確かめる。
 */
@SpringBootTest
@AutoConfigureMockMvc
class Sub02Tests {

	private static final String EMPTY_AREA = "<textarea id=\"tx_subArea\" rows=\"1\" readonly></textarea>";

	@Autowired
	MockMvc mockMvc;

	@Test
	void test01の画面に子画面のformが空の入力欄とボタンつきで表示される() throws Exception {
		mockMvc.perform(get("/test01"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("id=\"tx_subBase\" name=\"tx_base\" value=\"\"")))
				.andExpect(content().string(containsString("id=\"tx_subHeight\" name=\"tx_height\" value=\"\"")))
				.andExpect(content().string(containsString("<button type=\"submit\">面積の計算</button>")))
				.andExpect(content().string(containsString(EMPTY_AREA)));
	}

	@Test
	void test02の画面には取り込まれていない() throws Exception {
		mockMvc.perform(get("/test02"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("id=\"sub01\"")))
				.andExpect(content().string(not(containsString("id=\"sub02\""))));
	}

	@Test
	void Sub02Adviceはtest01のときだけ動く() throws Exception {
		// model().attributeExists … コントローラが終わった時点の model に、その名前のものが入っているか。
		mockMvc.perform(get("/test01")).andExpect(model().attributeExists("sub01Form", "sub02Form"));
		mockMvc.perform(get("/test02")).andExpect(model().attributeExists("sub01Form"))
				.andExpect(model().attributeDoesNotExist("sub02Form"));
		mockMvc.perform(get("/")).andExpect(model().attributeExists("sub01Form"))
				.andExpect(model().attributeDoesNotExist("sub02Form"));
	}

	@Test
	void 底辺と高さを送信すると面積が表示される() throws Exception {
		mockMvc.perform(post("/sub02").param("tx_base", "3").param("tx_height", "4"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("readonly>6</textarea>")))
				.andExpect(content().string(containsString("value=\"3\"")))
				.andExpect(content().string(containsString("value=\"4\"")));
	}

	@Test
	void 小数でも計算できる() throws Exception {
		mockMvc.perform(post("/sub02").param("tx_base", "2.5").param("tx_height", "3"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("readonly>3.75</textarea>")));
		mockMvc.perform(post("/sub02").param("tx_base", "0.1").param("tx_height", "0.2"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("readonly>0.01</textarea>")));
		mockMvc.perform(post("/sub02").param("tx_base", "20").param("tx_height", "10.0"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("readonly>100</textarea>")));
	}

	@Test
	void 空欄で送信するとその欄のエラーメッセージが出て面積は空のまま() throws Exception {
		mockMvc.perform(post("/sub02").param("tx_base", "").param("tx_height", "4"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("底辺を入力してください")))
				.andExpect(content().string(not(containsString("高さを入力してください"))))
				.andExpect(content().string(containsString(EMPTY_AREA)));
	}

	@Test
	void ゼロや負の数はエラーになる() throws Exception {
		mockMvc.perform(post("/sub02").param("tx_base", "0").param("tx_height", "-4"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("底辺は 0 より大きい数を入力してください")))
				.andExpect(content().string(containsString("高さは 0 より大きい数を入力してください")))
				.andExpect(content().string(containsString(EMPTY_AREA)));
	}

	@Test
	void 数字でない値はエラーになる() throws Exception {
		mockMvc.perform(post("/sub02").param("tx_base", "abc").param("tx_height", "4"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("数字を入力してください")))
				.andExpect(content().string(not(containsString("Failed to convert"))))
				.andExpect(content().string(containsString(EMPTY_AREA)));
	}

	@Test
	void 送信の結果は子画面のfragmentだけが返る() throws Exception {
		mockMvc.perform(post("/sub02").param("tx_base", "3").param("tx_height", "4"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("<div id=\"sub02\" class=\"sub-fragment\">")))
				.andExpect(content().string(not(containsString("<html"))))
				.andExpect(content().string(not(containsString("id=\"sub01\""))));
	}

}
