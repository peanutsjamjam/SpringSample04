package com.example.springsample04.thymeleaftest02;

import org.springframework.stereotype.Service;

/**
 * thymeleaf-test02 のページの処理（計算）。
 */
@Service
public class ThymeleafTest02Service {

	/**
	 * 2 つの数の積（掛け算の結果）を返す。空欄（null）は 0 として扱う。
	 * int どうしの掛け算は約 21 億を超えるとあふれるので、long にしてから掛けている。
	 */
	public long multiply(Integer num1, Integer num2) {
		long a = (num1 != null) ? num1 : 0;
		long b = (num2 != null) ? num2 : 0;
		return a * b;
	}

}
