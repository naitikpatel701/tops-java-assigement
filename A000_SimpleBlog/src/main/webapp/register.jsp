<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>
<body>
       <div class="contanier">
     <div class = "row">
	<div class ="col-5 mx-auto mt-3 p-5 card">
	<h2>Register User  </h2>
	<hr>

      
     <form action="register" method="post">
     <input type="text" name="name" placeholder="enter name">
     <br>
     <input type="email" name="email" placeholder="enter email">
      <br>
     <input type="password" name="passWord" placeholder="enter passWord">
      <br>
     <input type="submit">
     </form>
     </div>
     </div>
     </div>
 
</body>
</html>