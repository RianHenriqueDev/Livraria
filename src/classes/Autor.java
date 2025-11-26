package classes;

import java.util.ArrayList;

public class Autor {

  String nomeAutor;
  String descricaoAutor;
  String generoAutor;
  int idade;
  private ArrayList<Livro> livros = new ArrayList<>();


  public Autor(String nomeAutor, String descricaoAutor, String generoAutor, int idade) {
      this.nomeAutor = nomeAutor;
      this.descricaoAutor = descricaoAutor;
      this.generoAutor = generoAutor;
      this.idade = idade;
  }

    public ArrayList<Livro> getLivros() {
        return livros;
    }

    public void setLivros(ArrayList<Livro> livros) {
        this.livros = livros;
    }


    public String getNomeAutor() {
        return nomeAutor;
    }

    public void setNomeAutor(String nomeAutor) {
        this.nomeAutor = nomeAutor;
    }

    public String getDescricaoAutor() {
        return descricaoAutor;
    }

    public void setDescricaoAutor(String descricaoAutor) {
        this.descricaoAutor = descricaoAutor;
    }

    public String getGeneroAutor() {
        return generoAutor;
    }

    public void setGeneroAutor(String generoAutor) {
        this.generoAutor = generoAutor;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}
