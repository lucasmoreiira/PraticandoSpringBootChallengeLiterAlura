package com.example.demo.principal;




import com.example.demo.dto.AutorDTO;
import com.example.demo.dto.LivroDTO;
import com.example.demo.dto.WrapperBook;
import com.example.demo.model.Autor;
import com.example.demo.model.Idioma;
import com.example.demo.model.Livro;

import com.example.demo.repository.AutorRepository;
import com.example.demo.repository.LivroRepository;
import com.example.demo.service.ConsumoAPI;
import com.example.demo.service.ConverteDados;
import com.example.demo.service.LivroMapper;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal{

    private LivroMapper conversorDTO = new LivroMapper();
    private ConverteDados conversor = new ConverteDados();
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private Scanner leitura = new Scanner(System.in);
    private LivroRepository repositorio;
    private AutorRepository autorRepositorio;

    public Principal(LivroRepository repositorio, AutorRepository autorRepositorio){
        this.repositorio=repositorio;
        this.autorRepositorio=autorRepositorio;
    }

    public void exibeMenu () {
        var opcao = -1;
            while(opcao != 0) {
                var menu = """
                        1- Buscar livro pelo titulo
                        2 - listar livros registrados
                        3 - listar autores registrados
                        4 - listar autores vivos em um determinado ano
                        5 - listar livros em um determinado idioma
                        0 - sair
                        """;
                    System.out.println(menu);
                    opcao =leitura.nextInt();
                    leitura.nextLine();

                    switch (opcao){
                    case 1:
                        buscarLivroWeb();
                        break;
                    case 2:
                        listarLivrosRegistrados();
                        break;
                    case 3:
                        listarAutoreRegistrados();
                        break;
                    case 4:
                        listarAutoresVivosPorAno();
                        break;
                    case 5:
                        listarLivrosPorIdioma();
                        break;
                    case 0:
                        System.out.println("Saindo...");
                        break;
                        default:
                            System.out.println("Opção invalida");
                }
            }
    }


    private void buscarLivroWeb(){
        LivroDTO dadosLivro = getDadosLivro();
        Livro livro = conversorDTO.converterParaEntidade(dadosLivro);
        System.out.println(livro);
        repositorio.save(livro);
    }

    private LivroDTO getDadosLivro(){
            System.out.println("Digite o nome do titulo:");
            String titulo = leitura.nextLine();
            var json = consumoAPI.obterDados(titulo);
            WrapperBook wrapperBook = conversor.obterDados(json, WrapperBook.class);
            LivroDTO livroDTO= conversorDTO.wrapperToDTO(wrapperBook);
            return livroDTO;
    }

    private void listarLivrosRegistrados() {
        List<Livro> livros = repositorio.findAll();
        livros.forEach(System.out::println);
    }

    private void listarAutoreRegistrados() {
        List<Autor> autor = autorRepositorio.findAll();
        autor.forEach(System.out::println);
    }

    private void listarAutoresVivosPorAno() {
        System.out.println("Digite o ano que deseja:");
        var ano = leitura.nextInt();
        List<Autor> autores = autorRepositorio.findByAno(ano);
        autores.forEach(System.out::println);
    }

    private void listarLivrosPorIdioma(){
        System.out.println( """
                Insira o idioma para realizar a busca:
                es - espanhol
                en - ingles
                fr - francês
                pt - português
                """);
        var escolha = leitura.nextLine();
        List<Livro> livros = repositorio.findAll();
        String idioma = Idioma.findIdioma(escolha);
        List<Livro> livrosComOIdioma =livros.stream()
                .filter(l -> l.getIdioma().equalsIgnoreCase(idioma))
                .toList();
        if(livrosComOIdioma.isEmpty()){
            System.out.println("Não foi encontrado livros com esse idioma!!!!");
        }
        livrosComOIdioma.forEach(System.out::println);
    }

}
