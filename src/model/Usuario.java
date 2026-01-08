package model;

public class Usuario {

    private int id;
    private String Nome;
    private String Email;
    private String Senha;

    public Usuario(String nome, String email, String senha) {
        this.Nome = nome;
        this.Email = email;
        this.Senha = senha;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return Nome;
    }
    public String getEmail() {
        return Email;
    }
    public String getSenha() {
        return Senha;
    }
}
