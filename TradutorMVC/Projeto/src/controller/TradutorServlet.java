package controller;

import java.io.IOException;
import java.io.InputStream;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.TradutorModel;

@WebServlet("/traduzir")
public class TradutorServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String palavra = request.getParameter("palavra");
        InputStream stream = getServletContext().getResourceAsStream("/WEB-INF/palavras.txt");
        TradutorModel model = new TradutorModel(stream);

        String traducao = model.traduzir(palavra);

        request.setAttribute("palavraOriginal", palavra == null ? "" : palavra.trim());
        request.setAttribute("traducao", traducao);

        RequestDispatcher dispatcher = request.getRequestDispatcher("resultado.jsp");
        dispatcher.forward(request, response);
    }
}
