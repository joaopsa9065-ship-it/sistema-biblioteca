package modelo;

public enum TipoUsuario {
    ALUNO(3),
    PROFESSOR(10);

    private final int limiteEmprestimos;

    TipoUsuario(int limiteEmprestimos) {
        this.limiteEmprestimos = limiteEmprestimos;
    }

    public int getLimiteEmprestimos() {
        return limiteEmprestimos;
    }
}