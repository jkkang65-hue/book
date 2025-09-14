/**
 * @ Date : 2015.06 @ Author : itbank
 * @Story : 회원가입시 정보입력 JS
 */

function sendIt(){
	
	var userId = $('#id:text').val();
	//아이디 입력여부 검사
	if(document.form.id.value=="")
	{
	 alert("아이디를 입력하지 않았습니다.")
	 document.form.id.focus()
	 return 
	}
	//아이디 유효성 검사 (영문소문자, 숫자만 허용)
	for (i=0;i<document.form.id.value.length ;i++ )
	{
	 ch=document.form.id.value.charAt(i)
	  if (!(ch>='0' && ch<='9') && !(ch>='a' && ch<='z'))
	  {
	  alert ("아이디는 소문자, 숫자만 입력가능합니다.")
	  document.form.id.focus()
	  document.form.id.select()
	  return 
	  }
	}
	//아이디에 공백 사용하지 않기
	if (document.form.id.value.indexOf(" ")>=0)
	{
	 alert("아이디에 공백을 사용할 수 없습니다.")
	 document.form.id.focus()
	 document.form.id.select()
	 return 
	}
	//아이디 길이 체크 (6~12자)
	if (document.form.id.value.length<6 || document.form.id.value.length>12)
	{
	 alert ("아이디를 6~12자까지 입력해주세요.")
	 document.form.id.focus()
	 document.form.id.select()
	 return 
	}
	
	//비밀번호 입력여부 체크
	if(document.form.pass.value=="")
	{
	 alert("비밀번호를 입력하지 않았습니다.")
	 document.form.pass.focus()
	 return 
	}
	//비밀번호 길이 체크(4~8자 까지 허용)
	if (document.form.pass.value.length<4 || document.form.pass.value.length>8)
	{
	 alert ("비밀번호를 4~8자까지 입력해주세요.")
	 document.form.pass.focus()
	 document.form.pass.select()
	 return
	}

	//비밀번호와 비밀번호 확인 일치여부 체크
	if (document.form.pass.value!=document.form.pass2.value)
	{
	 alert("비밀번호가 일치하지 않습니다")
	 document.form.pass.value=""
	 document.form.pass2.value=""
	 document.form.pass.focus()
	 return 
	}

	if(document.form.name.value=="")
	{
	 alert("이름을 입력하지 않았습니다.")
	 document.form.name.focus()
	 return 
	} 

	if(document.form.email.value=="")
	{
	 alert("이메일을 입력하지 않았습니다.")
	 document.form.email.focus()
	 return
	}
	
	if(document.form.ph.value=="")
	{
	 alert("휴대전화를 입력하지 않았습니다.")
	 document.form.ph.focus()
	 return 
	}
	
	
	if(document.form.birth.value=="")
	{
	 alert("날짜를 입력하지 않았습니다.")
	 document.form.birth.focus()
	 return 
	}

	if(document.form.address.value=="")
	{
	 alert("주소를 입력하지 않았습니다.")
	 document.form.address.focus()
	 return 
	}


alert(userId+"님 회원 가입을 축하합니다.");
document.form.submit();
}












/*
var selector = {
regBtn : function() {
$('#regBtn').click(function() {
				
	if($('#userId:text').val() =="") {
					alert("아이디를 입력하세요.");
					return;
				}
	
				var userName = $('#userName:text').val();
				if(userName == "") {
					alert("이름을 입력하세요.");
					return;
				}
				if( $("#pwd:password").val() == "" ||
					$("#pwdConfirm:password").val() == "") {
					alert("암호를 입력하세요.");
					return;
				}
				if( $("#pwd:password").val() !=
					$("#pwdConfirm:password").val()) {
					alert("암호가 일치하지 않습니다.");
					return;
				}
				
				var pass = $('#pass:password').val();
					 var pass2 = $('#pass2:password').val();
					 if (pass2.length == 0 || pass2 == null) {
					  document.chk.value = "비밀번호를 입력하세요";
					  right = 0;
					 } else if (pass != pass2) {
					  document.chk.value = "비밀번호가 다릅니다.";
					  right = 0;
					 } else {   
					  document.chk.value = "비밀번호가 동일합니다.";
					  right = 1;
					 }
					 return;
					}	
					
				if($('#email:text').val() =="") {
					alert("이메일을 입력하세요.");
					return;
					
				}
				
				
				if($('#ph:text').val() =="") {
					alert("휴대폰 번호를 입력하세요.");
					return;
				}
				
				if($('#birth:date').val() =="") {
					alert("생년월일을 입력하세요.");
					return;
				}
				
				if($('#address:text').val() =="") {
					alert("주소를 입력하세요.");
					return;
				}
					
				
				alert(userName+"님 회원 가입을 축하합니다.");
				
				 회원가입을 마치면 입력값을 제거하는 기능 
				$('#userId:text').val('');
				$('#userName:text').val('');
				$('#pwd:password').val('');
				$('#pwdConfirm:password').val('');
			});
	},
	
	resetBtn : function() {
		$('#resetBtn').click(function() {
			
			$('#userId:text').val('');
			$('#userName:text').val('');
			$('#pwd:password').val('');
			$('#pwdConfirm:password').val('');
			$('#email:text').val('');
			$('#ph:text').val('');
			$('#birth:date').val();
			$('#address:text').val('');
			
		});
	},
	
	cancleBtn : function() {
		$('#cancleBtn').click(function() {
			
			
		});
	}
}



	
	var regChk = function regChk(){
		 var id = document.form.id.value;
		 var regx = /^[a-zA-Z0-9]*$/;
		 if(id.length==0 || id==null){
		  alert("아이디를 입력하십시오");
		  return false;
		 }
		 if (!regx.test(id)){
		  alert("아이디는 영어, 숫자만 입력가능합니다.");
		  document.form.id.focus();
		  return false;
		 }
		 document.form.submit();
		}
	
	

	function passchk(){
		 var pass = document.form.pass.value;
		 var pass2 = document.form.pass2.value;
		 if (pass2.length == 0 || pass2 == null) {
		  document.form.chk.value = "비밀번호를 입력하세요";
		  right = 0;
		 } else if (pass != pass2) {
		  document.form.chk.value = "비밀번호가 다릅니다.";
		  right = 0;
		 } else {   
		  document.form.chk.value = "비밀번호가 동일합니다.";
		  right = 1;
		 }
		 return;
		}


	function regCancel() {
		location.href = "<%=request.getContextPath()%>/views/member/loginForm.jsp";
	}
	

	*/