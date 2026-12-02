package modelo;

import excecoes.ItemIndisponivelException;

public abstract class ItemAcervo {
    private String codigo;
    private String titulo;
    private boolean disponivel;

    public ItemAcervo(String codigo, String titulo) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.disponivel = true;
    }

    public abstract int prazoDias();

    public void emprestar() throws ItemIndisponivelException {
        if (!disponivel) {
            throw new ItemIndisponivelException("O item '" + titulo + "' já está emprestado.");
        }
        this.disponivel = false;
    }

    public void devolver() {
        this.disponivel = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    @Override
    public String toString() {
        String status = disponivel ? "Disponível" : "Emprestado";
        return "[" + codigo + "] " + titulo + " | Prazo: " + prazoDias() + " dias | " + status;
    }
}