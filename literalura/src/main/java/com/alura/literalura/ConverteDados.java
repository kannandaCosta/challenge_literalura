package com.alura.literalura;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component
public class ConverteDados {
    
    public Livro converteLivro(LivroAPI livroAPI) {

        Livro livro = new Livro();

        livro.setGutendexId(livroAPI.idGutendex());
        livro.setTitle(livroAPI.titulo());
        livro.setLanguages(livroAPI.idiomas());
        livro.setDownload_count(livroAPI.contagemDownloads());

        livro.setSubjects(List.of());         // vazio
        livro.setTranslators(List.of());      // vazio
        livro.setSummaries(List.of());        // vazio

        List<Autor> autores = livroAPI.autores().stream()
        .map(this::converteAutor)
        .collect(Collectors.toList());

        livro.setautor(autores);

        return livro;
    }

    public Autor converteAutor(AutorAPI autorAPI) {

        int nascimento = autorAPI.anoNascimento() != null ? autorAPI.anoNascimento() : 0;
        int falecimento = autorAPI.anoFalecimento() != null ? autorAPI.anoFalecimento() : 0;

        return new Autor(autorAPI.nome(), nascimento, falecimento);
    }
}
