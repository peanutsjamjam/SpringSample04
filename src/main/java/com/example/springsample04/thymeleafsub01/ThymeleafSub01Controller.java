package com.example.springsample04.thymeleafsub01;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * 子画面（thymeleaf-sub01）の form の送信を受け取るコントローラ。
 *
 * 子画面は、どの親の画面から th:replace で取り込まれるかを知らない。
 * そこで、送信の結果としては親の画面全体ではなく、子画面の fragment だけを返す。
 * ブラウザ側では static/thymeleaf-sub01.js が、返ってきた fragment で子画面の部分だけを差し替える。
 */
@Controller
public class ThymeleafSub01Controller {

	private final ThymeleafSub01Service service;

	public ThymeleafSub01Controller(ThymeleafSub01Service service) {
		this.service = service;
	}

	// @Validated … form の @NotBlank などのルールで入力チェックをする。
	// @ModelAttribute("thymeleafSub01Form") … 送信された値を form に入れ、この名前で model にも入れる。
	//   名前は thymeleaf-sub01.html の th:object="${thymeleafSub01Form}" と合わせる。
	// BindingResult … 入力チェックの結果。必ず form の引数のすぐ後ろに書く。
	//   th:errors は、model に入っているこの結果を見て、欄ごとのメッセージを出す。
	@PostMapping("/thymeleaf-sub01")
	public String register(
			@Validated @ModelAttribute("thymeleafSub01Form") ThymeleafSub01Form form,
			BindingResult bindingResult,
			Model model) {
		if (!bindingResult.hasErrors()) {
			model.addAttribute("thymeleafSub01Message", service.register(form));
		}
		// 「テンプレート名 :: fragment 名」を返すと、その fragment の部分だけが HTML になる。
		return "thymeleaf-sub01 :: sub";
	}

}
