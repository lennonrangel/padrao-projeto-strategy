package org.example;

public class Pedido {

    private Frete frete;
    private double peso;

    public Pedido(double peso) {
        this.peso = peso;
    }

    public void setFrete(Frete frete) {
        this.frete = frete;
    }

    public double calcularFrete() {
        return this.frete.calcular(this.peso);
    }

    public String descricaoFrete() {
        return this.frete.descricao();
    }
}
