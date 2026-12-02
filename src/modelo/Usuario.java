package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Usuario {
    private String nome;
    private String matricula;
    private TipoUsuario perfil;
    private List<Emprestimo> emprestimosAtivos;

    public Usuario(String nome, String matricula, TipoUsuario perfil) {
        this.nome = nome;
        this.matricula = matricula;
        this.perfil = perfil;
        this.emprestimosAtivos = new ArrayList<>();
    }

    public boolean podeEmprestar() {
        return emprestimosAtivos.size() < perfil.getLimiteEmprestimos();
    }

    public void adicionarEmprestimo(Emprestimo emprestimo) {
        emprestimosAtivos.add(emprestimo);
    }

    public void removerEmprestimo(Emprestimo emprestimo) {
        emprestimosAtivos.remove(emprestimo);
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public TipoUsuario getPerfil() {
        return perfil;
    }

    public List<Emprestimo> getEmprestimosAtivos() {
        return Collections.unmodifiableList(emprestimosAtivos);
    }

    @Override
    public String toString() {
        return "[" + matricula + "] " + nome + " (" + perfil + ") - Empréstimos ativos: "
                + emprestimosAtivos.size() + "/" + perfil.getLimiteEmprestimos();
    }
}