package controller;

import dao.ForumDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Usuario;

@WebServlet("/topico")
public class TopicoDetalheServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Usuario usuario = (Usuario) request.getSession().getAttribute("usuarioLogado");
        if (usuario == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        int idTopico = Integer.parseInt(request.getParameter("id"));
        ForumDAO dao = new ForumDAO();
        request.setAttribute("topico", dao.buscarTopico(idTopico));
        request.setAttribute("comentarios", dao.listarComentarios(idTopico));
        request.getRequestDispatcher("topico.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        Usuario usuario = (Usuario) request.getSession().getAttribute("usuarioLogado");
        if (usuario == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        int idTopico = Integer.parseInt(request.getParameter("idTopico"));
        String comentario = request.getParameter("comentario");

        ForumDAO dao = new ForumDAO();
        dao.criarComentario(comentario, usuario.getLogin(), idTopico);
        response.sendRedirect("topico?id=" + idTopico);
    }
}
