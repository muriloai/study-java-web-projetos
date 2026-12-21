package controller;

import dao.ForumDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Usuario;

@WebServlet("/topicos")
public class TopicosServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Usuario usuario = (Usuario) request.getSession().getAttribute("usuarioLogado");
        if (usuario == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        ForumDAO dao = new ForumDAO();
        request.setAttribute("topicos", dao.listarTopicos());
        request.getRequestDispatcher("topicos.jsp").forward(request, response);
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

        String titulo = request.getParameter("titulo");
        String conteudo = request.getParameter("conteudo");

        ForumDAO dao = new ForumDAO();
        dao.criarTopico(titulo, conteudo, usuario.getLogin());
        response.sendRedirect("topicos");
    }
}
