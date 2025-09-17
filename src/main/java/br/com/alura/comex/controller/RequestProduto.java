package br.com.alura.comex.controller;

import org.hibernate.validator.constraints.Length;

import br.com.alura.comex.model.Categoria;
import br.com.alura.comex.model.Produto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class RequestProduto {

    @Pattern(regexp = "^[-A-Za-zÀ-ÖØ-öø-ž_ ]{2,255}$", message = "Campo produto.nome precisa seguir o padrão regexp " + "^[-A-Za-z_ ]{2,255}$")
    @Length(max = 255, message = "Campo produto.nome precisa ter no máximo 255 caracteres")
    @Length(min = 2, message = "Campo produto.nome precisa ter no mínimo 2 caracteres")
    @NotBlank(message = "Campo produto.nome não pode ser vazio")
    @NotNull(message = "Campo produto.nome não pode ser nulo")
    private String nome;

    @Positive
    @NotNull
    private double preco;

    //@NotBlank(message = "Campo produto.descricao não pode ser vazio")
    private String descricao;

    @Pattern(regexp = "^[-A-Za-zÀ-ÖØ-öø-ž_ ]{2,255}$", message = "Campo produto.nome precisa seguir o padrão regexp " + "^[-A-Za-z_ ]{2,255}$")
    @Length(max = 255, message = "Campo produto.categoria precisa ter no máximo 255 caracteres")
    @Length(min = 2, message = "Campo produto.categoria precisa ter no mínimo 2 caracteres")
    @NotBlank(message = "Campo produto.categoria não pode ser vazio")
    @NotNull(message = "Campo produto.categoria não pode ser nulo")
    private String categoria;

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Produto toProduto() {
        return new Produto(this.nome, this.preco, this.descricao, null);
    }

    public Produto toProduto(Categoria categoria) {
        return new Produto(this.nome, this.preco, this.descricao, categoria);
    }
}
