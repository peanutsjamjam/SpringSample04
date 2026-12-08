package com.example.springsample04;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	// http://localhost:8084/ で呼ばれる。templates/index.html を表示する。
	// 各ページへのリンクを並べただけのページ。
	@GetMapping("/")
	public String index() {
		return "index";
	}

}
