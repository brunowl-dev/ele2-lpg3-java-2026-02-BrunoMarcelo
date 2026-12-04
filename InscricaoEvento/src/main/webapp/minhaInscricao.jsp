<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Meus dados</title>
</head>
<body>
	<h1>Seus dados:</h1>
	<p>Nome: ${participante.nome}</p>
	<p>E-mail: ${participante.email}</p>
	<p>Tipo de partipação: ${participante.tipo}</p>
	<p>Categoria: ${participante.categoria}</p>
	
	<br><br>
	<form action="ServletLogout" method="post">
	<input type="submit" value="Encerrar sessão">
	</form>
	
	<br>
	<h3>Aluno: Bruno Wai Lu</h3>
</body>
</html>