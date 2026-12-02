package modelo;

public class Livro extends ItemAcervo {
    private String autor;
    private String isbn;

    public Livro(String codigo, String titulo, String autor, String isbn) {
        super(codigo, titulo);
        this.autor = autor;
        this.isbn = isbn;
    }

    @Override
    public int prazoDias() {
        return 14;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    @Override
    public String toString() {
        return "LIVRO - " + super.toString() + " | Autor: " + autor + " | ISBN: " + isbn;
    }
}