package com.example.springsample04.test02;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * test02 のページのコントローラ。
 *
 * 子画面（sub）の form の値は、ここでは入れない（sub01 パッケージの Sub01Advice が入れる）。
 */
@Controller
public class Test02Controller {

	// 計算をする部品。Spring がコンストラクタの引数に渡してくれる。
	private final Test02Service service;

	public Test02Controller(Test02Service service) {
		this.service = service;
	}

	// http://localhost:8084/test02 を開いたときに呼ばれる。templates/test02.html を表示する。
	// 空の form を model に入れる（入力欄は空で表示される）。
	// テンプレートの form に th:object="${test02Form}" と書くと、
	// その form の中の *{tx_num1} は、このオブジェクトの tx_num1 になる。
	@GetMapping("/test02")
	public String index(Model model) {
		model.addAttribute("test02Form", new Test02Form());
		return "test02";
	}

	// 「計算」ボタンで form が送信されたときに呼ばれる。
	// @ModelAttribute("test02Form") … 送信された tx_num1・tx_num2 を form に入れ、
	//   この名前で model にも入れる（入力した値が、結果の画面の入力欄に残る）。
	// 積はサービスで計算し、product という名前で model に入れて、同じ画面をもう一度表示する。
	@PostMapping("/test02")
	public String multiply(@ModelAttribute("test02Form") Test02Form form, Model model) {
		model.addAttribute("product", service.multiply(form.getTx_num1(), form.getTx_num2()));
		return "test02";
	}

}
