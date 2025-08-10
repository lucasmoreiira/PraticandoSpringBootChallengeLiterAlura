package com.example.demo.service;

import com.example.demo.dto.AutorDTO;
import com.example.demo.dto.LivroDTO;
import com.example.demo.dto.WrapperBook;
import com.example.demo.model.Autor;
import com.example.demo.model.Livro;

public class LivroMapper {

        public final LivroDTO wrapperToDTO(WrapperBook wrapper) {
            return wrapper.results().stream()
                    .map(book -> new LivroDTO(
                            book.titulo(),
                            book.idiomas(),
                            book.autor(),
                            book.numeroDownloads()
                    ))
                    .toList().get(0);
        }

        public Livro converterParaEntidade(LivroDTO dto){
            Autor autor = new Autor();
            autor.setNome(dto.autor().get(0).nome());
            autor.setAnoNascimento(dto.autor().get(0).anoNascimento());
            autor.setAnoMorte(dto.autor().get(0).anoMorte());

            Livro livro = new Livro(dto);
            livro.setAutor(autor);

            return livro;
        }

    }
