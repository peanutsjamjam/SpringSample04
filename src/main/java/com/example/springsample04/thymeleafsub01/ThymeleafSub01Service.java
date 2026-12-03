package com.example.springsample04.thymeleafsub01;

import org.springframework.stereotype.Service;

/**
 * 子画面（thymeleaf-sub01）の処理。
 * 本物のアプリなら、ここから Mapper を呼んでデータベースを読み書きする。
 */
@Service
public class ThymeleafSub01Service {

	/** 子画面を最初に表示するときの値。 */
	public ThymeleafSub01Form initialForm() {
		return new ThymeleafSub01Form("Taro", "Yamada");
	}

	/** 入力チェックを通った値を登録する。今は何も保存せず、表示用のメッセージを返すだけ。 */
	public String register(ThymeleafSub01Form form) {
		return form.getTx_fname() + " " + form.getTx_lname() + " を登録しました";
	}

}
