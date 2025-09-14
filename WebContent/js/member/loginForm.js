/**
 * @ Date : 2015.06 @ Author : itbank
 * @Story : 회원가입시 동의 여부체크
 */

function loginChk() {
	
	var userId = $('#id:text').val();
	
	if(document.form.id.value=="")
	{
	 alert("id를 입력하지 않았습니다.")
	 document.form.id.focus()
	 return;
	}

	if(document.form.pass.value=="")
	{
	 alert("비밀번호를 입력하지 않았습니다.")
	 document.form.pass.focus()
	 return;
	} 


alert(userId+"님 환영합니다.");
form.submit();
}
