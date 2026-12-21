package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Comentario;
import model.Topico;
import model.Usuario;

public class ForumDAO {
    private static final String URL = "jdbc:h2:mem:forum;MODE=PostgreSQL;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";
    private static boolean initialized = false;

    public ForumDAO() {
        inicializarBanco();
    }

    private static synchronized void inicializarBanco() {
        if (initialized) {
            return;
        }

        try {
            Class.forName("org.h2.Driver");
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                 Statement stmt = conn.createStatement()) {
                stmt.execute(
                    "CREATE TABLE IF NOT EXISTS usuario (" +
                    "login text NOT NULL, " +
                    "email text, " +
                    "nome text, " +
                    "senha text, " +
                    "pontos integer DEFAULT 0, " +
                    "CONSTRAINT usuario_pkey PRIMARY KEY (login))");

                stmt.execute(
                    "CREATE TABLE IF NOT EXISTS topico (" +
                    "id_topico SERIAL PRIMARY KEY, " +
                    "titulo text, " +
                    "conteudo text, " +
                    "login text REFERENCES usuario(login))");

                stmt.execute(
                    "CREATE TABLE IF NOT EXISTS comentario (" +
                    "id_comentario SERIAL PRIMARY KEY, " +
                    "comentario text, " +
                    "login text REFERENCES usuario(login), " +
                    "id_topico integer REFERENCES topico(id_topico))");
            }
            initialized = true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public boolean cadastrarUsuario(Usuario u) {
        String sql = "INSERT INTO usuario(login, email, nome, senha, pontos) VALUES (?, ?, ?, ?, 0)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, u.getLogin());
            stmt.setString(2, u.getEmail());
            stmt.setString(3, u.getNome());
            stmt.setString(4, u.getSenha());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public Usuario autenticar(String login, String senha) {
        String sql = "SELECT * FROM usuario WHERE login = ? AND senha = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, login);
            stmt.setString(2, senha);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                        rs.getString("login"),
                        rs.getString("email"),
                        rs.getString("nome"),
                        rs.getString("senha"),
                        rs.getInt("pontos"));
                }
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Topico> listarTopicos() {
        String sql =
            "SELECT t.id_topico, t.titulo, t.conteudo, t.login, u.nome AS nome_autor " +
            "FROM topico t INNER JOIN usuario u ON u.login = t.login " +
            "ORDER BY t.id_topico DESC";
        List<Topico> lista = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Topico t = new Topico();
                t.setIdTopico(rs.getInt("id_topico"));
                t.setTitulo(rs.getString("titulo"));
                t.setConteudo(rs.getString("conteudo"));
                t.setLogin(rs.getString("login"));
                t.setNomeAutor(rs.getString("nome_autor"));
                lista.add(t);
            }
            return lista;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Topico buscarTopico(int idTopico) {
        String sql =
            "SELECT t.id_topico, t.titulo, t.conteudo, t.login, u.nome AS nome_autor " +
            "FROM topico t INNER JOIN usuario u ON u.login = t.login " +
            "WHERE t.id_topico = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idTopico);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Topico t = new Topico();
                    t.setIdTopico(rs.getInt("id_topico"));
                    t.setTitulo(rs.getString("titulo"));
                    t.setConteudo(rs.getString("conteudo"));
                    t.setLogin(rs.getString("login"));
                    t.setNomeAutor(rs.getString("nome_autor"));
                    return t;
                }
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void criarTopico(String titulo, String conteudo, String login) {
        String insertSql = "INSERT INTO topico(titulo, conteudo, login) VALUES (?, ?, ?)";
        String pontosSql = "UPDATE usuario SET pontos = pontos + 10 WHERE login = ?";
        try (Connection conn = getConnection()) {
            try (PreparedStatement stmt = conn.prepareStatement(insertSql)) {
                stmt.setString(1, titulo);
                stmt.setString(2, conteudo);
                stmt.setString(3, login);
                stmt.executeUpdate();
            }
            try (PreparedStatement stmt = conn.prepareStatement(pontosSql)) {
                stmt.setString(1, login);
                stmt.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Comentario> listarComentarios(int idTopico) {
        String sql =
            "SELECT c.id_comentario, c.comentario, c.login, c.id_topico, u.nome AS nome_autor " +
            "FROM comentario c INNER JOIN usuario u ON u.login = c.login " +
            "WHERE c.id_topico = ? ORDER BY c.id_comentario ASC";
        List<Comentario> lista = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idTopico);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Comentario c = new Comentario();
                    c.setIdComentario(rs.getInt("id_comentario"));
                    c.setComentario(rs.getString("comentario"));
                    c.setLogin(rs.getString("login"));
                    c.setIdTopico(rs.getInt("id_topico"));
                    c.setNomeAutor(rs.getString("nome_autor"));
                    lista.add(c);
                }
                return lista;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void criarComentario(String comentario, String login, int idTopico) {
        String insertSql = "INSERT INTO comentario(comentario, login, id_topico) VALUES (?, ?, ?)";
        String pontosSql = "UPDATE usuario SET pontos = pontos + 3 WHERE login = ?";
        try (Connection conn = getConnection()) {
            try (PreparedStatement stmt = conn.prepareStatement(insertSql)) {
                stmt.setString(1, comentario);
                stmt.setString(2, login);
                stmt.setInt(3, idTopico);
                stmt.executeUpdate();
            }
            try (PreparedStatement stmt = conn.prepareStatement(pontosSql)) {
                stmt.setString(1, login);
                stmt.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Usuario> ranking() {
        String sql = "SELECT * FROM usuario ORDER BY pontos DESC, nome ASC";
        List<Usuario> lista = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(new Usuario(
                    rs.getString("login"),
                    rs.getString("email"),
                    rs.getString("nome"),
                    rs.getString("senha"),
                    rs.getInt("pontos")));
            }
            return lista;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
