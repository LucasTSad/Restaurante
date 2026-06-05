package org.example;

public class RemoverItemCommand implements PedidoCommand {

    private final Pedido pedido;
    private final ItemCardapio item;

    public RemoverItemCommand(Pedido pedido, ItemCardapio item) {
        this.pedido = pedido;
        this.item   = item;
    }

    @Override public void executar() { pedido.removerItem(item); }
    @Override public void desfazer() { pedido.adicionarItem(item); }
    @Override public String descricao() { return "Remover item: " + item.getNome(); }
}