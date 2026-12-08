package com.example.springsample04.sub01;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * 子画面（sub01）の form の送信を受け取るコントローラ。
 *
 * 子画面は、どの親の画面から th:replace で取り込まれるかを知らない。
 * そこで、送信の結果としては親の画面全体ではなく、子画面の fragment だけを返す。
 * ブラウザ側では static/sub01.js が、返ってきた fragment で子画面の部分だけを差し替える。
 */
@Controller
public class Sub01Controller {

	private final Sub01Service service;

	public Sub01Controller(Sub01Service service) {
		this.service = service;
	}

	// @Validated … form の @NotBlank などのルールで入力チェックをする。
	// @ModelAttribute("sub01Form") … 送信された値を form に入れ、この名前で model にも入れる。
	//   名前は sub01.html の th:object="${sub01Form}" と合わせる。
	// BindingResult … 入力チェックの結果。必ず form の引数のすぐ後ろに書く。
	//   th:errors は、model に入っているこの結果を見て、欄ごとのメッセージを出す。
	@PostMapping("/sub01")
	public String createFullName(
			@Validated @ModelAttribute("sub01Form") Sub01Form form,
			BindingResult bindingResult,
			Model model) {
		if (!bindingResult.hasErrors()) {
			String fullName = service.createFullName(form);
			int count = service.countFullName(fullName);
			model.addAttribute("sub01Message", "フルネームは " + fullName + "（" + count + " 文字）です");
		}
		// 「テンプレート名 :: fragment 名」を返すと、その fragment の部分だけが HTML になる。
		return "sub01 :: sub";
	}

}
