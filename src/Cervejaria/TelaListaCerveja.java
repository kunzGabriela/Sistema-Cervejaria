package Cervejaria;

import java.awt.Color;
import java.awt.Font;
import java.util.Date;
import java.util.LinkedList;
import java.util.Calendar;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerDateModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

import net.miginfocom.swing.MigLayout;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TelaListaCerveja extends JPanel {

	private static final long serialVersionUID = 1L;
	private JLabel lblTitulo;
	private JLabel lblFiltro;
	private JComboBox<String> comboFiltro;
	private JLabel lblEstilo;
	private JComboBox<String> comboEstilos;
	private JLabel lblNota;
	private JLabel lblData;
	private JSpinner spNota;
	private JSpinner spData;
	private JComboBox<String> comboOrdenacao;
	private JButton btnBuscar;
	private JButton btnLimpar;
	private JTable tabela;
	private JButton btnDetalhes;
	private JButton btnEditar;
	private JButton btnExcluir;

	private CervejaDAO dao = new CervejaDAO();
	private int usuarioID;

	/**
	 * Create the panel.
	 */
	public TelaListaCerveja() {
		usuarioID = TelaMenu.usuarioAtual.getId();
		initComponents();
		carregarFiltros();
		atualizarFiltro();
		aplicarFiltros();
	}

	public void carregarFiltros() {
		comboEstilos.removeAllItems();
		LinkedList<String> estilos = dao.listarEstilosUsuarios(usuarioID);
		for (int i = 0; i < estilos.size(); i++) {
			comboEstilos.addItem(estilos.get(i));
		}
	}

	public void atualizarFiltro() {
		String tipo = (String) comboFiltro.getSelectedItem();
		comboEstilos.setVisible(false);
		lblEstilo.setVisible(false);
		spNota.setVisible(false);
		lblNota.setVisible(false);
		spData.setVisible(false);
		lblData.setVisible(false);

		if (tipo.equals("Estilo")) {
			comboEstilos.setVisible(true);
			lblEstilo.setVisible(true);
		}
		if (tipo.equals("Nota")) {
			spNota.setVisible(true);
			lblNota.setVisible(true);
		}
		if (tipo.equals("Data")) {
			spData.setVisible(true);
			lblData.setVisible(true);
		}
	}

	public void aplicarFiltros() {
		String tipo = (String) comboFiltro.getSelectedItem();
		LinkedList<Cerveja> lista = new LinkedList<Cerveja>();

		if (tipo.equals("Nenhum")) {
			lista = dao.listar(usuarioID);
		}
		if (tipo.equals("Estilo")) {
			String estilo = (String) comboEstilos.getSelectedItem();
			if (estilo != null) {
				lista = dao.listarPorEstilo(estilo, usuarioID);
			}
		}
		if (tipo.equals("Nota")) {
			double nota = ((Number) spNota.getValue()).doubleValue();
			lista = dao.listarPorNota(nota, usuarioID);
		}
		if (tipo.equals("Data")) {
			Date data = (Date) spData.getValue();
			java.sql.Date dataSql = new java.sql.Date(data.getTime());
			lista = dao.listarPorData(dataSql.toString(), usuarioID);
		}
		ordenarLista(lista);
		carregarTabela(lista);
	}

	public void ordenarLista(LinkedList<Cerveja> lista) {
		String ordem = (String) comboOrdenacao.getSelectedItem();
		for (int i = 0; i < lista.size(); i++) {
			for (int j = i + 1; j < lista.size(); j++) {
				Cerveja c1 = lista.get(i);
				Cerveja c2 = lista.get(j);
				boolean trocar = false;

				if (ordem.equals("Nome")) {
					if (c1.getNome().compareToIgnoreCase(c2.getNome()) > 0) {
						trocar = true;
					}
				}
				if (ordem.equals("Nota")) {
					if (c1.getNota() < c2.getNota()) {
						trocar = true;
					}
				}
				if (ordem.equals("País")) {
					if (c1.getPais().compareToIgnoreCase(c2.getPais()) > 0) {
						trocar = true;
					}
				}
				if (trocar) {
					lista.set(i, c2);
					lista.set(j, c1);
				}
			}
		}
	}

	public void carregarTabela(LinkedList<Cerveja> lista) {
		DefaultTableModel modelo = (DefaultTableModel) tabela.getModel();
		modelo.setRowCount(0);

		for (int i = 0; i < lista.size(); i++) {
			Cerveja c = lista.get(i);
			modelo.addRow(new Object[] { c.getId(), c.getNome(), c.getEstilo(), c.getNota(), c.getPais(),
					c.getData_decustacao() });
		}
	}

	private void initComponents() {
		setBorder(new LineBorder(new Color(0, 0, 0), 4));
		setBackground(new Color(253, 206, 111));
		setBounds(100, 100, 1000, 800);
		setLayout(new MigLayout("", "[grow][129.00][100.00][][111.00][114.00][][grow]", "[][][][][][grow][][]"));

		lblTitulo = new JLabel("Listar Cervejas");
		lblTitulo.setFont(new Font("Stencil", Font.BOLD, 35));
		add(lblTitulo, "cell 0 1 8 1,alignx center");

		lblFiltro = new JLabel("Filtrar por:");
		lblFiltro.setFont(new Font("Sylfaen", Font.BOLD, 20));
		add(lblFiltro, "flowx,cell 1 3");

		lblEstilo = new JLabel("Estilo:");
		lblEstilo.setFont(new Font("Sylfaen", Font.BOLD, 18));
		add(lblEstilo, "flowx,cell 2 3");
		comboEstilos = new JComboBox<String>();
		add(comboEstilos, "cell 2 3,growx");

		lblData = new JLabel("Data:");
		lblData.setFont(new Font("Sylfaen", Font.BOLD, 18));
		add(lblData, "flowx,cell 4 3");

		lblNota = new JLabel("Nota:");
		lblNota.setFont(new Font("Sylfaen", Font.BOLD, 18));
		add(lblNota, "flowx,cell 5 3");

		spNota = new JSpinner(new SpinnerNumberModel(0.0, 0.0, 10.0, 0.1));
		add(spNota, "cell 5 3");

		JLabel lblOrdenacao = new JLabel("Ordenar por:");
		lblOrdenacao.setFont(new Font("Sylfaen", Font.BOLD, 18));
		add(lblOrdenacao, "flowx,cell 6 3");

		comboOrdenacao = new JComboBox<String>();
		comboOrdenacao.addItem("Nome");
		comboOrdenacao.addItem("Nota");
		comboOrdenacao.addItem("País");

		this.comboOrdenacao.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				aplicarFiltros();
			}
		});
		add(comboOrdenacao, "cell 6 3,growx");

		comboFiltro = new JComboBox<String>();
		comboFiltro.addItem("Nenhum");
		comboFiltro.addItem("Estilo");
		comboFiltro.addItem("Nota");
		comboFiltro.addItem("Data");

		comboFiltro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (comboFiltro != null) {
					atualizarFiltro();
					aplicarFiltros();
				}
			}
		});

		add(comboFiltro, "cell 1 3,growx");

		spData = new JSpinner(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH));
		spData.setEditor(new JSpinner.DateEditor(spData, "dd/MM/yyyy"));
		add(spData, "cell 4 3");

		btnLimpar = new JButton("Limpar");
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				comboFiltro.setSelectedIndex(0);
				comboOrdenacao.setSelectedIndex(0);
				comboEstilos.setSelectedIndex(0);
				spNota.setValue(0.0);
				spData.setValue(new Date());

				atualizarFiltro();
				aplicarFiltros();
			}
		});

		btnBuscar = new JButton("Buscar");
		this.btnBuscar.setBorderPainted(false);
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				aplicarFiltros();
			}
		});
		btnBuscar.setBackground(new Color(132, 193, 255));
		btnBuscar.setFont(new Font("Tahoma", Font.BOLD, 17));
		add(btnBuscar, "flowx,cell 2 4,growx");
		btnLimpar.setBackground(new Color(0, 0, 0));
		btnLimpar.setFont(new Font("Tahoma", Font.BOLD, 17));
		add(btnLimpar, "cell 5 4,growx");

		tabela = new JTable(new DefaultTableModel(new Object[][] {},
				new String[] { "ID", "Nome", "Estilo", "Nota", "País", "Data" }) {
			boolean[] columnEditables = new boolean[] { false, false, false, false, false, false };

			public boolean isCellEditable(int linha, int coluna) {
				return false;
			}
		});
		tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		JScrollPane scroll = new JScrollPane(tabela);
		scroll.setBackground(new Color(0, 0, 0));
		scroll.setBorder(new LineBorder(new Color(0, 0, 0), 3));
		add(scroll, "cell 1 5 6 1,grow");

		btnExcluir = new JButton("Excluir");
		this.btnExcluir.setBorderPainted(false);
		btnExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int linha = tabela.getSelectedRow();
				if (linha == -1) {
					JOptionPane.showMessageDialog(null, "Selecione uma cerveja!");
				} else {
					int resposta = JOptionPane.showConfirmDialog(null, "Deseja realmente excluir esta degustação?",
							"Confirmar exclusão", JOptionPane.YES_NO_OPTION);

					if (resposta == JOptionPane.YES_OPTION) {
						int id = (int) tabela.getValueAt(linha, 0);
						dao.remover(id, usuarioID);
						JOptionPane.showMessageDialog(null, "Degustação excluída com sucesso!");

						aplicarFiltros();
					}
				}
			}
		});

		btnEditar = new JButton("Editar");
		this.btnEditar.setForeground(new Color(0, 0, 0));
		this.btnEditar.setBorderPainted(false);
		btnEditar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int linha = tabela.getSelectedRow();
				if (linha == -1) {
					JOptionPane.showMessageDialog(null, "Selecione uma cerveja!");
					return;
				}
				int id = (int) tabela.getValueAt(linha, 0);
				Cerveja c = dao.buscarPorId(id, usuarioID);
				if (c != null) {
					TelaEditarCerveja tela = new TelaEditarCerveja(c);
					TelaMenu menu = (TelaMenu) TelaListaCerveja.this.getTopLevelAncestor();
					menu.setContentPane(tela);
					menu.revalidate();
					menu.repaint();

					/*
					 * https://docs.oracle.com/javase/8/docs/api/javax/swing/JComponent.html
					 * https://stackoverflow.com/questions/1097366/java-swing-revalidate-vs-repaint
					 */
				} else {
					JOptionPane.showMessageDialog(null, "Não foi possível encontrar essa cerveja!");
				}
			}
		});

		btnDetalhes = new JButton("Detalhes");
		this.btnDetalhes.setBorderPainted(false);
		btnDetalhes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int linha = tabela.getSelectedRow();
				if (linha == -1) {
					JOptionPane.showMessageDialog(null, "Selecione uma cerveja!");
				} else {
					int id = (int) tabela.getValueAt(linha, 0);
					Cerveja c = dao.buscarPorId(id, usuarioID);
					if (c != null) {
						TelaDetalhesCerveja tela = new TelaDetalhesCerveja(c);
						TelaMenu menu = (TelaMenu) TelaListaCerveja.this.getTopLevelAncestor();
						menu.setContentPane(tela);
						menu.revalidate();
						menu.repaint();
					} else {
						JOptionPane.showMessageDialog(null, "Não foi possível encontrar essa cerveja!");
					}
				}
			}
		});
		btnDetalhes.setBackground(new Color(201, 201, 201));
		btnDetalhes.setFont(new Font("Tahoma", Font.BOLD, 17));
		add(btnDetalhes, "cell 2 6,growx");
		btnEditar.setBackground(new Color(0, 196, 98));
		btnEditar.setFont(new Font("Tahoma", Font.BOLD, 17));
		add(btnEditar, "cell 4 6,growx");
		btnExcluir.setBackground(new Color(255, 81, 81));
		btnExcluir.setFont(new Font("Tahoma", Font.BOLD, 17));
		add(btnExcluir, "cell 5 6,growx");
	}

}
