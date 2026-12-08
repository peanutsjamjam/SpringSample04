package com.example.springsample04.sub02;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * sub02.html の form（th:object="${sub02Form}"）の入力値と、入力チェックのルール。
 *
 * 底辺と高さは 2.5 のような小数も入力できるように、BigDecimal にしている
 * （double は 0.1 のような数を正確に持てず、計算の結果に端数が出ることがある）。
 * 空欄のまま送信されたときは null になる。
 */
public class Sub02Form {

	// @NotNull … 空欄はエラー。 @Positive … 0 や負の数はエラー。
	@NotNull(message = "底辺を入力してください")
	@Positive(message = "底辺は 0 より大きい数を入力してください")
	private BigDecimal tx_base;

	@NotNull(message = "高さを入力してください")
	@Positive(message = "高さは 0 より大きい数を入力してください")
	private BigDecimal tx_height;

	public BigDecimal getTx_base() {
		return tx_base;
	}

	public void setTx_base(BigDecimal tx_base) {
		this.tx_base = tx_base;
	}

	public BigDecimal getTx_height() {
		return tx_height;
	}

	public void setTx_height(BigDecimal tx_height) {
		this.tx_height = tx_height;
	}

}
