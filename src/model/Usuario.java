package model;

public class Usuario {
    private LoginCadastro loginCadastro;

    private String profissao;
    private double salario;
    private String meta;

    
    //Construtor relacionando classe LoginCadastro
    public Usuario(LoginCadastro loginCadastro) {
        this.loginCadastro = loginCadastro;
    }

    public LoginCadastro getLoginCadastro(){
        return loginCadastro;
    }

    //Contrutor da classe atual
    public Usuario(String profissao, double salario, String meta) {

        this.profissao = profissao;
        this.salario = salario;
        this.meta = meta;
    }

    //Getters
    public String getProfissao() {
        return profissao;
    }

    public double getSalario() {
        return salario;
    }

    public String getMeta() {
        return meta;
    }

    //Setters
    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public void setMeta(String meta) {
        this.meta = meta;
    }
}
