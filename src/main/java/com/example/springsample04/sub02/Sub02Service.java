package com.example.springsample04.sub02;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

/**
 * 子画面（sub02）の処理（計算）。
 */
@Service
public class Sub02Service {

	private static final BigDecimal HALF = new BigDecimal("0.5");

	/** 子画面を最初に表示するときの値。入力欄は空にしておく。 */
	public Sub02Form initialForm() {
		return new Sub02Form();
	}

	/**
	 * 三角形の面積（底辺 × 高さ ÷ 2）を返す。
	 * 2 で割るかわりに 0.5 を掛けている（BigDecimal の掛け算は、必ず割り切れた正確な値になる）。
	 */
	public BigDecimal triangleArea(BigDecimal base, BigDecimal height) {
		return base.multiply(height).multiply(HALF);
	}

}
