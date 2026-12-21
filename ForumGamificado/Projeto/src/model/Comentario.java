package model;

public class Comentario {
    private int idComentario;
    private String comentario;
    private String login;
    private int idTopico;
    private String nomeAutor;

    public int getIdComentario() { return idComentario; }
    public void setIdComentario(int idComentario) { this.idComentario = idComentario; }
    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public int getIdTopico() { return idTopico; }
    public void setIdTopico(int idTopico) { this.idTopico = idTopico; }
    public String getNomeAutor() { return nomeAutor; }
    public void setNomeAutor(String nomeAutor) { this.nomeAutor = nomeAutor; }
}
