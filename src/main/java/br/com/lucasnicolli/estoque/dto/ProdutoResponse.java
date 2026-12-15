package br.com.lucasnicolli.estoque.dto;

import br.com.lucasnicolli.estoque.model.Produto;

import java.math.BigDecimal;

public record ProdutoResponse(
        Long id,
        String codigo,
        String nome,
        String categoria,
        BigDecimal preco,
        Integer quantidadeEstoque,
        Integer estoqueMinimo,
        boolean estoqueBaixo
) {
    public static ProdutoResponse de(Produto produto) {
        return new ProdutoResponse(
                produto.getId(),
                produto.getCodigo(),
                produto.getNome(),
                produto.getCategoria(),
                produto.getPreco(),
                produto.getQuantidadeEstoque(),
                produto.getEstoqueMinimo(),
                produto.estaComEstoqueBaixo()
        );
    }
}
