<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulário - evento</title>
</head>
<body>
    <h1>Inscrição de evento</h1>
    <h2>Preencha com seus dados</h2>
    <br>
    <form action="ServletInscricao" method="post">
        <label for="nome"><b>Nome:</b> </label>
        <input type="text" id="nome" name="txtNome" required><br>

        <label for="email"><b>E-mail:</b> </label>
        <input type="text" id="email" name="txtEmail" required><br>

        <label for="tipo"><b>Tipo de participação</b></label>
        <select name="caixaTipoPart" id="tipoPart" required>
            <option value="">Selecione uma opção</option>
            <option value="Presencial">Presencial</option>
            <option value="Online">Online</option>
        </select>

        <br>
        <label for ="categoria"><b>Categoria:</b></label>
        <select name="caixaCategoria" id="Categoria" required>
            <option value = "">Selecione sua categoria</option>
            <option value = "Professor">Professor</option>
            <option value = "Aluno">Aluno</option>
            <option value = "Convidado">Convidado</option>
        </select>
        <br><br>
        <input type="submit" value="Calcular preço">
    </form>
    <br>
    <h3>Aluno: Bruno Wai Lu</h3>
</body>
</html>