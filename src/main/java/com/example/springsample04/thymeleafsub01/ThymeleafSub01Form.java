package com.example.springsample04.thymeleafsub01;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * thymeleaf-sub01.html の form（th:object="${thymeleafSub01Form}"）の入力値と、入力チェックのルール。
 *
 * th:field を使うので、record ではなく getter / setter のあるクラスにしている
 * （送信された値を Spring が setter で入れる）。
 */
public class ThymeleafSub01Form {

	@NotBlank(message = "first name を入力してください")
	@Size(max = 10, message = "first name は {max} 文字以内で入力してください")
	private String tx_fname;

	@NotBlank(message = "last name を入力してください")
	@Size(max = 10, message = "last name は {max} 文字以内で入力してください")
	private String tx_lname;

	public ThymeleafSub01Form() {
	}

	public ThymeleafSub01Form(String tx_fname, String tx_lname) {
		this.tx_fname = tx_fname;
		this.tx_lname = tx_lname;
	}

	public String getTx_fname() {
		return tx_fname;
	}

	public void setTx_fname(String tx_fname) {
		this.tx_fname = tx_fname;
	}

	public String getTx_lname() {
		return tx_lname;
	}

	public void setTx_lname(String tx_lname) {
		this.tx_lname = tx_lname;
	}

}
