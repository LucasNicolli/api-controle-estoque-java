package br.com.lucasnicolli.estoque.dto;

import br.com.lucasnicolli.estoque.model.MovimentacaoEstoque;
import br.com.lucasnicolli.estoque.model.TipoMovimentacao;

import java.time.LocalDateTime;

public record MovimentacaoResponse(
        Long id,
        Long produtoId,
        String produtoNome,
        TipoMovimentacao tipo,
        Integer quantidade,
        String motivo,
        LocalDateTime dataHora
) {
    public static MovimentacaoResponse de(MovimentacaoEstoque movimentacao) {
        return new MovimentacaoResponse(
                movimentacao.getId(),
                movimentacao.getProduto().getId(),
                movimentacao.getProduto().getNome(),
                movimentacao.getTipo(),
                movimentacao.getQuantidade(),
                movimentacao.getMotivo(),
                movimentacao.getDataHora()
        );
    }
}
