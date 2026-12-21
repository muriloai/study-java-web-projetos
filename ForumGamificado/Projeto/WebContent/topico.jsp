<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, model.Topico, model.Comentario" %>
<%
    Topico topico = (Topico) request.getAttribute("topico");
    List<Comentario> comentarios = (List<Comentario>) request.getAttribute("comentarios");
%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Detalhes do Topico</title>
</head>
<body>
    <% if (topico != null) { %>
        <h1 id="tituloTopico"><%= topico.getTitulo() %></h1>
        <p><strong>Autor:</strong> <%= topico.getNomeAutor() %></p>
        <p><%= topico.getConteudo() %></p>

        <h2>Comentarios</h2>
        <ul id="listaComentarios">
            <% if (comentarios != null) {
                for (Comentario c : comentarios) { %>
                <li><strong><%= c.getNomeAutor() %>:</strong> <%= c.getComentario() %></li>
            <%  }
               } %>
        </ul>

        <h3>Adicionar Comentario</h3>
        <form action="topico" method="post">
            <input type="hidden" name="idTopico" value="<%= topico.getIdTopico() %>">
            <textarea name="comentario" id="comentario" rows="3" cols="40" required></textarea><br><br>
            <button type="submit" id="comentar">Comentar</button>
        </form>
    <% } %>
    <p><a href="topicos" id="voltarTopicos">Voltar para Topicos</a></p>
</body>
</html>
