package app;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import excecoes.ItemIndisponivelException;
import excecoes.LimiteDeEmprestimosException;
import excecoes.NaoEncontradoException;
import excecoes.OperacaoInvalidaException;
import modelo.Biblioteca;
import modelo.DVD;
import modelo.Emprestimo;
import modelo.ItemAcervo;
import modelo.Livro;
import modelo.Revista;
import modelo.TipoUsuario;
import modelo.Usuario;

public class TelaBiblioteca extends JFrame {
    private static final long serialVersionUID = 1L;

    private final Biblioteca biblioteca;

    private JTextArea areaAcervo;
    private JTextArea areaUsuarios;
    private JTextArea areaEmprestimos;

    public TelaBiblioteca(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;

        setTitle("Sistema de Biblioteca");
        setSize(760, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Acervo", criarPainelAcervo());
        abas.addTab("Usuários", criarPainelUsuarios());
        abas.addTab("Empréstimos e Devoluções", criarPainelEmprestimos());

        add(abas);
        atualizarListagens();
    }

    private JPanel criarPainelAcervo() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridLayout(6, 2, 8, 8));

        JComboBox<String> cbTipo = new JComboBox<>(new String[] { "Livro", "Revista", "DVD" });
        JTextField txtCodigo = new JTextField();
        JTextField txtTitulo = new JTextField();
        JLabel lblExtra1 = new JLabel("Autor:");
        JTextField txtExtra1 = new JTextField();
        JLabel lblExtra2 = new JLabel("ISBN:");
        JTextField txtExtra2 = new JTextField();
        JButton btnCadastrar = new JButton("Cadastrar Item");
        JButton btnRemover = new JButton("Remover Item");

        cbTipo.addActionListener(e -> {
            String tipo = (String) cbTipo.getSelectedItem();
            if ("Livro".equals(tipo)) {
                lblExtra1.setText("Autor:");
                lblExtra2.setText("ISBN:");
                txtExtra2.setEnabled(true);
            } else if ("Revista".equals(tipo)) {
                lblExtra1.setText("Edição:");
                lblExtra2.setText("(não utilizado)");
                txtExtra2.setText("");
                txtExtra2.setEnabled(false);
            } else {
                lblExtra1.setText("Duração (minutos):");
                lblExtra2.setText("(não utilizado)");
                txtExtra2.setText("");
                txtExtra2.setEnabled(false);
            }
        });

        btnCadastrar.addActionListener(e -> {
            String tipo = (String) cbTipo.getSelectedItem();
            String codigo = txtCodigo.getText().trim();
            String titulo = txtTitulo.getText().trim();
            String extra1 = txtExtra1.getText().trim();
            String extra2 = txtExtra2.getText().trim();

            if (codigo.isEmpty() || titulo.isEmpty() || extra1.isEmpty()
                    || ("Livro".equals(tipo) && extra2.isEmpty())) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos obrigatórios.",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                ItemAcervo novoItem;
                if ("Livro".equals(tipo)) {
                    novoItem = new Livro(codigo, titulo, extra1, extra2);
                } else if ("Revista".equals(tipo)) {
                    novoItem = new Revista(codigo, titulo, extra1);
                } else {
                    int duracao = Integer.parseInt(extra1);
                    novoItem = new DVD(codigo, titulo, duracao);
                }

                biblioteca.cadastrarItem(novoItem);
                txtCodigo.setText("");
                txtTitulo.setText("");
                txtExtra1.setText("");
                txtExtra2.setText("");
                atualizarListagens();
                JOptionPane.showMessageDialog(this, "Item cadastrado com sucesso!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "A duração do DVD deve ser um número inteiro.",
                        "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnRemover.addActionListener(e -> {
            String codigo = JOptionPane.showInputDialog(this, "Informe o código do item a remover:");
            if (codigo == null || codigo.trim().isEmpty()) {
                return;
            }

            try {
                biblioteca.removerItem(codigo.trim());
                atualizarListagens();
                JOptionPane.showMessageDialog(this, "Item removido com sucesso!");
            } catch (NaoEncontradoException | OperacaoInvalidaException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Não foi possível remover", JOptionPane.ERROR_MESSAGE);
            }
        });

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnRemover);

        form.add(new JLabel("Tipo de Item:"));
        form.add(cbTipo);
        form.add(new JLabel("Código:"));
        form.add(txtCodigo);
        form.add(new JLabel("Título:"));
        form.add(txtTitulo);
        form.add(lblExtra1);
        form.add(txtExtra1);
        form.add(lblExtra2);
        form.add(txtExtra2);
        form.add(new JLabel(""));
        form.add(painelBotoes);

        areaAcervo = new JTextArea();
        areaAcervo.setEditable(false);

        painel.add(form, BorderLayout.NORTH);
        painel.add(new JScrollPane(areaAcervo), BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarPainelUsuarios() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridLayout(4, 2, 8, 8));

        JTextField txtNome = new JTextField();
        JTextField txtMatricula = new JTextField();
        JComboBox<TipoUsuario> cbPerfil = new JComboBox<>(TipoUsuario.values());
        JButton btnCadastrar = new JButton("Cadastrar Usuário");
        JButton btnRemover = new JButton("Remover Usuário");

        btnCadastrar.addActionListener(e -> {
            String nome = txtNome.getText().trim();
            String matricula = txtMatricula.getText().trim();
            TipoUsuario perfil = (TipoUsuario) cbPerfil.getSelectedItem();

            if (nome.isEmpty() || matricula.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha nome e matrícula.",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            biblioteca.cadastrarUsuario(new Usuario(nome, matricula, perfil));
            txtNome.setText("");
            txtMatricula.setText("");
            atualizarListagens();
            JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!");
        });

        btnRemover.addActionListener(e -> {
            String matricula = JOptionPane.showInputDialog(this, "Informe a matrícula do usuário a remover:");
            if (matricula == null || matricula.trim().isEmpty()) {
                return;
            }

            try {
                biblioteca.removerUsuario(matricula.trim());
                atualizarListagens();
                JOptionPane.showMessageDialog(this, "Usuário removido com sucesso!");
            } catch (NaoEncontradoException | OperacaoInvalidaException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Não foi possível remover", JOptionPane.ERROR_MESSAGE);
            }
        });

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnRemover);

        form.add(new JLabel("Nome:"));
        form.add(txtNome);
        form.add(new JLabel("Matrícula:"));
        form.add(txtMatricula);
        form.add(new JLabel("Perfil:"));
        form.add(cbPerfil);
        form.add(new JLabel(""));
        form.add(painelBotoes);

        areaUsuarios = new JTextArea();
        areaUsuarios.setEditable(false);

        painel.add(form, BorderLayout.NORTH);
        painel.add(new JScrollPane(areaUsuarios), BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarPainelEmprestimos() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel topo = new JPanel(new BorderLayout(8, 8));
        JPanel campos = new JPanel(new GridLayout(2, 2, 8, 8));

        JTextField txtCodigoItem = new JTextField();
        JTextField txtMatriculaUsuario = new JTextField();

        campos.add(new JLabel("Código do Item:"));
        campos.add(txtCodigoItem);
        campos.add(new JLabel("Matrícula do Usuário (apenas para empréstimo):"));
        campos.add(txtMatriculaUsuario);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnEmprestar = new JButton("Realizar Empréstimo");
        JButton btnDevolver = new JButton("Devolver Item");

        btnEmprestar.addActionListener(e -> {
            String codigo = txtCodigoItem.getText().trim();
            String matricula = txtMatriculaUsuario.getText().trim();

            if (codigo.isEmpty() || matricula.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Informe o código do item e a matrícula do usuário.",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                Emprestimo emp = biblioteca.emprestar(codigo, matricula);
                txtCodigoItem.setText("");
                txtMatriculaUsuario.setText("");
                atualizarListagens();
                JOptionPane.showMessageDialog(this, "Empréstimo realizado!\n" + emp);
            } catch (NaoEncontradoException | ItemIndisponivelException | LimiteDeEmprestimosException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Operação não permitida", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnDevolver.addActionListener(e -> {
            String codigo = txtCodigoItem.getText().trim();

            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Informe o código do item a ser devolvido.",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                biblioteca.devolver(codigo);
                txtCodigoItem.setText("");
                atualizarListagens();
                JOptionPane.showMessageDialog(this, "Item devolvido com sucesso!");
            } catch (NaoEncontradoException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Erro na devolução", JOptionPane.ERROR_MESSAGE);
            }
        });

        botoes.add(btnEmprestar);
        botoes.add(btnDevolver);

        topo.add(campos, BorderLayout.CENTER);
        topo.add(botoes, BorderLayout.SOUTH);

        areaEmprestimos = new JTextArea();
        areaEmprestimos.setEditable(false);

        painel.add(topo, BorderLayout.NORTH);
        painel.add(new JScrollPane(areaEmprestimos), BorderLayout.CENTER);
        return painel;
    }

    private void atualizarListagens() {
        StringBuilder sbAcervo = new StringBuilder("=== ACERVO DA BIBLIOTECA ===\n");
        List<ItemAcervo> itens = biblioteca.listarAcervo();
        if (itens.isEmpty()) {
            sbAcervo.append("Nenhum item cadastrado.\n");
        } else {
            for (ItemAcervo item : itens) {
                sbAcervo.append(item).append("\n");
            }
        }
        areaAcervo.setText(sbAcervo.toString());

        StringBuilder sbUsuarios = new StringBuilder("=== USUÁRIOS CADASTRADOS ===\n");
        List<Usuario> usuarios = biblioteca.listarUsuarios();
        if (usuarios.isEmpty()) {
            sbUsuarios.append("Nenhum usuário cadastrado.\n");
        } else {
            for (Usuario usuario : usuarios) {
                sbUsuarios.append(usuario).append("\n");
            }
        }
        areaUsuarios.setText(sbUsuarios.toString());

        StringBuilder sbEmprestimos = new StringBuilder("=== EMPRÉSTIMOS ATIVOS ===\n");
        List<Emprestimo> ativos = biblioteca.listarEmprestimosAtivos();
        if (ativos.isEmpty()) {
            sbEmprestimos.append("Nenhum empréstimo ativo no momento.\n");
        } else {
            for (Emprestimo emp : ativos) {
                sbEmprestimos.append(emp).append("\n");
            }
        }
        areaEmprestimos.setText(sbEmprestimos.toString());
    }
}