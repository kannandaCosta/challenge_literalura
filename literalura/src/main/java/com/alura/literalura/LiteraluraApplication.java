package com.alura.literalura;

import java.util.Scanner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class LiteraluraApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(LiteraluraApplication.class, args);

        LivroDAO livroDAO = context.getBean(LivroDAO.class);
        BuscaLivroAPI buscaLivroAPI = context.getBean(BuscaLivroAPI.class);
        BuscarLivrosRegistrados buscarLivrosRegistrados = context.getBean(BuscarLivrosRegistrados.class);
        BuscarAutoresRegistrados buscarAutoresRegistrados = context.getBean(BuscarAutoresRegistrados.class);
        ListaAutoresVivos listaAutoresVivos = context.getBean(ListaAutoresVivos.class);
        ListaLivroIdioma listaLivroIdioma = context.getBean(ListaLivroIdioma.class);

		Scanner scanner = new Scanner(System.in);
        int opcao;

        do {

             System.out.println("Bem vindo ao Challenge LiterAlura:");
            System.out.println("1- Buscar livro pelo título");
            System.out.println("2- Listar livros registrados");
            System.out.println("3- Listar autores registrados");
            System.out.println("4- Listar autores vivos em um determinado ano");
            System.out.println("5- Listar livros em um determinado idioma");
            System.out.println("0- Sair");
			System.out.println("Digite a opção desejada: ");

			opcao = scanner.nextInt();

			switch (opcao) {
                case 1:
					scanner.nextLine();
                    System.out.println("Opção 1 selecionada: Buscar livro pelo título");
                    String livro = scanner.nextLine();
					Livro l = buscaLivroAPI.buscaLivroPorNome(livro);
                    livroDAO.criaLivro(l);
                    break;
                case 2:
                    System.out.println("Opção 2 selecionada: Listar livros registrados");
                    scanner.nextLine();
                    buscarLivrosRegistrados.listarLivrosRegistrados();
                    break;
                case 3:
                    System.out.println("Opção 3 selecionada: Listar autores registrados");
                    scanner.nextLine();
                    buscarAutoresRegistrados.listarLivrosRegistrados();
                    break;
                case 4:
                    System.out.println("Opção 4 selecionada: Listar autores vivos em um determinado ano");
                    scanner.nextLine();
                    System.out.print("Indique o ano da consulta: ");
                    int ano = scanner.nextInt();
                    listaAutoresVivos.listaAutoresVivos(ano);
                    scanner.nextLine();
                    break;
                case 5:
                    System.out.println("Opção 5 selecionada: Listar livros em um determinado idioma");
                    scanner.nextLine();
                    System.out.print("Qual idioma [pt/en/es]? ");
                    String idioma = scanner.nextLine();
                    listaLivroIdioma.listaLivroIdioma(idioma);
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
            System.out.println();
        }while(opcao != 0);

        scanner.close();
    }
}