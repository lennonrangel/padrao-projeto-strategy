package org.example;

public class FretePAC implements Frete {

    public double calcular(double peso) {
        return peso * 4.00;
    }

    public String descricao() {
        return "PAC";
    }
}
