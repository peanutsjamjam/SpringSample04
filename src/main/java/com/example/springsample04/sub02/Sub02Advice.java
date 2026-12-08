package com.example.springsample04.sub02;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.example.springsample04.test01.Test01Controller;

/**
 * 子画面（sub02）の form のオブジェクトを、親の画面（test01）の model に入れておく部品。
 * 仕組みは sub01 パッケージの Sub01Advice と同じ（説明はそちらを参照）。
 *
 * assignableTypes … ここに書いたコントローラのメソッドの前にだけ動く。
 * sub02 を取り込んでいるのは test01.html だけなので、Test01Controller だけにしている
 * （何も書かないと、Sub01Advice のように、すべてのコントローラの前に動く）。
 *
 * sub02 を取り込む画面を増やしたら、そのコントローラをここに足すこと。
 * 足し忘れると「Neither BindingResult nor plain target object for bean name 'sub02Form' ...」のエラーになる。
 *
 * 送信のとき（Sub02Controller）は、これは動かない。
 * そのときは @ModelAttribute("sub02Form") の引数のために、Spring が new Sub02Form() で作ってくれる。
 */
@ControllerAdvice(assignableTypes = { Test01Controller.class })
public class Sub02Advice {

	private final Sub02Service service;

	public Sub02Advice(Sub02Service service) {
		this.service = service;
	}

	// 名前は sub02.html の th:object="${sub02Form}" と合わせる。
	@ModelAttribute("sub02Form")
	public Sub02Form sub02Form() {
		return service.initialForm();
	}

}
