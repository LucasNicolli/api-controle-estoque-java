package br.com.lucasnicolli.estoque.service;

import br.com.lucasnicolli.estoque.dto.MovimentacaoRequest;
import br.com.lucasnicolli.estoque.dto.MovimentacaoResponse;
import br.com.lucasnicolli.estoque.dto.ProdutoRequest;
import br.com.lucasnicolli.estoque.dto.ProdutoResponse;
import br.com.lucasnicolli.estoque.exception.RecursoNaoEncontradoException;
import br.com.lucasnicolli.estoque.exception.RegraDeNegocioException;
import br.com.lucasnicolli.estoque.model.MovimentacaoEstoque;
import br.com.lucasnicolli.estoque.model.Produto;
import br.com.lucasnicolli.estoque.model.TipoMovimentacao;
import br.com.lucasnicolli.estoque.repository.MovimentacaoEstoqueRepository;
import br.com.lucasnicolli.estoque.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final MovimentacaoEstoqueRepository movimentacaoRepository;

    public ProdutoService(ProdutoRepository produtoRepository,
                          MovimentacaoEstoqueRepository movimentacaoRepository) {
        this.produtoRepository = produtoRepository;
        this.movimentacaoRepository = movimentacaoRepository;
    }

    @Transactional
    public ProdutoResponse cadastrar(ProdutoRequest request) {
        if (produtoRepository.existsByCodigo(request.codigo())) {
            throw new RegraDeNegocioException("Já existe um produto com o código " + request.codigo());
        }
        Produto produto = new Produto(
                request.codigo(),
                request.nome(),
                request.categoria(),
                request.preco(),
                request.quantidadeEstoque(),
                request.estoqueMinimo()
        );
        return ProdutoResponse.de(produtoRepository.save(produto));
    }

    @Transactional(readOnly = true)
    public List<ProdutoResponse> listar(String nome) {
        List<Produto> produtos = (nome == null || nome.isBlank())
                ? produtoRepository.findAll()
                : produtoRepository.findByNomeContainingIgnoreCase(nome);
        return produtos.stream().map(ProdutoResponse::de).toList();
    }

    @Transactional(readOnly = true)
    public ProdutoResponse buscarPorId(Long id) {
        return ProdutoResponse.de(obterProduto(id));
    }

    @Transactional
    public ProdutoResponse atualizar(Long id, ProdutoRequest request) {
        Produto produto = obterProduto(id);
        produto.atualizar(request.nome(), request.categoria(), request.preco(), request.estoqueMinimo());
        return ProdutoResponse.de(produtoRepository.save(produto));
    }

    @Transactional
    public void excluir(Long id) {
        produtoRepository.delete(obterProduto(id));
    }

    @Transactional
    public MovimentacaoResponse movimentar(Long produtoId, MovimentacaoRequest request) {
        Produto produto = obterProduto(produtoId);
        if (request.tipo() == TipoMovimentacao.ENTRADA) {
            produto.registrarEntrada(request.quantidade());
        } else {
            produto.registrarSaida(request.quantidade());
        }
        produtoRepository.save(produto);
        MovimentacaoEstoque movimentacao = new MovimentacaoEstoque(
                produto, request.tipo(), request.quantidade(), request.motivo());
        return MovimentacaoResponse.de(movimentacaoRepository.save(movimentacao));
    }

    @Transactional(readOnly = true)
    public List<MovimentacaoResponse> listarMovimentacoes(Long produtoId) {
        obterProduto(produtoId);
        return movimentacaoRepository.findByProdutoIdOrderByDataHoraDesc(produtoId)
                .stream().map(MovimentacaoResponse::de).toList();
    }

    @Transactional(readOnly = true)
    public List<ProdutoResponse> listarComEstoqueBaixo() {
        return produtoRepository.findProdutosComEstoqueBaixo()
                .stream().map(ProdutoResponse::de).toList();
    }

    private Produto obterProduto(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado: " + id));
    }
}
