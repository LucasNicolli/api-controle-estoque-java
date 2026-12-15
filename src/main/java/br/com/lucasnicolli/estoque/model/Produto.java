package br.com.lucasnicolli.estoque.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String codigo;

    @Column(nullable = false)
    private String nome;

    private String categoria;

    @Column(nullable = false)
    private BigDecimal preco;

    @Column(nullable = false)
    private Integer quantidadeEstoque;

    @Column(nullable = false)
    private Integer estoqueMinimo;

    protected Produto() {
    }

    public Produto(String codigo, String nome, String categoria, BigDecimal preco,
                   Integer quantidadeEstoque, Integer estoqueMinimo) {
        this.codigo = codigo;
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
        this.estoqueMinimo = estoqueMinimo;
    }

    public void atualizar(String nome, String categoria, BigDecimal preco, Integer estoqueMinimo) {
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.estoqueMinimo = estoqueMinimo;
    }

    public void registrarEntrada(int quantidade) {
        this.quantidadeEstoque += quantidade;
    }

    public void registrarSaida(int quantidade) {
        if (quantidade > this.quantidadeEstoque) {
            throw new IllegalStateException("Estoque insuficiente para o produto " + this.nome);
        }
        this.quantidadeEstoque -= quantidade;
    }

    public boolean estaComEstoqueBaixo() {
        return this.quantidadeEstoque <= this.estoqueMinimo;
    }

    public Long getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public String getCategoria() { return categoria; }
    public BigDecimal getPreco() { return preco; }
    public Integer getQuantidadeEstoque() { return quantidadeEstoque; }
    public Integer getEstoqueMinimo() { return estoqueMinimo; }
}
