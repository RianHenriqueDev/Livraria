import classes.Autor;
import classes.Biblioteca;
import classes.Livro;

import java.util.ArrayList;
import java.util.Scanner;

public class Main  {
    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();
        Scanner input = new Scanner(System.in);

        biblioteca.getLivros().clear();

        Autor autor001 = new Autor("RianNildo","Entusiasta dos Livros","M",23);
        Autor autor002 = new Autor("Fernanda","Gosto muito de literatura e decidi utilizar minha criatividade","F",23);
        Autor autor003 = new Autor("Edinelson","Entusiasta dos Livros","M",33);

        Livro bela_e_fera = new Livro(1,"Bela e a Fera","Novo Livro","Romance",39.90,true,autor001);
        Livro raydalio = new Livro(2,"Ray Dalio","Novo Livro","Investimentos",99.90,false,autor002);
        Livro contoDeFadas = new Livro(3,"Conto de Fadas","Novo Livro","Animação",26.40,true,autor003);

        biblioteca.getLivros().add(bela_e_fera);
        biblioteca.getLivros().add(raydalio);
        biblioteca.getLivros().add(contoDeFadas);

        System.out.println("\nTemos alguns livros disponíveis, gostaria de olhar?");
        System.out.println("Basta digitar (s/n) para continuarmos.");
        System.out.println("Escolha a opção:");

        char option = input.next().charAt(0);

        if (option== 'n' || option == 'N') {

    input.close();

        }else if(option == 's'|| option == 'S') {

            System.out.println("\nAqui está nossos livros disponíveis: \n");
            for (Livro livro_disponivel : biblioteca.getLivrosDisponiveis()) {


                System.out.println("Id do Livro: " + livro_disponivel.getId());
                System.out.println("Titulo: " + livro_disponivel.getTitulo());
                System.out.println("Autor: " + livro_disponivel.getAutor().getNomeAutor());
                System.out.println("Preço: " + livro_disponivel.getPreco());
                System.out.println("Disponibilidade: " + livro_disponivel.isDisponivel());

            }

            System.out.println("\n\n");
            System.out.println("Deseja escolher algum livro?\n");
            System.out.println("Se sim, digite o ID do Livro, caso não, basta digitar (n/N)");

            String entradaUsuario = input.next();

            if(entradaUsuario.equalsIgnoreCase("n")) {
                input.close();
                return;
            }

            Livro livroSelecionado = null;

            for (Livro livro : biblioteca.getLivrosDisponiveis()) {
                if(livro.getId() == Integer.parseInt(entradaUsuario)) {
                    if(livro.isDisponivel()) {
                        livroSelecionado = livro;
                        break;
                    }
                }
            }

                System.out.println("\nLivro em questão:  \n");
                System.out.println("Titulo: " + livroSelecionado.getTitulo());
                System.out.println("Autor: " + livroSelecionado.getAutor().getNomeAutor());
                System.out.println("Preço: " + livroSelecionado.getPreco());
                System.out.println("Disponibilidade: " + livroSelecionado.isDisponivel());

                System.out.println("\n\n");
                System.out.println("Deseja pegar ele emprestado na Biblioteca? Digite (s/n)\n");

              String resposta = input.next();

              if(resposta.equals("s")) {

                  System.out.println("\n\nInsira o seu primeiro Nome.");

                  String nomeUsuario = input.next();

                  biblioteca.isEmprestado(livroSelecionado.getId(), nomeUsuario);

              }else {
                  System.out.println("Tudo bem, o livro continua na estante.");
                  input.close();
              }


        }else {
            System.out.println("Opção inválida.");
        }

        input.close();





    }
}