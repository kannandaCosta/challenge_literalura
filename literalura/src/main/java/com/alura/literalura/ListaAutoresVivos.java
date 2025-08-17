package com.alura.literalura;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ListaAutoresVivos {
    
    @Autowired
    private AutorDAO dao;

    public void listaAutoresVivos(int ano) {
        
        try {
            
            List<Autor> autores = this.dao.listaAutoresVivos(ano);

            if (autores == null || autores.isEmpty()) {
                throw new Exception("Não há autores vivos para o período");
            }

            System.out.println("\n\n");
            System.out.println("Lista de autores vivos para a data:");
            System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");

            autores.forEach(autor -> {
                System.out.println(autor.toString());
                System.out.println("\n");
            });

        } catch (Exception e) {
            System.out.println(String.format("Erro ao buscar autores vivos no banco. Motivo: %s", e.getMessage()));
        }
    }
}
