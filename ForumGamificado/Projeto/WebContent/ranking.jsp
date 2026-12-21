<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, model.Usuario" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Ranking de Pontos</title>
</head>
<body>
    <h1>Ranking de Usuarios</h1>
    <table border="1" id="tabelaRanking">
        <thead>
            <tr>
                <th>Posicao</th>
                <th>Nome</th>
                <th>Login</th>
                <th>Pontos</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<Usuario> ranking = (List<Usuario>) request.getAttribute("ranking");
                int pos = 1;
                if (ranking != null) {
                    for (Usuario u : ranking) {
            %>
            <tr>
                <td><%= pos++ %></td>
                <td><%= u.getNome() %></td>
                <td><%= u.getLogin() %></td>
                <td class="pontos"><%= u.getPontos() %></td>
            </tr>
            <%
                    }
                }
            %>
        </tbody>
    </table>
    <p><a href="topicos">Voltar para Topicos</a></p>
</body>
</html>
