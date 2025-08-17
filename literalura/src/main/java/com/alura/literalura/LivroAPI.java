package com.alura.literalura;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record LivroAPI( 
    @JsonAlias("id") Long idGutendex,
    @JsonAlias("title") String titulo,
    @JsonAlias("authors") List<AutorAPI> autores,
    @JsonAlias("languages") List<String> idiomas,
    @JsonAlias("download_count") Integer contagemDownloads
) {

    public boolean containsTitulo(String titulo) {
        return this.titulo().equalsIgnoreCase(titulo);
    }
}
