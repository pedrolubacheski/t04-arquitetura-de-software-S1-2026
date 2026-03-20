package com.fag.lucasmartins.arquitetura_software.repository;

import com.fag.lucasmartins.arquitetura_software.repository.entity.ProdutoEntity;

public interface ProdutoRepository {
    void salvar(ProdutoEntity entity);
}