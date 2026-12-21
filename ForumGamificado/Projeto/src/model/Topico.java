package model;

public class Topico {
    private int idTopico;
    private String titulo;
    private String conteudo;
    private String login;
    private String nomeAutor;

    public int getIdTopico() { return idTopico; }
    public void setIdTopico(int idTopico) { this.idTopico = idTopico; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getConteudo() { return conteudo; }
    public void setConteudo(String conteudo) { this.conteudo = conteudo; }
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getNomeAutor() { return nomeAutor; }
    public void setNomeAutor(String nomeAutor) { this.nomeAutor = nomeAutor; }
}
