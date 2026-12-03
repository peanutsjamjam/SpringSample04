package com.example.springsample04;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.springsample03.WarekiService;

@Controller
public class HomeController {

	// SpringSample03 で作った部品。Spring がコンストラクタの引数に渡してくれる。
	private final WarekiService warekiService;

	public HomeController(WarekiService warekiService) {
		this.warekiService = warekiService;
	}

	// http://localhost:8084/ で呼ばれる。templates/index.html を表示する。
	// 各ページへのリンクを並べただけのページ。
	@GetMapping("/")
	public String index() {
		return "index";
	}

	// http://localhost:8084/wareki-test で呼ばれる。templates/wareki-test.html を表示する。
	// 日付を指定しなければ今日の日付を使う。 例: http://localhost:8084/wareki-test?date=2019-05-01
	@GetMapping("/wareki-test")
	public String warekiTest(
			@RequestParam(name = "date", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
			Model model) {
		LocalDate target = (date != null) ? date : LocalDate.now();
		model.addAttribute("date", target);
		String s = warekiService.toWareki(target);
		model.addAttribute("wareki", s);
		model.addAttribute("foo", warekiService.foo(s));
		return "wareki-test";
	}

}
