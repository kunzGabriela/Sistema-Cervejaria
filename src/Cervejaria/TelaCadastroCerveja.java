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
import java.awt.event.ActionEvent;

public class TelaCadastroCerveja extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField txtNome;
	private JTextField txtEstilo;
	private JTextField txtTeor;
	private JTextField txtIbu;
	private JTextField txtPais;
	private JTextField txtFabricante;

	private JSpinner spData;
	private JSpinner spNota;
	private JLabel lblFoto;
	private JButton btnFoto;
	private JButton btnCadastrar;

	private JTextArea txtComentarios;
	private JLabel lblLocalDegustao;
	private JTextField txtLocal;

	private byte[] fotoBytes = null;

	/**
	 * Create the panel.
	 */
	public TelaCadastroCerveja() {
		initComponents();
	}

	private void initComponents() {
		setBorder(new LineBorder(new Color(0, 0, 0), 4));
		setBackground(new Color(253, 206, 111));
		setBounds(100, 100, 1000, 800);
		setLayout(new MigLayout("", "[right][grow][][grow,right][][grow]",
				"[][][][][][][][][][][][][center][][][][22.00][][][][44.00][][][][grow][][][][][][][38.00][][32.00][]"));

		JLabel lblTitulo = new JLabel("Cadastro de Cerveja");
		lblTitulo.setFont(new Font("Stencil", Font.BOLD, 35));
		add(lblTitulo, "cell 2 1 2 1,alignx center");

		JLabel lblNome = new JLabel("Nome:");
		lblNome.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblNome, "cell 2 4,alignx right");

		txtNome = new JTextField();
		txtNome.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(txtNome, "cell 3 4,growx");

		JLabel lblEstilo = new JLabel("Estilo:");
		lblEstilo.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblEstilo, "cell 2 5,alignx right");

		txtEstilo = new JTextField();
		txtEstilo.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(txtEstilo, "cell 3 5,growx");

		JLabel lblTeor = new JLabel("Teor alcoólico:");
		lblTeor.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblTeor, "cell 2 6,alignx right");

		txtTeor = new JTextField();
		txtTeor.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(txtTeor, "cell 3 6,growx");

		JLabel lblIbu = new JLabel("IBU:");
		lblIbu.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblIbu, "cell 2 7,alignx right");

		txtIbu = new JTextField();
		txtIbu.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(txtIbu, "cell 3 7,growx");

		JLabel lblPais = new JLabel("País:");
		lblPais.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblPais, "cell 2 8,alignx right");

		txtPais = new JTextField();
		txtPais.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(txtPais, "cell 3 8,growx");

		JLabel lblFabricante = new JLabel("Fabricante:");
		lblFabricante.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblFabricante, "cell 2 9,alignx right");

		txtFabricante = new JTextField();
		txtFabricante.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(txtFabricante, "cell 3 9,growx");

		JLabel lblData = new JLabel("Data degustação:");
		lblData.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblData, "cell 2 10,alignx right");

		spData = new JSpinner(new SpinnerDateModel());
		spData.setFont(new Font("Tahoma", Font.PLAIN, 15));
		JSpinner.DateEditor editorData = new JSpinner.DateEditor(spData, "dd-MM-yyyy");
		spData.setEditor(editorData);
		add(spData, "cell 3 10,alignx left");

		lblLocalDegustao = new JLabel("Local degustação:");
		lblLocalDegustao.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(this.lblLocalDegustao, "cell 2 11,alignx trailing");

		txtLocal = new JTextField();
		txtLocal.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(this.txtLocal, "cell 3 11,growx");

		JLabel lblNota = new JLabel("Nota (0 a 10):");
		lblNota.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblNota, "cell 2 12,alignx right");
		spNota = new JSpinner(new SpinnerNumberModel(0.0, 0.0, 10.0, 0.1));
		spNota.setPreferredSize(new Dimension(111, 20));
		spNota.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(spNota, "cell 3 12,alignx left,aligny center");

		JLabel lblComentarios = new JLabel("Comentários:");
		lblComentarios.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblComentarios, "cell 2 13,alignx right");

		JScrollPane scroll = new JScrollPane();

		add(scroll, "flowx,height 120,grow");

		txtComentarios = new JTextArea();
		scroll.setViewportView(this.txtComentarios);
		txtComentarios.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtComentarios.setLineWrap(true);
		txtComentarios.setWrapStyleWord(true);

		JLabel lblFotoTitulo = new JLabel("Foto do rótulo:");
		lblFotoTitulo.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblFotoTitulo, "cell 2 14,alignx right");

		lblFoto = new JLabel("Nenhuma foto selecionada");
		lblFoto.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblFoto.setHorizontalAlignment(JLabel.CENTER);
		lblFoto.setPreferredSize(new Dimension(130, 100));
		lblFoto.setBorder(new LineBorder(Color.BLACK, 1));
		add(lblFoto, "flowx,cell 3 14,alignx left,growy");

		btnFoto = new JButton("Escolher foto");
		btnFoto.setPreferredSize(new Dimension(105, 23));
		btnFoto.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFileChooser arquivo = new JFileChooser();
				FileNameExtensionFilter filtro = new FileNameExtensionFilter("Imagens", "jpg", "jpeg", "png", "gif");
				arquivo.setFileFilter(filtro);

				int resultado = arquivo.showOpenDialog(TelaCadastroCerveja.this);
				if (resultado == JFileChooser.APPROVE_OPTION) {
					File foto = arquivo.getSelectedFile();

					try {
						fotoBytes = Files.readAllBytes(foto.toPath());
						ImageIcon imagem = new ImageIcon(fotoBytes);
						Image img = imagem.getImage().getScaledInstance(120, 90, Image.SCALE_SMOOTH);
						lblFoto.setText("");
						lblFoto.setIcon(new ImageIcon(img));
						JOptionPane.showMessageDialog(null, "Foto carregada com sucesso!");

					} catch (Exception ex) {
						JOptionPane.showMessageDialog(null, "Erro ao carregar foto: " + ex.getMessage());
					}
				}

			}
		});
		btnFoto.setFont(new Font("Tahoma", Font.BOLD, 12));
		add(btnFoto, "cell 3 15,alignx left");

		btnCadastrar = new JButton("Cadastrar");
		btnCadastrar.setPreferredSize(new Dimension(190, 40));
		btnCadastrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (txtNome.getText().trim().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Informe o nome da cerveja!");
					return;
				}

				try {
					double teor = Double.parseDouble(txtTeor.getText().trim().replace(",", "."));
					int ibu = Integer.parseInt(txtIbu.getText().trim());

					Cerveja cerveja = new Cerveja();
					cerveja.setNome(txtNome.getText().trim());
					cerveja.setEstilo(txtEstilo.getText());
					cerveja.setTeor_alcoolico(teor);
					cerveja.setIbu(ibu);
					cerveja.setPais(txtPais.getText());
					cerveja.setFabricante(txtFabricante.getText());
					cerveja.setLocal_decustacao(txtLocal.getText());
					java.util.Date dataUtil = (java.util.Date) spData.getValue();
					java.sql.Date dataSql = new java.sql.Date(dataUtil.getTime());
					cerveja.setData_decustacao(dataSql);
					cerveja.setNota(((Number) spNota.getValue()).doubleValue());
					cerveja.setComentarios(txtComentarios.getText());
					cerveja.setFoto(fotoBytes);
					cerveja.setUsuario_id(TelaMenu.usuarioAtual.getId());

					CervejaDAO dao = new CervejaDAO();

					if (dao.adicionar(cerveja)) {
						JOptionPane.showMessageDialog(null, "Cerveja cadastrada com sucesso!");
						txtNome.setText("");
						txtEstilo.setText("");
						txtTeor.setText("");
						txtIbu.setText("");
						txtPais.setText("");
						txtFabricante.setText("");
						txtLocal.setText("");
						txtComentarios.setText("");
						spNota.setValue(0);
						spData.setValue(new java.util.Date());
						fotoBytes = null;
						lblFoto.setIcon(null);
						lblFoto.setText("Nenhuma foto selecionada");
					}
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null,
							"Informe valores numéricos válidos para o teor alcoólico e o IBU!");

				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Erro ao cadastrar cerveja: " + ex.getMessage());
					ex.printStackTrace();
				}
			}
		});

		btnCadastrar.setBorderPainted(false);
		btnCadastrar.setBackground(new Color(210, 105, 0));
		btnCadastrar.setForeground(new Color(255, 255, 255));
		btnCadastrar.setFont(new Font("Arial", Font.BOLD, 22));

		add(btnCadastrar, "cell 2 17 2 1,alignx center");
	}

}
