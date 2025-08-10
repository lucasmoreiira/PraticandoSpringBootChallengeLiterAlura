package com.example.demo.model;

import com.example.demo.dto.AutorDTO;
import com.example.demo.dto.LivroDTO;
import jakarta.persistence.*;

import java.util.List;


@Entity
@Table(name="livros")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    @ManyToOne(cascade = CascadeType.ALL)
    private Autor autor;

    private String idioma;

    private int downloads;

    public Livro(){}

    public Livro(String titulo, List<String>idioma, int downloads) {
        this.titulo = titulo;
        this.idioma = idioma.get(0);
        this.downloads = downloads;
    }

    public Livro(LivroDTO dadosLivro) {
        this.titulo =dadosLivro.titulo();
        this.idioma = dadosLivro.idiomas().get(0);
        this.downloads= dadosLivro.numeroDownloads();
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getDownloads() {
        return downloads;
    }

    public void setDownloads(int downloads) {
        this.downloads = downloads;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    @Override
    public String toString() {
        return "----- LIVRO -----"+"\n"+
                "Titulo: " + titulo + '\n' +
                "Idioma: " + idioma + '\n'+
                "Número de downloads: " + downloads+"\n"+
                "-----------------";
    }
}
