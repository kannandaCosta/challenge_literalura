package com.alura.literalura;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AutorDAO {
    
    @Autowired
    private IAutorDAO dao;

    public List<Autor> buscaAutoresCadastrados() {

        try {
            return dao.findAll();
        } catch (Exception e) {
            System.out.println(String.format("Erro ao buscar autores no banco. Motivo: %s", e.getMessage()));
        }

        return List.of();
    }

    public List<Autor> listaAutoresVivos(int ano) {
      
       try {
            return dao.buscaAutoresVivosEmAno(ano);
        } catch (Exception e) {
            System.out.println(String.format("Erro ao buscar autores vivos no banco. Motivo: %s", e.getMessage()));
        }

        return List.of();
    }
}
