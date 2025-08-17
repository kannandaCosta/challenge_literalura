package com.alura.literalura;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BuscarLivrosRegistrados {
    
    @Autowired
    private LivroDAO dao;

    public void listarLivrosRegistrados() {
        
        try {
            
            List<Livro> livros = this.dao.buscaLivros();

            if (livros == null || livros.isEmpty()) {
                throw new Exception("Não há livros registrados no banco");
            }

            System.out.println("\n\n");
            System.out.println("Lista de livros registrados abaixo:");
            System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");

            livros.forEach(livro -> {

                System.out.println(livro.toString());
                System.out.println("\n");
            });

        } catch (Exception e) {
             System.out.println(String.format("Erro ao buscar livros no banco. Motivo: %s", e.getMessage()));
        }
    }
}
