package com.example.springsample04.thymeleaftest01;

import org.springframework.stereotype.Service;

/**
 * thymeleaf-test01 のページの処理（計算）。
 */
@Service
public class ThymeleafTest01Service {

	/**
	 * 2 つの数の合計を返す。空欄（null）は 0 として扱う。
	 * int どうしの足し算は約 21 億を超えるとあふれるので、long にしてから足している。
	 */
	public long add(Integer num1, Integer num2) {
		long a = (num1 != null) ? num1 : 0;
		long b = (num2 != null) ? num2 : 0;
		return a + b;
	}

}
