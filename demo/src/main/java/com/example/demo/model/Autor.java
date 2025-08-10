package com.example.demo.model;

import com.example.demo.dto.AutorDTO;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "autores")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nome;

    private Integer anoNascimento;

    private Integer anoMorte;

    @OneToMany(mappedBy = "autor",cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Livro> livros;

    public Autor(String nome, Integer anoNascimento, Integer anoMorte) {
        this.nome = nome;
        this.anoNascimento = anoNascimento;
        this.anoMorte = anoMorte;
    }

    public Autor(List<AutorDTO> dadosAutor){
        this.nome = dadosAutor.get(0).nome();
        this.anoNascimento = dadosAutor.get(0).anoNascimento();
        this.anoMorte =dadosAutor.get(0).anoNascimento();
    }

    public Autor (){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getAnoNascimento() {
        return anoNascimento;
    }

    public void setAnoNascimento(Integer anoNascimento) {
        this.anoNascimento = anoNascimento;
    }

    public Integer getAnoMorte() {
        return anoMorte;
    }

    public void setAnoMorte(Integer anoMorte) {
        this.anoMorte = anoMorte;
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public void setLivros(List<Livro> livros) {
        this.livros = livros;
    }

    @Override
    public String toString() {
        return "----- AUTOR -----" +"\n"+
                "Nome: " + nome + '\n' +
                "Ano de Nascimento: " + anoNascimento + "\n"+
                "Ano da Morte: " + anoMorte+"\n"+
                "Livros: "+livros.stream()
                .map(Livro::getTitulo)
                .toList();
    }
}
