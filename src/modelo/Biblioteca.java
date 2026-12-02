package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import excecoes.ItemIndisponivelException;
import excecoes.LimiteDeEmprestimosException;
import excecoes.NaoEncontradoException;
import excecoes.OperacaoInvalidaException;

public class Biblioteca {
    private List<ItemAcervo> itens;
    private List<Usuario> usuarios;
    private List<Emprestimo> emprestimos;

    public Biblioteca() {
        this.itens = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
    }

    public void cadastrarItem(ItemAcervo item) {
        itens.add(item);
    }

    public void cadastrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public ItemAcervo buscarItem(String codigo) throws NaoEncontradoException {
        for (ItemAcervo item : itens) {
            if (item.getCodigo().equalsIgnoreCase(codigo)) {
                return item;
            }
        }
        throw new NaoEncontradoException("Item com código '" + codigo + "' não encontrado.");
    }

    public Usuario buscarUsuario(String matricula) throws NaoEncontradoException {
        for (Usuario usuario : usuarios) {
            if (usuario.getMatricula().equalsIgnoreCase(matricula)) {
                return usuario;
            }
        }
        throw new NaoEncontradoException("Usuário com matrícula '" + matricula + "' não encontrado.");
    }

    public Emprestimo emprestar(String codigoItem, String matriculaUsuario)
            throws NaoEncontradoException, ItemIndisponivelException, LimiteDeEmprestimosException {
        ItemAcervo item = buscarItem(codigoItem);
        Usuario usuario = buscarUsuario(matriculaUsuario);

        if (!usuario.podeEmprestar()) {
            throw new LimiteDeEmprestimosException(
                    "Usuário '" + usuario.getNome() + "' atingiu o limite de "
                            + usuario.getPerfil().getLimiteEmprestimos() + " empréstimos.");
        }

        item.emprestar();
        Emprestimo emprestimo = new Emprestimo(usuario, item);
        usuario.adicionarEmprestimo(emprestimo);
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    public void devolver(String codigoItem) throws NaoEncontradoException {
        for (Emprestimo emp : emprestimos) {
            if (emp.isAtivo() && emp.getItem().getCodigo().equalsIgnoreCase(codigoItem)) {
                emp.getItem().devolver();
                emp.getUsuario().removerEmprestimo(emp);
                emp.finalizar();
                return;
            }
        }
        throw new NaoEncontradoException("Nenhum empréstimo ativo encontrado para o item '" + codigoItem + "'.");
    }
    
    public void removerItem(String codigo) throws NaoEncontradoException, OperacaoInvalidaException {
        ItemAcervo item = buscarItem(codigo);
        if (!item.isDisponivel()) {
            throw new OperacaoInvalidaException(
                    "Não é possível remover '" + item.getTitulo() + "' porque o item está emprestado.");
        }
        itens.remove(item);
    }

    public void removerUsuario(String matricula) throws NaoEncontradoException, OperacaoInvalidaException {
        Usuario usuario = buscarUsuario(matricula);
        if (!usuario.getEmprestimosAtivos().isEmpty()) {
            throw new OperacaoInvalidaException(
                    "Não é possível remover '" + usuario.getNome() + "' porque há empréstimos ativos.");
        }
        usuarios.remove(usuario);
    }

    public List<ItemAcervo> listarAcervo() {
        return Collections.unmodifiableList(itens);
    }

    public List<Usuario> listarUsuarios() {
        return Collections.unmodifiableList(usuarios);
    }

    public List<Emprestimo> listarEmprestimosAtivos() {
        List<Emprestimo> ativos = new ArrayList<>();
        for (Emprestimo emp : emprestimos) {
            if (emp.isAtivo()) {
                ativos.add(emp);
            }
        }
        return ativos;
    }
}