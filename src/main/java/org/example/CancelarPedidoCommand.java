package org.example;

public class CancelarPedidoCommand implements PedidoCommand {

    private final Pedido pedido;

    public CancelarPedidoCommand(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override public void executar()    { pedido.cancelar(); }
    @Override public void desfazer()    { pedido.reabrir(); }
    @Override public String descricao() { return "Cancelar pedido #" + pedido.getNumero(); }
}