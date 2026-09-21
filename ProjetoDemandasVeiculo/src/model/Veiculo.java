package model;

public class Veiculo {

    private int id;
    private String placa;
    private String doca;
    private int responsavel;

    public Veiculo(int id, String placa, String doca, int responsavel) {
        this.id = id;
        this.placa = placa;
        this.doca = doca;
        this.responsavel = responsavel;
    }

    public int getId() {
        return id;
    }

    public String getPlaca() {
        return placa;
    }

    public String getDoca() {
        return doca;
    }

    public int getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(int responsavel) {
        this.responsavel = responsavel;
    }
}