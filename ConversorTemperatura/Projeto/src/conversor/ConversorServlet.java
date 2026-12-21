package conversor;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/converter")
public class ConversorServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String tipo = request.getParameter("tipo");
        String valorTexto = request.getParameter("valor");

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang=\"pt-BR\">");
            out.println("<head><meta charset=\"UTF-8\"><title>Resultado da Conversao</title></head>");
            out.println("<body>");
            out.println("<h1>Resultado da Conversao</h1>");

            try {
                double valor = Double.parseDouble(valorTexto.replace(",", ".").trim());
                double convertido;
                String descricao;

                if ("f_to_c".equals(tipo)) {
                    convertido = ((valor - 32.0) * 5.0) / 9.0;
                    descricao = "Fahrenheit para Celsius";
                } else {
                    convertido = ((valor * 9.0) / 5.0) + 32.0;
                    descricao = "Celsius para Fahrenheit";
                }

                String resultadoFormatado = (convertido == Math.floor(convertido) && !Double.isInfinite(convertido))
                        ? String.valueOf((long) convertido)
                        : String.format("%.2f", convertido);

                out.println("<p>" + descricao + "</p>");
                out.println("<p id=\"resultado\">" + resultadoFormatado + "</p>");
            } catch (Exception e) {
                out.println("<p id=\"erro\">Valor invalido informado.</p>");
            }

            out.println("<a href=\"index.html\">Voltar</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
