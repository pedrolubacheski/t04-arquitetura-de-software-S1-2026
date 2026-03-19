package com.fag.lucasmartins.arquitetura_software.controller;

public class ProdutoDto {

    private String nome;
    private Integer estoque;
    private double preco;

    public String getNome() {
        return nome;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public double getPreco() {
        return preco;
    }
}