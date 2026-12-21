<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Resultado da Traducao</title>
</head>
<body>
    <h1>Resultado da Traducao</h1>
    <p>Palavra: <%= request.getAttribute("palavraOriginal") %></p>
    <p id="traducao"><%= request.getAttribute("traducao") %></p>
    <a href="index.jsp">Voltar</a>
</body>
</html>
