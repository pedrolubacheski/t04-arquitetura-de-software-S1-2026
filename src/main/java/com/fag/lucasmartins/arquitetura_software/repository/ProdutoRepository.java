package com.fag.lucasmartins.arquitetura_software.repository;

import com.fag.lucasmartins.arquitetura_software.model.bo.ProdutoBo;

public interface ProdutoRepository {
    void salvar(ProdutoBo produto);
}