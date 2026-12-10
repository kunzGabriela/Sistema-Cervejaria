package Cervejaria;

import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TelaMenu extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JMenuBar menuBar;
	private JMenu mnNewMenu;
	private JMenuItem mntmNewMenuItem;
	private JMenuItem mntmNewMenuItem_1;
	private JMenuItem mntmNewMenuItem_2;
	private JMenu mnNewMenu_1;
	private JMenu mnNewMenu_2;
	private JMenuItem mntmNewMenuItem_3;
	private JMenu mnNewMenu_3;
	private JMenuItem mntmNewMenuItem_4;
	private JMenuItem mntmNewMenuItem_5;
	private JMenuItem mntmNewMenuItem_6;
	private JMenuItem mntmComparacao;
	private JMenuItem mntmHistorico;
	public static Usuario usuarioAtual = null;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
					TelaMenu frame = new TelaMenu();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public TelaMenu() {
		initComponents();
		setContentPane(new PaginaInicial());
		setLocationRelativeTo(null);
	}

	private ImageIcon carregarIcone(String caminho) {
		ImageIcon icon = new ImageIcon(getClass().getResource(caminho));
		Image img = icon.getImage().getScaledInstance(15, 15, Image.SCALE_SMOOTH);
		ImageIcon iconPequena = new ImageIcon(img);
		return iconPequena;
	}

	private void initComponents() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new LineBorder(new Color(0, 0, 0), 2));
		setContentPane(contentPane);

		ImageIcon iconTelaInicial = carregarIcone("/img/inicio.png");
		ImageIcon iconUsuario = carregarIcone("/img/usuario.jpg");
		ImageIcon iconSair = carregarIcone("/img/sair.png");
		ImageIcon iconCerveja = carregarIcone("/img/cerveja.png");

		menuBar = new JMenuBar();
		menuBar.setBorder(new LineBorder(new Color(0, 0, 0)));
		setJMenuBar(this.menuBar);
		mnNewMenu_3 = new JMenu("Tela Inicial");
		this.mnNewMenu_3.setForeground(new Color(0, 0, 0));
		mnNewMenu_3.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				setContentPane(new PaginaInicial());
				revalidate();
				repaint();
			}
		});
		mnNewMenu_3.setIcon(iconTelaInicial);

		menuBar.add(this.mnNewMenu_3);

		mnNewMenu = new JMenu("Usuário");
		this.mnNewMenu.setForeground(new Color(0, 0, 0));
		mnNewMenu.setIcon(iconUsuario);
		menuBar.add(this.mnNewMenu);

		mntmNewMenuItem = new JMenuItem("Logar");
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setContentPane(new TelaLogin());
				setVisible(true);
			}
		});
		mnNewMenu.add(this.mntmNewMenuItem);

		mntmNewMenuItem_1 = new JMenuItem("Cadastrar");
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setContentPane(new TelaCadastro());
				setVisible(true);
			}
		});

		mnNewMenu.add(this.mntmNewMenuItem_1);
		mntmNewMenuItem_2 = new JMenuItem("Editar");
		mntmNewMenuItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setContentPane(new TelaEditarUsuario());
				setVisible(true);
			}
		});

		mnNewMenu.add(this.mntmNewMenuItem_2);

		mnNewMenu_1 = new JMenu("Cerveja");
		this.mnNewMenu_1.setForeground(new Color(0, 0, 0));
		mnNewMenu_1.setIcon(iconCerveja);
		menuBar.add(this.mnNewMenu_1);

		mntmNewMenuItem_3 = new JMenuItem("Cadastrar");
		mntmNewMenuItem_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (TelaMenu.usuarioAtual == null) {
					JOptionPane.showMessageDialog(null, "Você precisa fazer login primeiro!");
					return;
				}
				setContentPane(new TelaCadastroCerveja());
				setVisible(true);
			}
		});

		mnNewMenu_1.add(this.mntmNewMenuItem_3);

		mntmNewMenuItem_4 = new JMenuItem("Listar Cervejas");
		mntmNewMenuItem_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (TelaMenu.usuarioAtual == null) {
					JOptionPane.showMessageDialog(null, "Você precisa fazer login primeiro!");
					return;
				}
				TelaListaCerveja tela = new TelaListaCerveja();
				setContentPane(tela);
				setVisible(true);
			}
		});

		mnNewMenu_1.add(this.mntmNewMenuItem_4);

		mntmNewMenuItem_5 = new JMenuItem("Galeria de Rótulos");
		mntmNewMenuItem_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (TelaMenu.usuarioAtual == null) {
					JOptionPane.showMessageDialog(null, "Você precisa fazer login primeiro!");
					return;
				}
				TelaGaleriaRotulos tela = new TelaGaleriaRotulos();
				setContentPane(tela);
				setVisible(true);

			}
		});
		mnNewMenu_1.add(this.mntmNewMenuItem_5);
		mntmNewMenuItem_6 = new JMenuItem("Estatísticas");
		mntmNewMenuItem_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (TelaMenu.usuarioAtual == null) {
					JOptionPane.showMessageDialog(null, "Você precisa fazer login primeiro!");
					return;
				}
				TelaEstatisticas estatisticas = new TelaEstatisticas();
				setContentPane(estatisticas);
				estatisticas.carregarDados();
				revalidate();
				repaint();
			}
		});

		mntmComparacao = new JMenuItem("Comparar Cervejas");
		mntmComparacao.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (TelaMenu.usuarioAtual == null) {
					JOptionPane.showMessageDialog(null, "Você precisa fazer login primeiro!");
					return;
				}
				setContentPane(new TelaComparacaoCerveja());
				revalidate();
				repaint();
			}
		});
		mnNewMenu_1.add(mntmComparacao);
		mnNewMenu_1.add(this.mntmNewMenuItem_6);

		mntmHistorico = new JMenuItem("Histórico de Degustações");

		mntmHistorico.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (TelaMenu.usuarioAtual == null) {
					JOptionPane.showMessageDialog(null, "Você precisa fazer login primeiro!");
					return;
				}
				TelaHistoricoDegustacoes tela = new TelaHistoricoDegustacoes();
				setContentPane(tela);
				revalidate();
				repaint();
			}
		});

		mnNewMenu_1.add(this.mntmHistorico);

		mnNewMenu_2 = new JMenu("Sair");
		this.mnNewMenu_2.setForeground(new Color(234, 0, 0));
		mnNewMenu_2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				System.exit(0);
			}
		});
		mnNewMenu_2.setIcon(iconSair);
		menuBar.add(this.mnNewMenu_2);
	}
}
