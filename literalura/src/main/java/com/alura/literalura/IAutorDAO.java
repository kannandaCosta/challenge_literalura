package com.alura.literalura;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface IAutorDAO extends JpaRepository<Autor, Long>{

    @Query("SELECT a FROM Autor a WHERE a.birth_year <= :ano AND a.death_year > :ano")
    List<Autor> buscaAutoresVivosEmAno(@Param("ano") int ano);

}
