package Cervejaria;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.text.SimpleDateFormat;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

import net.miginfocom.swing.MigLayout;

public class TelaDetalhesCerveja extends JPanel {

	private static final long serialVersionUID = 1L;
	private JLabel lblTitulo;
	private JLabel lblNome;
	private JLabel lblEstilo;
	private JLabel lblTeor;
	private JLabel lblIbu;
	private JLabel lblFabricante;
	private JLabel lblPais;
	private JLabel lblData;
	private JLabel lblLocal;
	private JLabel lblNota;
	private JLabel lblComentarios;
	private JLabel img;
	private JLabel nome;
	private JLabel estilo;
	private JLabel teor;
	private JLabel pais;
	private JLabel fabricante;
	private JLabel nota;
	private JLabel local;
	private JScrollPane scrollComentarios;
	private JTextArea comentarios;

	private Cerveja cerveja;
	private JLabel ibu;
	private JLabel data;

	/**
	 * Create the panel.
	 */
	public TelaDetalhesCerveja(Cerveja c) {
		this.cerveja = c;

		initComponents();
		preencherDados();

	}

	public void preencherDados() {
		if (cerveja == null) {
			return;
		}
		nome.setText(cerveja.getNome());
		estilo.setText(cerveja.getEstilo());
		teor.setText(String.valueOf(cerveja.getTeor_alcoolico()));
		ibu.setText(String.valueOf(cerveja.getIbu()));
		pais.setText(cerveja.getPais());
		fabricante.setText(cerveja.getFabricante());
		nota.setText(String.valueOf(cerveja.getNota()));

		if (cerveja.getData_decustacao() != null) {
			SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
			data.setText(formato.format(cerveja.getData_decustacao()));
		}
		local.setText(cerveja.getLocal_decustacao());
		comentarios.setText(cerveja.getComentarios());

		carregarImagem(cerveja.getFoto());
	}

	public void carregarImagem(byte[] bytes) {
		if (bytes == null || bytes.length == 0) {
			img.setIcon(null);
			img.setText("Sem foto");
			return;
		}
		ImageIcon icon = new ImageIcon(bytes);
		Image escala = icon.getImage().getScaledInstance(130, 130, Image.SCALE_SMOOTH);
		img.setIcon(new ImageIcon(escala));
		img.setText("");
	}

	private void initComponents() {
		setBounds(100, 100, 1000, 800);
		setBackground(new Color(252, 197, 82));
		setBorder(new LineBorder(Color.BLACK, 4));
		setLayout(new MigLayout("", "[69.00,grow][][][grow][62.00,grow]", "[][][][][][][][][][][][][][][]"));

		lblTitulo = new JLabel("Detalhes da Degustação");
		lblTitulo.setForeground(new Color(0, 0, 0));
		lblTitulo.setFont(new Font("Stencil", Font.BOLD, 35));
		add(lblTitulo, "cell 3 0,alignx center,gapbottom 15");

		img = new JLabel("Sem foto");
		img.setHorizontalAlignment(SwingConstants.CENTER);
		img.setBorder(new LineBorder(new Color(0, 0, 0), 3));
		add(img, "cell 1 1 1 8,width 150,height 150");

		lblNome = new JLabel("Nome:");
		lblNome.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblNome, "flowx,cell 3 3");

		lblEstilo = new JLabel("Estilo:");
		lblEstilo.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblEstilo, "flowx,cell 3 4");

		lblTeor = new JLabel("Teor alcoólico:");
		lblTeor.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblTeor, "flowx,cell 3 5");

		lblIbu = new JLabel("IBU:");
		lblIbu.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblIbu, "flowx,cell 3 6,alignx left");

		lblFabricante = new JLabel("Fabricante:");
		lblFabricante.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblFabricante, "flowx,cell 3 7");

		lblPais = new JLabel("País:");
		lblPais.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblPais, "flowx,cell 3 8");

		lblData = new JLabel("Data:");
		lblData.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblData, "flowx,cell 3 9");

		lblLocal = new JLabel("Local:");
		lblLocal.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblLocal, "flowx,cell 3 10");

		lblNota = new JLabel("Nota:");
		lblNota.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblNota, "flowx,cell 3 11");

		lblComentarios = new JLabel("Comentários:");
		lblComentarios.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblComentarios, "cell 1 12");

		scrollComentarios = new JScrollPane();
		add(scrollComentarios, "cell 1 13 3 1,height 120,grow");

		comentarios = new JTextArea();
		this.comentarios.setBorder(new LineBorder(new Color(0, 0, 0), 2));
		comentarios.setLineWrap(true);
		comentarios.setWrapStyleWord(true);
		comentarios.setEditable(false);
		comentarios.setBackground(new Color(252, 197, 82));
		scrollComentarios.setViewportView(comentarios);

		teor = new JLabel();
		add(teor, "cell 3 5");

		nota = new JLabel();
		add(nota, "cell 3 11");

		fabricante = new JLabel();
		add(fabricante, "cell 3 7");

		local = new JLabel();
		add(local, "cell 3 10");

		this.ibu = new JLabel("");
		add(this.ibu, "cell 3 6");

		nome = new JLabel();
		add(nome, "cell 3 3");

		estilo = new JLabel();
		add(estilo, "cell 3 4");

		pais = new JLabel();
		add(pais, "cell 3 8");

		this.data = new JLabel("");
		add(this.data, "cell 3 9");
	}
}
