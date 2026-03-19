package com.fag.lucasmartins.arquitetura_software.repository.impl;

import com.fag.lucasmartins.arquitetura_software.repository.ProdutoRepository;
import com.fag.lucasmartins.arquitetura_software.repository.entity.ProdutoEntity;
import org.springframework.stereotype.Repository;

@Repository
public class ProdutoRepositoryImpl implements ProdutoRepository {

    @Override
    public void salvar(ProdutoEntity entity) {
        System.out.println("Salvando produto: " + entity.getNome());
    }
}