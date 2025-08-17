package com.alura.literalura;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.transaction.Transactional;

@Component
public class LivroDAO {
    
    @Autowired
    private ILivroDao dao;

    @Transactional
    public void criaLivro(Livro livro) {

        try {

            if (livro == null) {
                throw new Exception("Entidade nula não pode ser salva na base");
            }

            if (dao.existsByTitleContaining(livro.getTitle())) {
                System.out.println("Livro já cadastrado no sistema. Operação encerrada");
                return;
            }

            dao.save(livro);

            System.out.println("O livro foi salvo com sucesso no banco de dados");
            
        } catch (Exception e) {
            System.out.println(String.format("Erro ao salvar livro no banco. Motivo: %s", e.getMessage()));
        }
    }

    public List<Livro> buscaLivros() {

        try {
            
           return this.dao.findAll();

        } catch (Exception e) {
            System.out.println(String.format("Erro ao buscar livros no banco. Motivo: %s", e.getMessage()));
        }

        return List.of();
    }

    public List<Livro> listaLivroIdioma(String idioma) {
       try {
            return dao.buscaLivrosIdioma(idioma);
       } catch (Exception e) {
            System.out.println(String.format("Erro ao buscar livros por idioma no banco. Motivo: %s", e.getMessage()));
       }

       return List.of();
    }
}

