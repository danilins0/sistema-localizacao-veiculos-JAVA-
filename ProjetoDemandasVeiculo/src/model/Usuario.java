package model;

public class Usuario {

    private int matricula;
    private String nome;
    private String cargo;
    private String senha;
    private boolean primeiroAcesso;

    public Usuario(int matricula, String nome, String cargo,
                   String senha, boolean primeiroAcesso) {
        this.matricula = matricula;
        this.nome = nome;
        this.cargo = cargo;
        this.senha = senha;
        this.primeiroAcesso = primeiroAcesso;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public String getCargo() {
        return cargo;
    }

    public String getSenha() {
        return senha;
    }

    public boolean isPrimeiroAcesso() {
        return primeiroAcesso;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public void setPrimeiroAcesso(boolean primeiroAcesso) {
        this.primeiroAcesso = primeiroAcesso;
    }
}