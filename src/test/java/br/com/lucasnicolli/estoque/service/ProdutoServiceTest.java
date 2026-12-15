package br.com.lucasnicolli.estoque.service;

import br.com.lucasnicolli.estoque.dto.ProdutoRequest;
import br.com.lucasnicolli.estoque.exception.RegraDeNegocioException;
import br.com.lucasnicolli.estoque.model.Produto;
import br.com.lucasnicolli.estoque.repository.MovimentacaoEstoqueRepository;
import br.com.lucasnicolli.estoque.repository.ProdutoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProdutoServiceTest {

    @Mock
    private ProdutoRepository produtoRepository;

    @Mock
    private MovimentacaoEstoqueRepository movimentacaoRepository;

    @InjectMocks
    private ProdutoService service;

    @Test
    void deveRejeitarCodigoDuplicado() {
        ProdutoRequest request = new ProdutoRequest(
                "P001", "Teclado", "Informática", new BigDecimal("199.90"), 10, 2);
        when(produtoRepository.existsByCodigo("P001")).thenReturn(true);

        assertThrows(RegraDeNegocioException.class, () -> service.cadastrar(request));
    }

    @Test
    void deveImpedirSaidaMaiorQueEstoque() {
        Produto produto = new Produto(
                "P002", "Mouse", "Informática", new BigDecimal("89.90"), 3, 1);

        assertThrows(IllegalStateException.class, () -> produto.registrarSaida(5));
    }
}
