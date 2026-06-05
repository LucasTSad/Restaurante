package org.example;

import java.util.ArrayDeque;
import java.util.Deque;

public class CaixaRestaurante {

    private final Deque<PedidoCommand> historicoExecutados = new ArrayDeque<>();
    private final Deque<PedidoCommand> historicoDesfeitos  = new ArrayDeque<>();

    public void executar(PedidoCommand command) {
        System.out.println(">> Executando: " + command.descricao());
        command.executar();
        historicoExecutados.push(command);
        historicoDesfeitos.clear();
    }

    public void desfazer() {
        if (historicoExecutados.isEmpty()) {
            System.out.println(">> Nada para desfazer.");
            return;
        }
        PedidoCommand command = historicoExecutados.pop();
        System.out.println(">> Desfazendo: " + command.descricao());
        command.desfazer();
        historicoDesfeitos.push(command);
    }

    public void refazer() {
        if (historicoDesfeitos.isEmpty()) {
            System.out.println(">> Nada para refazer.");
            return;
        }
        PedidoCommand command = historicoDesfeitos.pop();
        System.out.println(">> Refazendo: " + command.descricao());
        command.executar();
        historicoExecutados.push(command);
    }

    public int  totalExecutados() { return historicoExecutados.size(); }
    public int  totalDesfeitos()  { return historicoDesfeitos.size(); }
    public boolean podeDesfazer() { return !historicoExecutados.isEmpty(); }
    public boolean podeRefazer()  { return !historicoDesfeitos.isEmpty(); }
}