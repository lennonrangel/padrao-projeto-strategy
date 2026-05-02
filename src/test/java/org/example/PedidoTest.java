package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    @Test
    void deveCalcularFreteSedex() {
        Pedido pedido = new Pedido(2.0);
        pedido.setFrete(new FreteSedex());
        assertEquals(16.00, pedido.calcularFrete(), 0.01);
        assertEquals("Sedex", pedido.descricaoFrete());
    }

    @Test
    void deveCalcularFretePAC() {
        Pedido pedido = new Pedido(2.0);
        pedido.setFrete(new FretePAC());
        assertEquals(8.00, pedido.calcularFrete(), 0.01);
        assertEquals("PAC", pedido.descricaoFrete());
    }

    @Test
    void deveCalcularFreteMotoboy() {
        Pedido pedido = new Pedido(2.0);
        pedido.setFrete(new FreteMotoboy());
        assertEquals(17.00, pedido.calcularFrete(), 0.01);
        assertEquals("Motoboy", pedido.descricaoFrete());
    }

    @Test
    void deveTrocarEstrategiaEmTempoDeExecucao() {
        Pedido pedido = new Pedido(3.0);
        pedido.setFrete(new FretePAC());
        assertEquals(12.00, pedido.calcularFrete(), 0.01);
        pedido.setFrete(new FreteSedex());
        assertEquals(24.00, pedido.calcularFrete(), 0.01);
    }
}
