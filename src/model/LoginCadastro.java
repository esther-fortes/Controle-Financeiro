package model;

public class LoginCadastro {
    
    private String senha;
    private String nome;
    private String email;

 public LoginCadastro(String nome, String email, String senha) {
    this.nome = nome;
    this.email = email;
    this.senha = senha;
  }

  //Getters
 public String getSenha() {
    return senha;
 }

 public String getNome() {
    return nome;
 }

 public String getEmail() {
    return email;
 }

 //Settes
 public void setSenha(String senha) {
    this.senha = senha;
 }

 public void setNome(String nome) {
    this.nome = nome;
 }

 public void setEmail(String email) {
    this.email = email;
 }

  public boolean autenticar(String email, String senha){
    return this.email.equals(email) &&
           this.senha.equals(senha);
  }
}
