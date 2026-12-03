/*
 * 子画面（thymeleaf-sub01）の form の送信。
 *
 * ふつうに送信すると、ページ全体がコントローラの返した HTML（子画面の fragment だけ）に
 * 置き換わってしまう。そこで送信を横取りして fetch で送り、返ってきた fragment で
 * 子画面の div（id="thymeleafSub01"）だけを差し替える。
 * 親の画面のことは何も知らないので、どの画面に取り込まれていても同じように動く。
 */
(function () {
	// 差し替えた後の fragment にもこの script タグが入っているので、二重に登録しないようにする。
	if (window.thymeleafSub01Loaded) {
		return;
	}
	window.thymeleafSub01Loaded = true;

	// form そのものではなく document に登録する。
	// 差し替えで form が新しいものに変わっても、そのまま効き続ける。
	document.addEventListener('submit', async function (event) {
		const form = event.target;
		if (form.id !== 'thymeleafSub01Form') {
			return;
		}
		event.preventDefault(); // ふつうの送信（ページの移動）をやめる

		const response = await fetch(form.action, {
			method: 'POST',
			body: new URLSearchParams(new FormData(form)),
		});
		const html = await response.text();
		document.getElementById('thymeleafSub01').outerHTML = html;
	});
})();
