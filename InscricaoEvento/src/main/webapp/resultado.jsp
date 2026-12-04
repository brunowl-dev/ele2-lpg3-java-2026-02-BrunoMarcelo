<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Resultado</title>
</head>
<body>
	<h1>Seus dados:</h1>
	<p>Nome: ${participante.nome}</p>
	<p>E-mail: ${participante.email}</p>
	<p>Tipo de partipação: ${participante.tipo}</p>
	<p>Categoria: ${participante.categoria}</p>
	<br>
	<h2>Valor:</h2>
	<p>R$ ${valor}</p>
	
	<br><br>
	<a href="index.jsp">Voltar para a página inicial</a>
	<a href="minhaInscricao.jsp">Visualizar minha inscrição</a>
	<br>
	<h3>Aluno: Bruno Wai Lu</h3>
</body>
</html>