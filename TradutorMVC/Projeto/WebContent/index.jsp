<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Tradutor MVC</title>
</head>
<body>
    <h1>Tradutor Ingles - Portugues</h1>
    <form action="traduzir" method="post">
        <label for="palavra">Palavra:</label>
        <input type="text" name="palavra" id="palavra" required>
        <button type="submit" id="traduzir">Traduzir</button>
    </form>
</body>
</html>
