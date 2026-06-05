package org.example;

public class AdicionarItemCommand implements PedidoCommand {

    private final Pedido pedido;
    private final ItemCardapio item;

    public AdicionarItemCommand(Pedido pedido, ItemCardapio item) {
        this.pedido = pedido;
        this.item   = item;
    }

    @Override public void executar() { pedido.adicionarItem(item); }
    @Override public void desfazer() { pedido.removerItem(item); }
    @Override public String descricao() { return "Adicionar item: " + item.getNome(); }
}