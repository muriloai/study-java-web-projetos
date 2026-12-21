package dao;

import java.util.List;

public interface UsuarioDAO {
    void inserir(Usuario u);
    Usuario recuperar(String login);
    void adicionarPontos(String login, int pontos);
    List<Usuario> ranking();
}
