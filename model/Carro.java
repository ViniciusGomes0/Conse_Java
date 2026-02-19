package model;

public class Carro {

    private String marca;
    private String modelo;
    private int ano;
    private double preco;

    public Carro(String marca, String modelo, int ano, double preco) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.preco = preco;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    public double getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return String.format(
                "Marca: %s | Modelo: %s | Ano: %d | Preço: R$ %.2f",
                marca, modelo, ano, preco
        );
    }
}
