package com.alura.literalura;

import java.util.List;

public class Gutendex {
    private int count;
    private String next;
    private String previous;
    private List<Livro> results;

    public Gutendex(){}

    // Construtor
    public Gutendex(int count, String next, String previous, List<Livro> results) {
        this.count = count;
        this.next = next;
        this.previous = previous;
        this.results = results;
    }

    // Getters e Setters
    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }

    public String getNext() { return next; }
    public void setNext(String next) { this.next = next; }

    public String getPrevious() { return previous; }
    public void setPrevious(String previous) { this.previous = previous; }

    public List<Livro> getResults() { return results; }
    public void setResults(List<Livro> results) { this.results = results; }

    public Livro buscaLivroPorNome(String nome) {
        return this.results.stream().filter(livro -> livro.isBook(nome)).findFirst().get();
    }
}
