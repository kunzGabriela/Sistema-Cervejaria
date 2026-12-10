package Cervejaria;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.border.LineBorder;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;

import net.miginfocom.swing.MigLayout;
import java.awt.event.ActionListener;
import java.util.LinkedList;
import java.awt.event.ActionEvent;

public class TelaComparacaoCerveja extends JPanel {

	private static final long serialVersionUID = 1L;
	private JLabel lblTitulo;
	private JLabel lblInstrucao;
	private JTable tabela;
	private JScrollPane scrollPane;
	private JButton btnComparar;

	private CervejaDAO dao = new CervejaDAO();
	private int usuarioID;

	/**
	 * Create the panel.
	 */
	public TelaComparacaoCerveja() {
		usuarioID = TelaMenu.usuarioAtual.getId();

		initComponents();
		carregarCervejas();
	}

	public void carregarCervejas() {
		DefaultTableModel modelo = (DefaultTableModel) tabela.getModel();
		LinkedList<Cerveja> lista = dao.listar(usuarioID);

		for (int i = 0; i < lista.size(); i++) {
			Cerveja c = lista.get(i);
			modelo.addRow(new Object[] { c.getNome(), c.getEstilo(), c.getTeor_alcoolico(), c.getIbu(), c.getPais(),
					c.getFabricante(), c.getNota() });
		}
	}

	private void initComponents() {
		setBounds(100, 100, 1000, 800);
		setBackground(new Color(253, 206, 111));
		setBorder(new LineBorder(Color.BLACK, 4));
		setLayout(new MigLayout("", "[grow][grow][grow]", "[][][grow][][]"));

		lblTitulo = new JLabel("Comparação de Cervejas");
		lblTitulo.setForeground(new Color(0, 0, 0));
		lblTitulo.setFont(new Font("Stencil", Font.BOLD, 35));
		add(lblTitulo, "cell 1 0,alignx center,gapbottom 15");

		lblInstrucao = new JLabel("Selecione duas ou mais cervejas para comparar:");
		lblInstrucao.setFont(new Font("Sylfaen", Font.BOLD, 18));
		add(lblInstrucao, "cell 1 1,alignx center,gapbottom 10");

		tabela = new JTable();
		tabela.setModel(new DefaultTableModel(new Object[][] {},
				new String[] { "Nome", "Estilo", "Teor Alcoólico", "IBU", "País", "Fabricante", "Avaliação" }) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		});
		tabela.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		scrollPane = new JScrollPane(tabela);
		this.scrollPane.setBorder(new LineBorder(new Color(0, 0, 0), 3));
		add(scrollPane, "cell 1 2,grow");

		btnComparar = new JButton("Comparar Selecionadas");
		this.btnComparar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int[] linhas = tabela.getSelectedRows();
				if (linhas.length < 2) {
					JOptionPane.showMessageDialog(null, "Selecione pelo menos duas cervejas para comparar!");
					return;
				}
				String[] colunas = { "Nome", "Estilo", "Teor Alcoólico", "IBU", "País", "Fabricante", "Avaliação" };
				Object[][] dados = new Object[linhas.length][colunas.length];

				for (int i = 0; i < linhas.length; i++) {
					for (int j = 0; j < colunas.length; j++) {
						dados[i][j] = tabela.getValueAt(linhas[i], j);
					}
				}

				JTable tabelaComparacao = new JTable(dados, colunas);
				tabelaComparacao.setEnabled(false);
				JScrollPane scrollComparacao = new JScrollPane(tabelaComparacao);
				scrollComparacao.setPreferredSize(new java.awt.Dimension(750, 150));
				JOptionPane.showMessageDialog(null, scrollComparacao, "Comparação das Cervejas Selecionadas",JOptionPane.INFORMATION_MESSAGE);
			}
		});
		btnComparar.setBackground(new Color(202, 101, 0));
		btnComparar.setForeground(Color.BLACK);
		btnComparar.setFont(new Font("Tahoma", Font.BOLD, 17));
		add(btnComparar, "cell 1 3,alignx center,gapy 15");
	}

}
