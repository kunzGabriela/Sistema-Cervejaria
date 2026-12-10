package Cervejaria;

import javax.swing.JPanel;
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import javax.swing.border.LineBorder;
import javax.swing.JPasswordField;

public class TelaCadastro extends JPanel {

	private static final long serialVersionUID = 1L;

	private JLabel lbcadastro;
	private JLabel lbEmail;
	private JLabel lbSenha;
	private JTextField txtemail;
	private JLabel lbNome;
	private JTextField txtnome;
	private JButton btCadastrar;
	private JPasswordField txtsenha;
	private JLabel lblNewLabel;

	public TelaCadastro() {
		initComponents();
	}

	private void initComponents() {
		setBorder(new LineBorder(new Color(0, 0, 0), 4));
		setBackground(new Color(253, 206, 111));
		setBounds(100, 100, 800, 600);
		setLayout(new MigLayout("", "[grow][][grow][][grow]", "[grow][][][][][][][][][grow]"));

		lbcadastro = new JLabel("Cadastro");
		lbcadastro.setFont(new Font("Stencil", Font.BOLD, 35));
		add(this.lbcadastro, "cell 1 1 3 1,alignx center");

		lbNome = new JLabel("Nome:");
		lbNome.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(this.lbNome, "cell 1 3,alignx left");

		txtnome = new JTextField();
		txtnome.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtnome.setBackground(new Color(255, 255, 255));
		add(this.txtnome, "cell 2 3,growx");
		txtnome.setColumns(10);

		lbEmail = new JLabel("Email:");
		lbEmail.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(this.lbEmail, "cell 1 4");

		txtemail = new JTextField();
		txtemail.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtemail.setBackground(new Color(255, 255, 255));
		add(this.txtemail, "cell 2 4,growx");
		txtemail.setColumns(10);

		lbSenha = new JLabel("Senha:");
		lbSenha.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(this.lbSenha, "cell 1 5,alignx left");

		txtsenha = new JPasswordField();
		txtsenha.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtsenha.setBackground(new Color(255, 255, 255));
		add(this.txtsenha, "cell 2 5,growx");
		txtsenha.setColumns(10);

		btCadastrar = new JButton("  Cadastrar  ");
		btCadastrar.setBackground(new Color(0, 0, 0));
		btCadastrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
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
				Usuario user = new Usuario();
				user.setNome(nome);
				user.setEmail(email);
				user.setSenha(senha);

				UsuarioDAO dao = new UsuarioDAO();

				if (dao.usuarioExiste(user)) {
					JOptionPane.showMessageDialog(null, "Esse email já está cadastrado!");
					return;
				}

				dao.Adicionar(user);

				txtnome.setText("");
				txtemail.setText("");
				txtsenha.setText("");
			}
		});
		btCadastrar.setFont(new Font("Arial", Font.BOLD, 19));
		add(this.btCadastrar, "cell 1 7 3 1,alignx center");

		lblNewLabel = new JLabel(" possui uma conta? Faça o login");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));
		add(this.lblNewLabel, "cell 1 8 3 1,alignx center");
	}

}
