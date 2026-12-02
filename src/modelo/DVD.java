package modelo;

public class DVD extends ItemAcervo {
    private int duracaoMinutos;

    public DVD(String codigo, String titulo, int duracaoMinutos) {
        super(codigo, titulo);
        this.duracaoMinutos = duracaoMinutos;
    }

    @Override
    public int prazoDias() {
        return 3;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    @Override
    public String toString() {
        return "DVD - " + super.toString() + " | Duração: " + duracaoMinutos + " min";
    }
}