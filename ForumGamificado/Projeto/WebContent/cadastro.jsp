<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Cadastro de Usuario</title>
</head>
<body>
    <h1>Cadastro de Usuario</h1>
    <% if (request.getAttribute("erro") != null) { %>
        <p id="erro"><%= request.getAttribute("erro") %></p>
    <% } %>
    <form action="cadastro" method="post">
        <label for="login">Login:</label>
        <input type="text" name="login" id="login" required><br><br>
        <label for="nome">Nome:</label>
        <input type="text" name="nome" id="nome" required><br><br>
        <label for="email">Email:</label>
        <input type="email" name="email" id="email" required><br><br>
        <label for="senha">Senha:</label>
        <input type="password" name="senha" id="senha" required><br><br>
        <button type="submit" id="cadastrar">Cadastrar</button>
    </form>
    <p><a href="index.jsp">Voltar para login</a></p>
</body>
</html>
