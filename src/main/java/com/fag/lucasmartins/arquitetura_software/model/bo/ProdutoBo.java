package com.fag.lucasmartins.arquitetura_software.model.bo;

public class ProdutoBo {

    private String nome;
    private Integer estoque;
    private double preco;
    private double precoFinal;

    public ProdutoBo(String nome, Integer estoque, double preco) {
        this.nome = nome;
        this.estoque = estoque;
        this.preco = preco;

        validarProdutoPremium();
        aplicarDesconto();
    }

    private void validarProdutoPremium() {
        if (nome != null && nome.toLowerCase().contains("premium") && preco < 100.0) {
            throw new RuntimeException("Produto Premium não pode custar menos de R$ 100");
        }
    }

    private void aplicarDesconto() {
        if (estoque != null && estoque >= 50) {
            this.precoFinal = preco * 0.9;
        } else {
            this.precoFinal = preco;
        }
    }

    public String getNome() {
        return nome;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public double getPreco() {
        return preco;
    }

    public double getPrecoFinal() {
        return precoFinal;
    }
}