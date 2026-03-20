package com.fag.lucasmartins.arquitetura_software.repository.entity;

public class ProdutoEntity {

    private String nome;
    private double preco;
    private double precoFinal;
    private Integer estoque;

    public ProdutoEntity(String nome, double preco, double precoFinal, Integer estoque) {
        this.nome = nome;
        this.preco = preco;
        this.precoFinal = precoFinal;
        this.estoque = estoque;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public double getPrecoFinal() {
        return precoFinal;
    }

    public Integer getEstoque() {
        return estoque;
    }
}