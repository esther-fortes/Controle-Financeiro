package model;

public class Conta {
    private Usuario usuario;
    private double saldo = 0;
    //Construtor relacionando classe Usuario
    public Conta(Usuario usuario, double saldo) {
        this.usuario = usuario;
        this.saldo = saldo;
    }

    public double getSaldo(){
        return saldo;
    }

    public Usuario getUsuario(){
        return usuario;
    }

}
