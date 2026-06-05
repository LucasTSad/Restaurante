package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RestauranteCommandTest {

    private Pedido           pedido;
    private CaixaRestaurante caixa;
    private ItemCardapio     pizza;
    private ItemCardapio     refrigerante;
    private ItemCardapio     sobremesa;

    @BeforeEach
    void setUp() {
        pedido       = new Pedido(1);
        caixa        = new CaixaRestaurante();
        pizza        = new ItemCardapio("Pizza Margherita", 45.00);
        refrigerante = new ItemCardapio("Refrigerante 600ml", 8.00);
        sobremesa    = new ItemCardapio("Petit Gâteau", 22.00);
    }

    @Test
    void adicionarItem_aumentaTotalItens() {
        caixa.executar(new AdicionarItemCommand(pedido, pizza));
        assertEquals(1, pedido.totalItens());
    }

    @Test
    void adicionarItem_desfazer_removeItem() {
        caixa.executar(new AdicionarItemCommand(pedido, pizza));
        caixa.desfazer();
        assertEquals(0, pedido.totalItens());
    }

    @Test
    void removerItem_diminuiTotalItens() {
        pedido.adicionarItem(pizza);
        pedido.adicionarItem(refrigerante);
        caixa.executar(new RemoverItemCommand(pedido, pizza));
        assertEquals(1, pedido.totalItens());
    }

    @Test
    void removerItem_desfazer_restauraItem() {
        pedido.adicionarItem(pizza);
        caixa.executar(new RemoverItemCommand(pedido, pizza));
        caixa.desfazer();
        assertEquals(1, pedido.totalItens());
    }

    @Test
    void aplicarDesconto_alteraTotalCorretamente() {
        pedido.adicionarItem(pizza);
        caixa.executar(new AplicarDescontoCommand(pedido, 10.0));
        assertEquals(40.50, pedido.getTotal(), 0.01);
    }

    @Test
    void aplicarDesconto_desfazer_restauraDescontoAnterior() {
        pedido.adicionarItem(pizza);
        caixa.executar(new AplicarDescontoCommand(pedido, 10.0));
        caixa.desfazer();
        assertEquals(0.0, pedido.getDescontoPercentual(), 0.001);
    }

    @Test
    void cancelarPedido_mudaStatusParaCancelado() {
        caixa.executar(new CancelarPedidoCommand(pedido));
        assertEquals(Pedido.Status.CANCELADO, pedido.getStatus());
    }

    @Test
    void cancelarPedido_desfazer_reabrePedido() {
        caixa.executar(new CancelarPedidoCommand(pedido));
        caixa.desfazer();
        assertEquals(Pedido.Status.ABERTO, pedido.getStatus());
    }

    @Test
    void pedidoCancelado_naoPermiteAdicionarItem() {
        caixa.executar(new CancelarPedidoCommand(pedido));
        assertThrows(IllegalStateException.class,
                () -> caixa.executar(new AdicionarItemCommand(pedido, pizza)));
    }

    @Test
    void refazer_aposDesfazer_reaplicaComando() {
        caixa.executar(new AdicionarItemCommand(pedido, pizza));
        caixa.desfazer();
        caixa.refazer();
        assertEquals(1, pedido.totalItens());
    }

    @Test
    void novaAcao_limpaHistoricoDeRefazer() {
        caixa.executar(new AdicionarItemCommand(pedido, pizza));
        caixa.desfazer();
        caixa.executar(new AdicionarItemCommand(pedido, refrigerante));
        assertFalse(caixa.podeRefazer());
    }

    @Test
    void totalPedido_comDesconto20pct() {
        pedido.adicionarItem(pizza);
        pedido.adicionarItem(sobremesa);
        caixa.executar(new AplicarDescontoCommand(pedido, 20.0));
        assertEquals(67.0 * 0.80, pedido.getTotal(), 0.01);
    }
}