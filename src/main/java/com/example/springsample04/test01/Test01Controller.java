package com.example.springsample04.test01;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * test01 のページのコントローラ。
 *
 * 子画面（sub）の form の値は、ここでは入れない（sub01 パッケージの Sub01Advice が入れる）。
 */
@Controller
public class Test01Controller {

	// 計算をする部品。Spring がコンストラクタの引数に渡してくれる。
	private final Test01Service service;

	public Test01Controller(Test01Service service) {
		this.service = service;
	}

	// http://localhost:8084/test01 を開いたときに呼ばれる。templates/test01.html を表示する。
	// 空の form を model に入れる（入力欄は空で表示される）。
	// テンプレートの form に th:object="${test01Form}" と書くと、
	// その form の中の *{tx_num1} は、このオブジェクトの tx_num1 になる。
	@GetMapping("/test01")
	public String index(Model model) {
		model.addAttribute("test01Form", new Test01Form());
		return "test01";
	}

	// 「計算」ボタンで form が送信されたときに呼ばれる。
	// @ModelAttribute("test01Form") … 送信された tx_num1・tx_num2 を form に入れ、
	//   この名前で model にも入れる（入力した値が、結果の画面の入力欄に残る）。
	// 合計はサービスで計算し、sum という名前で model に入れて、同じ画面をもう一度表示する。
	@PostMapping("/test01")
	public String add(@ModelAttribute("test01Form") Test01Form form, Model model) {
		model.addAttribute("sum", service.add(form.getTx_num1(), form.getTx_num2()));
		return "test01";
	}

}
