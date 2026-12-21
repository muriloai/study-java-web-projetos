<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Novo Topico</title>
</head>
<body>
    <h1>Criar Novo Topico</h1>
    <form action="topicos" method="post">
        <label for="titulo">Titulo:</label>
        <input type="text" name="titulo" id="titulo" required><br><br>
        <label for="conteudo">Conteudo:</label><br>
        <textarea name="conteudo" id="conteudo" rows="4" cols="40" required></textarea><br><br>
        <button type="submit" id="publicar">Publicar</button>
    </form>
    <p><a href="topicos">Voltar</a></p>
</body>
</html>
