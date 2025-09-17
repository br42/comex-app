package br.com.alura.comex.controller;

import br.com.alura.comex.model.Categoria;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RequestCategoria {

    @NotNull
    @NotBlank(message = "Campo categoria.nome não pode ser vazio")
    @Size(min = 2, message = "Campo categoria.nome precisa ter no mínimo 2 caracteres")
    @Size(max = 255, message = "Campo categoria.nome precisa ter no máximo 255 caracteres")
    @Pattern(regexp = "^[-A-Za-zÀ-ÖØ-öø-ž_ ]{2,255}$", message = "Campo categoria.nome precisa seguir o padrão regexp " + "^[-A-Za-z_ ]{2,255}$")
    private String nome;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Categoria toCategoria() {
        return new Categoria(this.nome);
    }
}
