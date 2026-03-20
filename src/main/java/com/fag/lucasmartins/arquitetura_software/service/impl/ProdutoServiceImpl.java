package com.fag.lucasmartins.arquitetura_software.service.impl;

import com.fag.lucasmartins.arquitetura_software.model.bo.ProdutoBo;
import com.fag.lucasmartins.arquitetura_software.repository.ProdutoRepository;
import com.fag.lucasmartins.arquitetura_software.repository.entity.ProdutoEntity;
import com.fag.lucasmartins.arquitetura_software.service.ProdutoService;
import org.springframework.stereotype.Service;

@Service
public class ProdutoServiceImpl implements ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoServiceImpl(ProdutoRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProdutoBo cadastrar(ProdutoBo produto) {

        ProdutoEntity entity = new ProdutoEntity(
                produto.getNome(),
                produto.getPreco(),
                produto.getPrecoFinal(),
                produto.getEstoque()
        );

        repository.salvar(entity);

        return produto;
    }
}