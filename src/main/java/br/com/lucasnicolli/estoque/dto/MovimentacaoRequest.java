package br.com.lucasnicolli.estoque.dto;

import br.com.lucasnicolli.estoque.model.TipoMovimentacao;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record MovimentacaoRequest(
        @NotNull(message = "O tipo de movimentação é obrigatório") TipoMovimentacao tipo,
        @NotNull(message = "A quantidade é obrigatória")
        @Min(value = 1, message = "A quantidade deve ser pelo menos 1") Integer quantidade,
        String motivo
) {
}
