package com.example.springsample04.thymeleaftest02;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * thymeleaf-test02 のページのコントローラ。
 *
 * 子画面（sub）の form の値は、ここでは入れない（thymeleafsub01 パッケージの ThymeleafSub01Advice が入れる）。
 */
@Controller
public class ThymeleafTest02Controller {

	// 計算をする部品。Spring がコンストラクタの引数に渡してくれる。
	private final ThymeleafTest02Service service;

	public ThymeleafTest02Controller(ThymeleafTest02Service service) {
		this.service = service;
	}

	// http://localhost:8084/thymeleaf-test02 を開いたときに呼ばれる。templates/thymeleaf-test02.html を表示する。
	// 空の form を model に入れる（入力欄は空で表示される）。
	// テンプレートの form に th:object="${thymeleafTest02Form}" と書くと、
	// その form の中の *{tx_num1} は、このオブジェクトの tx_num1 になる。
	@GetMapping("/thymeleaf-test02")
	public String index(Model model) {
		model.addAttribute("thymeleafTest02Form", new ThymeleafTest02Form());
		return "thymeleaf-test02";
	}

	// 「計算」ボタンで form が送信されたときに呼ばれる。
	// @ModelAttribute("thymeleafTest02Form") … 送信された tx_num1・tx_num2 を form に入れ、
	//   この名前で model にも入れる（入力した値が、結果の画面の入力欄に残る）。
	// 積はサービスで計算し、product という名前で model に入れて、同じ画面をもう一度表示する。
	@PostMapping("/thymeleaf-test02")
	public String multiply(@ModelAttribute("thymeleafTest02Form") ThymeleafTest02Form form, Model model) {
		model.addAttribute("product", service.multiply(form.getTx_num1(), form.getTx_num2()));
		return "thymeleaf-test02";
	}

}
