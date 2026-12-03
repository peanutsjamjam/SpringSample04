package com.example.springsample04.thymeleafsub01;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * 子画面（thymeleaf-sub01）の form のオブジェクトを、どの画面の model にも入れておく部品。
 *
 * 親の画面を表示するとき、動くのは親のコントローラだけで、子画面のコントローラは動かない。
 * そのままだと model に thymeleafSub01Form が無く、子画面の th:field が
 * 「Neither BindingResult nor plain target object for bean name 'thymeleafSub01Form'
 * available as request attribute」というエラーになる。
 *
 * @ControllerAdvice を付けたクラスの @ModelAttribute メソッドは、
 * すべてのコントローラのメソッドの前に呼ばれ、戻り値が model に入る。
 * これで、親のコントローラは子画面のことを知らなくてよい。
 *
 * （試すには: 下の @ControllerAdvice の行をコメントにして /thymeleaf-test01 を開くと、上のエラーになる）
 */
@ControllerAdvice
public class ThymeleafSub01Advice {

	private final ThymeleafSub01Service service;

	public ThymeleafSub01Advice(ThymeleafSub01Service service) {
		this.service = service;
	}

	// 名前は thymeleaf-sub01.html の th:object="${thymeleafSub01Form}" と合わせる。
	// 送信のとき（ThymeleafSub01Controller）もまずこれが呼ばれ、
	// その後、送信された値がこのオブジェクトに上書きされる。
	@ModelAttribute("thymeleafSub01Form")
	public ThymeleafSub01Form thymeleafSub01Form() {
		return service.initialForm();
	}

}
