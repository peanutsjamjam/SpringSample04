package com.example.springsample04.sub02;

import java.math.BigDecimal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * 子画面（sub02）の form の送信を受け取るコントローラ。
 *
 * sub01 と同じく、送信の結果としては子画面の fragment だけを返す。
 * ブラウザ側では static/sub02.js が、返ってきた fragment で子画面の部分だけを差し替える。
 */
@Controller
public class Sub02Controller {

	private final Sub02Service service;

	public Sub02Controller(Sub02Service service) {
		this.service = service;
	}

	// 「面積の計算」ボタンで form が送信されたときに呼ばれる。
	// 入力チェックを通ったときだけ、サービスで面積を計算し、sub02Area という名前で model に入れる。
	@PostMapping("/sub02")
	public String calculateArea(
			@Validated @ModelAttribute("sub02Form") Sub02Form form,
			BindingResult bindingResult,
			Model model) {
		if (!bindingResult.hasErrors()) {
			BigDecimal area = service.triangleArea(form.getTx_base(), form.getTx_height());
			// stripTrailingZeros … 6.00 のような末尾の 0 を取る。
			// toPlainString … 1E+2 のような書き方にせず、100 のようにふつうの数字で書く。
			model.addAttribute("sub02Area", area.stripTrailingZeros().toPlainString());
		}
		return "sub02 :: sub";
	}

}
