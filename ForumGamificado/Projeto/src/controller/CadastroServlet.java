package controller;

import dao.ForumDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Usuario;

@WebServlet("/cadastro")
public class CadastroServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String login = request.getParameter("login");
        String nome = request.getParameter("nome");
        String email = request.getParameter("email");
        String senha = request.getParameter("senha");

        ForumDAO dao = new ForumDAO();
        Usuario usuario = new Usuario(login, email, nome, senha, 0);

        if (dao.cadastrarUsuario(usuario)) {
            response.sendRedirect("index.jsp");
        } else {
            request.setAttribute("erro", "Nao foi possivel cadastrar. Login ja existe.");
            request.getRequestDispatcher("cadastro.jsp").forward(request, response);
        }
    }
}
