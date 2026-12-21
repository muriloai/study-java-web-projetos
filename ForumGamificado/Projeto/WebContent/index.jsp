<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Forum Gamificado - Login</title>
</head>
<body>
    <h1>Forum Gamificado</h1>
    <% if (request.getAttribute("erro") != null) { %>
        <p id="erro"><%= request.getAttribute("erro") %></p>
    <% } %>
    <form action="login" method="post">
        <label for="login">Login:</label>
        <input type="text" name="login" id="login" required><br><br>
        <label for="senha">Senha:</label>
        <input type="password" name="senha" id="senha" required><br><br>
        <button type="submit" id="entrar">Entrar</button>
    </form>
    <p><a href="cadastro.jsp" id="linkCadastro">Criar conta</a></p>
</body>
</html>
