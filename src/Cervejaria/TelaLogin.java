package Cervejaria;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import net.miginfocom.swing.MigLayout;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import javax.swing.border.LineBorder;
import javax.swing.JPasswordField;

public class TelaLogin extends JPanel {

	private static final long serialVersionUID = 1L;
	private JLabel lblNewLabel;
	private JTextField txtemail;
	private JLabel lbEmail;
	private JLabel lbSenha;
	private JButton bt;
	private JPasswordField txtsenha;
	private JLabel lblNewLabel_1;

	public TelaLogin() {
		initComponents();
	}

	private void initComponents() {
		setBorder(new LineBorder(new Color(0, 0, 0), 4));
		setBackground(new Color(253, 206, 111));
		setBounds(100, 100, 800, 600);
		setLayout(new MigLayout("", "[grow][][grow][][grow]", "[grow][][][][][][][][grow]"));

		lblNewLabel = new JLabel("Login");
		lblNewLabel.setFont(new Font("Stencil", Font.BOLD, 35));
		add(this.lblNewLabel, "cell 1 1 3 1,alignx center");

		lbEmail = new JLabel("Email:");
		lbEmail.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(this.lbEmail, "cell 1 3,alignx left");

		txtemail = new JTextField();
		txtemail.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtemail.setBackground(new Color(255, 255, 255));
		add(this.txtemail, "cell 2 3,growx");
		txtemail.setColumns(10);

		lbSenha = new JLabel("Senha:");
		lbSenha.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(this.lbSenha, "cell 1 4,alignx left");

		txtsenha = new JPasswordField();
		txtsenha.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtsenha.setBackground(new Color(255, 255, 255));
		add(this.txtsenha, "cell 2 4,growx");
		txtsenha.setColumns(10);

		bt = new JButton("  Entrar  ");
		bt.setBackground(new Color(0, 0, 0));
		bt.setFont(new Font("Arial", Font.BOLD, 20));
		bt.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String email = txtemail.getText().trim();
				String senha = new String(txtsenha.getPassword()).trim();

				if (email.isEmpty() || senha.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Preencha todos os campos!");
					return;
				}
				UsuarioDAO dao = new UsuarioDAO();
				boolean loginValido = dao.validarLogin(email, senha);
				if (loginValido) {
					Usuario usuario = dao.buscarPorEmail(email);

			    if (usuario != null) {
					TelaMenu.usuarioAtual = usuario;
					JOptionPane.showMessageDialog(null, "Login realizado com sucesso!");

					TelaMenu menu = (TelaMenu) javax.swing.SwingUtilities.getWindowAncestor(TelaLogin.this);
					menu.setContentPane(new PaginaInicial());
					menu.revalidate();
					menu.repaint();
					} else {
						JOptionPane.showMessageDialog(null, "Não foi possível carregar os dados do usuário!");
					}
				} else {
					JOptionPane.showMessageDialog(null, "Email ou senha incorretos!");
				}
			}
		});

		add(this.bt, "cell 1 6 3 1,alignx center");
		lblNewLabel_1 = new JLabel("Ainda não possui uma conta? Cadastre-se");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		add(this.lblNewLabel_1, "cell 1 7 3 1,alignx center");

	}
}
