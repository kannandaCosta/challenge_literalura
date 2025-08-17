package com.alura.literalura;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class BuscaLivroAPI {

    @Autowired
    private ConverteDados converteDados;

    public Livro buscaLivroPorNome(String nomeLivro) {

        try {
            GutendexAPI json = buscaLivroApi(nomeLivro);

            if (json == null || json.resultados().isEmpty()) {
                throw new Exception("O resultado da api não retornou nenhum valor");
            }

            LivroAPI livroAPI = json.buscaLivroPorTitulo(nomeLivro);

            Livro livro = this.converteDados.converteLivro(livroAPI);
            return livro;
            
        } catch (Exception e) {
            System.out.println(String.format("Erro ao buscar livro na api. Motivo: %s", e.getMessage()));
        }

        return null;
    }

    //buscar na api, transformar json em estrutura que java entenda
    private GutendexAPI buscaLivroApi(String nomeLivro) throws Exception {
        String nomeBusca = nomeLivro.replace(" ", "+");
        String uri = String.format("https://gutendex.com/books/?search=%s", nomeBusca);
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(uri))
            .GET()
            .build();

        HttpResponse<String> response = HttpClient.newHttpClient()
            .send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            return new ObjectMapper().readValue(response.body(), GutendexAPI.class);
        }

        throw new Exception("Livro não foi encontrado na api");
    }
}
