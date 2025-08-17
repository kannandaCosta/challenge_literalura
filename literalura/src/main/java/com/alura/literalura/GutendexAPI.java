package com.alura.literalura;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonAlias;

public record GutendexAPI(
    @JsonAlias("count") Integer count,
    @JsonAlias("next") String next,
    @JsonAlias("previous") String previous,
    @JsonAlias("results") List<LivroAPI> resultados
) {

    public LivroAPI buscaLivroPorTitulo(String titulo) {
        LivroAPI livroAPI = this.resultados()
            .stream()
            .filter(livro -> livro.containsTitulo(titulo)).findFirst().get();
        
        return livroAPI;
    }
}