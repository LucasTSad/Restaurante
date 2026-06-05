package org.example;

public class AplicarDescontoCommand implements PedidoCommand {

    private final Pedido pedido;
    private final double novoDesconto;
    private double descontoAnterior;

    public AplicarDescontoCommand(Pedido pedido, double novoDesconto) {
        this.pedido       = pedido;
        this.novoDesconto = novoDesconto;
    }

    @Override
    public void executar() {
        descontoAnterior = pedido.getDescontoPercentual();
        pedido.aplicarDesconto(novoDesconto);
    }

    @Override public void desfazer()      { pedido.aplicarDesconto(descontoAnterior); }
    @Override public String descricao()   { return String.format("Aplicar desconto de %.1f%%", novoDesconto); }
}