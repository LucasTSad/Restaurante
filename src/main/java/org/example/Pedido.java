package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido {

    public enum Status { ABERTO, CANCELADO, FECHADO }

    private final int numero;
    private final List<ItemCardapio> itens = new ArrayList<>();
    private double descontoPercentual = 0.0;
    private Status status = Status.ABERTO;

    public Pedido(int numero) {
        this.numero = numero;
    }

    public void adicionarItem(ItemCardapio item) {
        validarAberto();
        itens.add(item);
        System.out.printf("  [Pedido #%d] + %s%n", numero, item);
    }

    public void removerItem(ItemCardapio item) {
        validarAberto();
        if (!itens.remove(item))
            throw new IllegalArgumentException("Item não encontrado: " + item.getNome());
        System.out.printf("  [Pedido #%d] - %s%n", numero, item);
    }

    public void aplicarDesconto(double percentual) {
        validarAberto();
        if (percentual < 0 || percentual > 100)
            throw new IllegalArgumentException("Desconto deve estar entre 0 e 100.");
        this.descontoPercentual = percentual;
        System.out.printf("  [Pedido #%d] Desconto aplicado: %.1f%%%n", numero, percentual);
    }

    public void cancelar() {
        validarAberto();
        this.status = Status.CANCELADO;
        System.out.printf("  [Pedido #%d] Pedido CANCELADO.%n", numero);
    }

    public void reabrir() {
        if (status != Status.CANCELADO)
            throw new IllegalStateException("Só é possível reabrir um pedido cancelado.");
        this.status = Status.ABERTO;
        System.out.printf("  [Pedido #%d] Pedido REABERTO.%n", numero);
    }

    public double getSubtotal() {
        return itens.stream().mapToDouble(ItemCardapio::getPreco).sum();
    }

    public double getTotal() {
        return getSubtotal() * (1 - descontoPercentual / 100.0);
    }

    public int    getNumero()             { return numero; }
    public Status getStatus()             { return status; }
    public double getDescontoPercentual() { return descontoPercentual; }
    public List<ItemCardapio> getItens()  { return Collections.unmodifiableList(itens); }
    public int totalItens()               { return itens.size(); }

    private void validarAberto() {
        if (status != Status.ABERTO)
            throw new IllegalStateException("Pedido #" + numero + " não está aberto.");
    }
}