package Cervejaria;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;

import java.awt.Font;
import java.awt.Image;

import net.miginfocom.swing.MigLayout;
import java.awt.event.ActionListener;
import java.io.File;
import java.nio.file.Files;
import java.sql.Date;
import java.awt.event.ActionEvent;

public class TelaEditarCerveja extends JPanel {

	private static final long serialVersionUID = 1L;
	private JLabel lblTitulo;
	private JLabel lblNome;
	private JLabel lblEstilo;
	private JLabel lblTeor;
	private JLabel lblIbu;
	private JLabel lblPais;
	private JLabel lblFabricante;
	private JLabel lblData;
	private JLabel lblLocal;
	private JLabel lblNota;
	private JLabel lblComentarios;
	private JLabel lblFotoTitulo;
	private JTextField txtNome;
	private JTextField txtEstilo;
	private JTextField txtTeor;
	private JTextField txtIbu;
	private JTextField txtPais;
	private JTextField txtFabricante;
	private JTextField txtLocal;
	private JSpinner spData;
	private JSpinner spNota;
	private JTextArea txtComentarios;
	private JButton btnFoto;
	private JLabel lblFoto;
	private byte[] fotoBytes;
	private JButton btnSalvar;

	private Cerveja cerveja;
	private CervejaDAO dao = new CervejaDAO();

	/**
	 * Create the panel.
	 */
	public TelaEditarCerveja(Cerveja c) {
		this.cerveja = c;
		this.fotoBytes = c.getFoto();

		initComponents();
		preencherCampos();
	}

	private void preencherCampos() {
		txtNome.setText(cerveja.getNome());
		txtEstilo.setText(cerveja.getEstilo());
		txtTeor.setText(String.valueOf(cerveja.getTeor_alcoolico()));
		txtIbu.setText(String.valueOf(cerveja.getIbu()));
		txtPais.setText(cerveja.getPais());
		txtFabricante.setText(cerveja.getFabricante());
		txtLocal.setText(cerveja.getLocal_decustacao());
		spNota.setValue(cerveja.getNota());

		if (cerveja.getData_decustacao() != null) {
			spData.setValue(cerveja.getData_decustacao());
		}
		txtComentarios.setText(cerveja.getComentarios());

		if (fotoBytes != null) {
			ImageIcon imagem = new ImageIcon(fotoBytes);
			Image img = imagem.getImage().getScaledInstance(120, 90, Image.SCALE_SMOOTH);
			lblFoto.setIcon(new ImageIcon(img));
			lblFoto.setText("");
		} else {
			lblFoto.setText("Sem foto");
		}
	}

	private void salvarAlteracoes() {
		if (txtNome.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(null, "Informe o nome da cerveja!");
			return;
		}
		if (txtTeor.getText().trim().isEmpty() || txtIbu.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(null, "Preencha o teor alcoólico e o IBU!");
			return;
		}
		if (!txtTeor.getText().matches("[0-9]+([.,][0-9]+)?") || !txtIbu.getText().matches("[0-9]+")) {
			JOptionPane.showMessageDialog(null, "Digite apenas números no teor alcoólico e no IBU!");
			return;
		}
		cerveja.setNome(txtNome.getText());
		cerveja.setEstilo(txtEstilo.getText());
		cerveja.setTeor_alcoolico(Double.parseDouble(txtTeor.getText().replace(",", ".")));
		cerveja.setIbu(Integer.parseInt(txtIbu.getText()));
		cerveja.setPais(txtPais.getText());
		cerveja.setFabricante(txtFabricante.getText());
		cerveja.setLocal_decustacao(txtLocal.getText());
		java.util.Date dataUtil = (java.util.Date) spData.getValue();
		java.sql.Date dataSql = new java.sql.Date(dataUtil.getTime());
		cerveja.setData_decustacao(dataSql);
		cerveja.setNota(((Number) spNota.getValue()).doubleValue());
		cerveja.setComentarios(txtComentarios.getText());
		cerveja.setFoto(fotoBytes);

		dao.alterar(cerveja);
		JOptionPane.showMessageDialog(null, "Degustação alterada com sucesso!");
	}

	private void initComponents() {
		setBorder(new LineBorder(new Color(0, 0, 0), 4));
		setBackground(new Color(253, 206, 111));
		setBounds(100, 100, 1000, 800);
		setLayout(new MigLayout("", "[right][grow][][grow,right][][grow]",
				"[][][][][][][][][][][][][center][][22.00][][][][][][][][22.00][][][][44.00][][][][grow][][][][][][][38.00][][32.00][]"));

		lblTitulo = new JLabel("Editar Degustação");
		lblTitulo.setFont(new Font("Stencil", Font.BOLD, 35));
		add(lblTitulo, "cell 1 1 5 1,alignx center");

		lblNome = new JLabel("Nome:");
		lblNome.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblNome, "cell 2 4,alignx right");

		txtNome = new JTextField();
		txtNome.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(txtNome, "cell 3 4,growx");

		lblEstilo = new JLabel("Estilo:");
		lblEstilo.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblEstilo, "cell 2 5,alignx right");

		txtEstilo = new JTextField();
		txtEstilo.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(txtEstilo, "cell 3 5,growx");

		lblTeor = new JLabel("Teor alcoólico:");
		lblTeor.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblTeor, "cell 2 6,alignx right");

		txtTeor = new JTextField();
		txtTeor.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(txtTeor, "cell 3 6,growx");

		lblIbu = new JLabel("IBU:");
		lblIbu.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblIbu, "cell 2 7,alignx right");

		txtIbu = new JTextField();
		txtIbu.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(txtIbu, "cell 3 7,growx");

		lblPais = new JLabel("País:");
		lblPais.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblPais, "cell 2 8,alignx right");

		txtPais = new JTextField();
		txtPais.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(txtPais, "cell 3 8,growx");

		lblFabricante = new JLabel("Fabricante:");
		lblFabricante.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblFabricante, "cell 2 9,alignx right");

		txtFabricante = new JTextField();
		txtFabricante.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(txtFabricante, "cell 3 9,growx");

		lblData = new JLabel("Data degustação:");
		lblData.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblData, "cell 2 10,alignx right");

		spData = new JSpinner(new SpinnerDateModel());
		spData.setFont(new Font("Tahoma", Font.PLAIN, 15));
		JSpinner.DateEditor editorData = new JSpinner.DateEditor(spData, "dd-MM-yyyy");
		spData.setEditor(editorData);
		add(spData, "cell 3 10,alignx left");

		lblLocal = new JLabel("Local degustação:");
		lblLocal.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblLocal, "cell 2 11,alignx right");

		txtLocal = new JTextField();
		txtLocal.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(txtLocal, "cell 3 11,growx");

		lblNota = new JLabel("Nota (0 a 10):");
		lblNota.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblNota, "cell 2 12,alignx right");

		spNota = new JSpinner(new SpinnerNumberModel(0.0, 0.0, 10.0, 0.1));
		spNota.setPreferredSize(new Dimension(111, 20));
		spNota.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(spNota, "cell 3 12,alignx left");

		lblComentarios = new JLabel("Comentários:");
		lblComentarios.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblComentarios, "cell 2 13,alignx right");

		txtComentarios = new JTextArea();
		txtComentarios.setPreferredSize(new Dimension(20, 50));
		txtComentarios.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtComentarios.setLineWrap(true);
		txtComentarios.setWrapStyleWord(true);

		JScrollPane scroll = new JScrollPane(txtComentarios);
		add(scroll, "cell 3 13, height 120, grow");

		btnSalvar = new JButton("Salvar Alterações");
		this.btnSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				salvarAlteracoes();
			}
		});

		btnFoto = new JButton("Escolher foto");
		btnFoto.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFileChooser arquivo = new JFileChooser();
				FileNameExtensionFilter filtro = new FileNameExtensionFilter("Imagens", "jpg", "jpeg", "png", "gif");
				arquivo.setFileFilter(filtro);
				int resultado = arquivo.showOpenDialog(TelaEditarCerveja.this);
				if (resultado == JFileChooser.APPROVE_OPTION) {
					File foto = arquivo.getSelectedFile();

					try {
						fotoBytes = Files.readAllBytes(foto.toPath());
						ImageIcon imagem = new ImageIcon(fotoBytes);
						Image img = imagem.getImage().getScaledInstance(120, 90, Image.SCALE_SMOOTH);
						lblFoto.setText("");
						lblFoto.setIcon(new ImageIcon(img));

					} catch (Exception ex) {
						JOptionPane.showMessageDialog(null, "Erro ao carregar foto: " + ex.getMessage());
					}
				}
			}
		});

		lblFotoTitulo = new JLabel("Foto do rótulo:");
		lblFotoTitulo.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblFotoTitulo, "cell 2 18,alignx right");

		lblFoto = new JLabel();
		lblFoto.setHorizontalAlignment(JLabel.CENTER);
		lblFoto.setPreferredSize(new Dimension(130, 100));
		lblFoto.setBorder(new LineBorder(Color.BLACK, 1));
		add(lblFoto, "cell 3 18,alignx left,growy");
		btnFoto.setFont(new Font("Tahoma", Font.BOLD, 12));
		add(btnFoto, "cell 3 20,alignx left");

		btnSalvar.setPreferredSize(new Dimension(190, 40));
		btnSalvar.setBackground(new Color(210, 105, 0));
		btnSalvar.setForeground(Color.WHITE);
		btnSalvar.setFont(new Font("Arial", Font.BOLD, 22));
		btnSalvar.setBorderPainted(false);
		add(btnSalvar, "cell 2 23 3 1,alignx center");
	}
}
