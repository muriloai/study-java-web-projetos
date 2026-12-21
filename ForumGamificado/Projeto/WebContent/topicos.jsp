<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, model.Topico" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Topicos do Forum</title>
</head>
<body>
    <h1>Topicos do Forum</h1>
    <p>
        <a href="novoTopico.jsp" id="linkNovoTopico">Novo Topico</a> |
        <a href="ranking" id="linkRanking">Ranking</a> |
        <a href="logout">Sair</a>
    </p>
    <table border="1">
        <thead>
            <tr>
                <th>Titulo</th>
                <th>Autor</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<Topico> topicos = (List<Topico>) request.getAttribute("topicos");
                if (topicos != null) {
                    for (Topico t : topicos) {
            %>
            <tr>
                <td><a href="topico?id=<%= t.getIdTopico() %>"><%= t.getTitulo() %></a></td>
                <td><%= t.getNomeAutor() %></td>
            </tr>
            <%
                    }
                }
            %>
        </tbody>
    </table>
</body>
</html>
