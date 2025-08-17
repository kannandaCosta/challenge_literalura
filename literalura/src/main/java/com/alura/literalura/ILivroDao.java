package com.alura.literalura;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ILivroDao extends JpaRepository<Livro, Long>{
    
   @Query("SELECT L FROM Livro L WHERE L.languages = :idioma")
   List<Livro> buscaLivrosIdioma(@Param("idioma") String idioma);
   boolean existsByTitleContaining(String titulo);
}
