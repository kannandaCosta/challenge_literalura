package com.alura.literalura;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BuscarAutoresRegistrados {
    
    @Autowired
    private AutorDAO dao;

    public void listarLivrosRegistrados() {
        
        try {
            
            List<Autor> autores = this.dao.buscaAutoresCadastrados();

            if (autores == null || autores.isEmpty()) {
                throw new Exception("Não há autores registrados no banco");
            }

            System.out.println("\n\n");
            System.out.println("Lista de autores registrados abaixo:");
            System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");

            autores.forEach(autor -> {
                System.out.println(autor.toString());
                System.out.println("\n");
            });

        } catch (Exception e) {
            System.out.println(String.format("Erro ao buscar autores no banco. Motivo: %s", e.getMessage()));
        }
    }
}
