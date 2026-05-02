package org.example;

public class FreteSedex implements Frete {

    public double calcular(double peso) {
        return peso * 8.00;
    }

    public String descricao() {
        return "Sedex";
    }
}
