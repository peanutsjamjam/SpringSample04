package com.example.springsample04.sub01;

import org.springframework.stereotype.Service;

/**
 * 子画面（sub01）の処理。
 * 本物のアプリなら、ここから Mapper を呼んでデータベースを読み書きする。
 */
@Service
public class Sub01Service {

	/** 子画面を最初に表示するときの値。 */
	public Sub01Form initialForm() {
		return new Sub01Form("Taro", "Yamada");
	}

	/** フルネームを作る。first name と last name を、空白なしでつなげる。 */
	public String createFullName(Sub01Form form) {
		return form.getTx_fname() + form.getTx_lname();
	}

	/**
	 * フルネームの文字数を数える。
	 * length() だと一部の漢字や絵文字を 2 と数えてしまうので、codePointCount で 1 文字ずつ数える。
	 */
	public int countFullName(String fullName) {
		return fullName.codePointCount(0, fullName.length());
	}

}
