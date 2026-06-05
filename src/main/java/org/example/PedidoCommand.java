package org.example;

public interface PedidoCommand {
    void executar();
    void desfazer();
    String descricao();
}