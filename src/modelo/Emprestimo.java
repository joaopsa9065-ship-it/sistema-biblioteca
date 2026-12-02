package modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Emprestimo {
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Usuario usuario;
    private ItemAcervo item;
    private LocalDate dataRetirada;
    private LocalDate dataPrevista;
    private boolean ativo;

    public Emprestimo(Usuario usuario, ItemAcervo item) {
        this.usuario = usuario;
        this.item = item;
        this.dataRetirada = LocalDate.now();
        this.dataPrevista = this.dataRetirada.plusDays(item.prazoDias());
        this.ativo = true;
    }

    public void finalizar() {
        this.ativo = false;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public ItemAcervo getItem() {
        return item;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public LocalDate getDataPrevista() {
        return dataPrevista;
    }

    public boolean isAtivo() {
        return ativo;
    }

    @Override
    public String toString() {
        return "Item: [" + item.getCodigo() + "] " + item.getTitulo()
                + " | Usuário: " + usuario.getNome() + " (" + usuario.getMatricula() + ")"
                + " | Retirada: " + dataRetirada.format(FORMATO_DATA)
                + " | Devolução prevista: " + dataPrevista.format(FORMATO_DATA);
    }
}