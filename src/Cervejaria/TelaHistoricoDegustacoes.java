package Cervejaria;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

import net.miginfocom.swing.MigLayout;
import java.awt.event.ActionListener;
import java.util.LinkedList;
import java.awt.event.ActionEvent;

public class TelaHistoricoDegustacoes extends JPanel {

	private static final long serialVersionUID = 1L;
	private JLabel lblTitulo;
	private JLabel lblCerveja;
	private JButton btnBuscar;
	private JTable tabela;
	private JScrollPane scroll;
	private DefaultTableModel modelo;
	private JComboBox<String> comboCerveja;

	private CervejaDAO dao = new CervejaDAO();

	/**
	 * Create the panel.
	 */
	public TelaHistoricoDegustacoes() {
		initComponents();
		carregarCervejas();
	}

	private void buscarHistorico() {
		if (comboCerveja.getSelectedItem() == null) {
			JOptionPane.showMessageDialog(null, "Cadastre uma cerveja primeiro!");
			return;
		}
		int usuarioID = TelaMenu.usuarioAtual.getId();
		String nome = comboCerveja.getSelectedItem().toString();
		LinkedList<Cerveja> lista = dao.buscarHistorico(nome, usuarioID);
		modelo.setRowCount(0);

		if (lista.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Nenhuma degustação encontrada!");
			return;
		}
		for (Cerveja c : lista) {
			modelo.addRow(new Object[] { c.getData_decustacao(), c.getNota(), c.getComentarios() });
		}
	}

	private void carregarCervejas() {
		int usuarioID = TelaMenu.usuarioAtual.getId();
		LinkedList<Cerveja> lista = dao.listar(usuarioID);
		comboCerveja.removeAllItems();

		for (int i = 0; i < lista.size(); i++) {
			comboCerveja.addItem(lista.get(i).getNome());
		}
	}

	private void initComponents() {
		setBorder(new LineBorder(new Color(0, 0, 0), 4));
		setBackground(new Color(253, 206, 111));
		setLayout(new MigLayout("", "[grow][][grow][][grow]", "[][][][][][grow][]"));

		lblTitulo = new JLabel("Histórico de Degustações");
		lblTitulo.setFont(new Font("Stencil", Font.BOLD, 30));
		add(lblTitulo, "cell 1 0 3 1,alignx center");

		btnBuscar = new JButton("Buscar histórico");
		this.btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				buscarHistorico();
			}
		});

		lblCerveja = new JLabel("Selecione a cerveja:");
		lblCerveja.setFont(new Font("Tahoma", Font.BOLD, 15));
		add(lblCerveja, "cell 1 2");
		comboCerveja = new JComboBox<String>();
		comboCerveja.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(comboCerveja, "cell 2 2,growx");

		btnBuscar.setBackground(new Color(210, 105, 0));
		btnBuscar.setForeground(Color.WHITE);
		btnBuscar.setFont(new Font("Tahoma", Font.BOLD, 13));
		btnBuscar.setBorderPainted(false);
		add(btnBuscar, "cell 3 2");

		modelo = new DefaultTableModel(new Object[][] {}, new String[] { "Data", "Avaliação", "Comentários" }) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tabela = new JTable(modelo);
		tabela.setFont(new Font("Tahoma", Font.PLAIN, 13));
		tabela.setRowHeight(25);

		scroll = new JScrollPane(tabela);
		this.scroll.setBorder(new LineBorder(new Color(0, 0, 0), 3));
		add(scroll, "cell 1 4 3 2,grow");
	}
}
