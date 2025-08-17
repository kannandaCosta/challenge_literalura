package com.alura.literalura;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ListaLivroIdioma {
 @Autowired
    private LivroDAO dao;

    public void listaLivroIdioma(String idioma) {
        
        try {
            
            List<Livro> livros = this.dao.listaLivroIdioma(idioma);

            if (livros == null || livros.isEmpty()) {
                throw new Exception("Não há livros para o idioma buscado");
            }

            System.out.println("\n\n");
            System.out.println("Lista de livros para o idioma:");
            System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");

            livros.forEach(livro -> {
                System.out.println(livro.toString());
                System.out.println("\n");
            });

        } catch (Exception e) {
            System.out.println(String.format("Erro ao buscar livros por idioma no banco. Motivo: %s", e.getMessage()));
        }
    }
}
