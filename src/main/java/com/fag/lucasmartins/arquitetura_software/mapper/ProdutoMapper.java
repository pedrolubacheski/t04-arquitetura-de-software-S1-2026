package com.fag.lucasmartins.arquitetura_software.mapper;

import com.fag.lucasmartins.arquitetura_software.controller.ProdutoDto;
import com.fag.lucasmartins.arquitetura_software.model.bo.ProdutoBo;

public class ProdutoMapper {

    public static ProdutoBo toBO(ProdutoDto dto) {
        return new ProdutoBo(
                dto.getNome(),
                dto.getEstoque(),
                dto.getPreco()
        );
    }
}