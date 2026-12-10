package Cervejaria;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.LinkedList;

import net.miginfocom.swing.MigLayout;

public class TelaEditarUsuario extends JPanel {

	private static final long serialVersionUID = 1L;

	private JLabel lbTitulo;
	private JLabel lbEmail;
	private JLabel lbSenha;
	private JTextField txtemail;
	private JLabel lbNome;
	private JLabel lbUsuario;
	private JTextField txtnome;
	private JButton btSalvar;
	private JPasswordField txtsenha;
	private JComboBox<Usuario> cbUsuarios;
	private LinkedList<Usuario> listaUsuarios;

	/**
	 * Create the panel.
	 */
	public TelaEditarUsuario() {
		initComponents();
		carregarUsuarios();
	}

	private void carregarUsuarios() {
		UsuarioDAO dao = new UsuarioDAO();
		listaUsuarios = dao.listarTodos();
		cbUsuarios.removeAllItems();
		for (Usuario u : listaUsuarios) {
			cbUsuarios.addItem(u);
		}
	}

	private void initComponents() {
		setBorder(new LineBorder(new Color(0, 0, 0), 4));
		setBackground(new Color(253, 206, 111));
		setBounds(100, 100, 800, 600);
		setLayout(new MigLayout("", "[grow][][grow][51.00][grow]", "[grow][][][][][][][][][][grow]"));

		lbTitulo = new JLabel("Editar Usuário");
		lbTitulo.setFont(new Font("Stencil", Font.BOLD, 35));
		add(this.lbTitulo, "cell 1 1 3 1,alignx center");

		lbUsuario = new JLabel("Selecionar Usuário:");
		lbUsuario.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lbUsuario, "cell 1 3");

		cbUsuarios = new JComboBox<Usuario>();
		cbUsuarios.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(cbUsuarios, "cell 2 3,growx");

		lbNome = new JLabel("Nome:");
		lbNome.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(this.lbNome, "cell 1 4,alignx right");

		txtnome = new JTextField();
		txtnome.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtnome.setBackground(new Color(255, 255, 255));
		add(this.txtnome, "cell 2 4,growx");
		txtnome.setColumns(10);

		lbEmail = new JLabel("Email:");
		lbEmail.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(this.lbEmail, "cell 1 5,alignx right");

		txtemail = new JTextField();
		txtemail.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtemail.setBackground(new Color(255, 255, 255));
		add(this.txtemail, "cell 2 5,growx");
		txtemail.setColumns(10);

		lbSenha = new JLabel("Senha:");
		lbSenha.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(this.lbSenha, "cell 1 6,alignx right");

		txtsenha = new JPasswordField();
		txtsenha.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtsenha.setBackground(new Color(255, 255, 255));
		add(this.txtsenha, "cell 2 6,growx");
		txtsenha.setColumns(10);

		cbUsuarios.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Usuario u = (Usuario) cbUsuarios.getSelectedItem();
				if (u != null) {
					txtnome.setText(u.getNome());
					txtemail.setText(u.getEmail());
					txtsenha.setText(u.getSenha());
				}
			}
		});

		btSalvar = new JButton(" Salvar Alterações ");
		btSalvar.setBackground(new Color(0, 0, 0));
		btSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Usuario u = (Usuario) cbUsuarios.getSelectedItem();
				if (u == null) {
					JOptionPane.showMessageDialog(null, "Selecione um usuário!");
					return;
				}

				String nome = txtnome.getText().trim();
				String email = txtemail.getText().trim();
				String senha = new String(txtsenha.getPassword()).trim();

				if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Preencha todos os campos!");
					return;
				}
				if (!email.contains("@")) {
					JOptionPane.showMessageDialog(null, "Email inválido! Deve conter '@'.");
					return;
				}
				u.setNome(nome);
				u.setEmail(email);
				u.setSenha(senha);

				UsuarioDAO dao = new UsuarioDAO();

				boolean atualizado = dao.atualizar(u);
				if (atualizado) {
					JOptionPane.showMessageDialog(null, "Dados atualizados com sucesso!");
					carregarUsuarios();
				} else {
					JOptionPane.showMessageDialog(null, "Erro ao atualizar usuário.");
				}
			}
		});
		btSalvar.setFont(new Font("Arial", Font.BOLD, 19));
		add(this.btSalvar, "cell 1 8 3 1,alignx center");
	}
}
