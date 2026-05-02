package org.example;

public class FreteMotoboy implements Frete {

    public double calcular(double peso) {
        return peso * 6.00 + 5.00;
    }

    public String descricao() {
        return "Motoboy";
    }
}
