package com.example.springsample04.thymeleaftest02;

/**
 * thymeleaf-test02.html の form（th:object="${thymeleafTest02Form}"）で入力する 2 つの数。
 * テンプレートでは *{tx_num1}、*{tx_num2} で取り出す。
 *
 * 送信された値は、Spring が setter で入れる（文字列 "12" は Integer の 12 に直してくれる）。
 * 空欄のまま送信されたときは null になる。
 */
public class ThymeleafTest02Form {

	private Integer tx_num1;

	private Integer tx_num2;

	public Integer getTx_num1() {
		return tx_num1;
	}

	public void setTx_num1(Integer tx_num1) {
		this.tx_num1 = tx_num1;
	}

	public Integer getTx_num2() {
		return tx_num2;
	}

	public void setTx_num2(Integer tx_num2) {
		this.tx_num2 = tx_num2;
	}

}
