package classes;

import java.util.ArrayList;

public class Livro {

    int id;
    String titulo;
    String descricao;
    String genero;
    double preco;
    boolean disponivel;
    String emprestadoPara;
    Autor autor;

    public Livro(int id,String titulo, String descricao, String genero, double preco, boolean disponivel,Autor autor) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.genero = genero;
        this.emprestadoPara = null;
        this.preco = preco;
        this.disponivel = disponivel;
        this.autor = autor;
    }


    public boolean isDisponivel() {
        return disponivel;
    }

    public double getPreco() {
        return preco;
    }



    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getId() {
        return id;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public String getEmprestadoPara() {
        return emprestadoPara;
    }

    public void setEmprestadoPara(String emprestadoPara) {
        this.emprestadoPara = emprestadoPara;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getGenero() {
        return genero;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
}
