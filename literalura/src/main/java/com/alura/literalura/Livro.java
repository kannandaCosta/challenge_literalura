package com.alura.literalura;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "livro")
public class Livro {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long gutendexId;

    @Column(name="titulo")
    private String title;

    @ManyToMany(
       cascade ={ CascadeType.PERSIST, CascadeType.MERGE},
       fetch = FetchType.EAGER
    )
    @JoinTable(
        name = "livro_autor",
        joinColumns = @JoinColumn(name = "livro_id"),
        inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    private List<Autor> autor;

    @Column(name="resumos")
    private String summaries;
    @Column(name="tradutores")
    private String translators;
    @Column(name = "assuntos")
    private String subjects;
    @Column(name="idiomas")
    private String languages;
    @Column(name="download")
    private int download_count;

    public Livro() {}

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id;}
    public Long getGutendexId() { return gutendexId; }
    public void setGutendexId(Long id) { this.gutendexId = id; }

    public boolean isBook(String title) {
        return this.title.equals(title);
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public List<Autor> getautor() { return autor; }
    public void setautor(List<Autor> autor) { this.autor = autor; }

    public String getSummaries() { return summaries; }
    public void setSummaries(List<String> summaries) { this.summaries = this.fromListToString(summaries); }

    public String getTranslators() { return translators; }
    public void setTranslators(List<String> translators) { this.translators = this.fromListToString(translators); }

    public String getSubjects() { return subjects; }
    public void setSubjects(List<String> subjects) { this.subjects = this.fromListToString(subjects); }

    public String getLanguages() { return languages; }
    public void setLanguages(List<String> languages) { this.languages = this.fromListToString(languages); }

    public int getDownload_count() { return download_count; }
    public void setDownload_count(int download_count) { this.download_count = download_count; }

    private String fromListToString(List<String> lista) {
        if (lista == null || lista.isEmpty()) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lista.size(); i++) {
            sb.append(lista.get(i));
            if (i < lista.size() - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return "Livro {" +
                "\n  id = " + id +
                "\n id gutendex: " + gutendexId + 
                ",\n  título = '" + title + '\'' +
                ",\n  autores = " + (autor != null ? autor.stream().map(Autor::getName).toList() : "[]") +
                ",\n  idiomas = " + languages +
                ",\n  assuntos = " + (subjects == null || subjects == "" ? "" : subjects) +
                ",\n  tradutores = " + (translators == null || translators == "" ? "" : translators) +
                ",\n  resumos = " + (summaries == null || summaries == "" ? "" : summaries) +
                ",\n  downloads = " + download_count +
                "\n}";
    }
}
