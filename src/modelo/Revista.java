package modelo;

public class Revista extends ItemAcervo {
    private String edicao;

    public Revista(String codigo, String titulo, String edicao) {
        super(codigo, titulo);
        this.edicao = edicao;
    }

    @Override
    public int prazoDias() {
        return 7;
    }

    public String getEdicao() {
        return edicao;
    }

    @Override
    public String toString() {
        return "REVISTA - " + super.toString() + " | Edição: " + edicao;
    }
}