package classes;

import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Autor> autores  = new ArrayList<>();
    private ArrayList<Livro> livros  = new ArrayList<>();


    public boolean isEmprestado(int id,String nomeUsuario) {

        for (Livro livro: livros) {

            if (livro.id == id) {

                if(!livro.isDisponivel())  {
                    System.out.println("Livro Indisponível!");
                    return false;
                }

                livro.disponivel = false;
                livro.emprestadoPara = nomeUsuario;

                System.out.println("Livro pego Emprestado!");

                return true;



            }
        }
        System.out.println("Livro não encontrado!");
        return false;
    }


    public ArrayList<Autor> getAutores() {
        return autores;
    }

    public void setAutores(ArrayList<Autor> autores) {
        this.autores = autores;
    }

    public ArrayList<Livro> getLivros() {
        return livros;
    }

    public void setLivros(ArrayList<Livro> livros) {
        this.livros = livros;
    }

    public Livro getLivrosByAutorName(String autor) {

        for (Livro livro : livros) {
            if (livro.autor.equals(autor)) {
                return livro;
            }
        }
        return null;
    }

    public ArrayList<Livro> getLivrosDisponiveis() {

        ArrayList<Livro> dispLivros = new ArrayList<>();

        for (Livro livro : livros) {
             if (livro.disponivel) {
                 dispLivros.add(livro);
             }

        }

        return dispLivros;

    }


}
