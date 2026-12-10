package Cervejaria;

import java.awt.Color;
import java.awt.Font;
import java.util.LinkedList;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

import net.miginfocom.swing.MigLayout;

public class TelaEstatisticas extends JPanel {

	private static final long serialVersionUID = 1L;
	private JLabel lblTitulo;
	private JPanel painel;
	private JLabel lblMedia;
	private JTable tabelaMedia;
	private JScrollPane scrollMedia;
	private JLabel lblRanking;
	private JScrollPane scrollRanking;
	private JTable tabelaRanking;
	private JLabel lblMes;
	private JTable tabelaMes;
	private JScrollPane scrollMes;

	private CervejaDAO dao = new CervejaDAO();
	private int usuarioID;

	/**
	 * Create the panel.
	 */
	public TelaEstatisticas() {
		usuarioID = TelaMenu.usuarioAtual.getId();

		initComponents();
	}

	public void carregarDados() {
		((DefaultTableModel) tabelaMedia.getModel()).setRowCount(0);
		((DefaultTableModel) tabelaRanking.getModel()).setRowCount(0);
		((DefaultTableModel) tabelaMes.getModel()).setRowCount(0);

		DefaultTableModel modelo1 = (DefaultTableModel) tabelaMedia.getModel();
		LinkedList<EstatisticaTipo> listaTipo = dao.mediaPorTipo(usuarioID);

		for (int i = 0; i < listaTipo.size(); i++) {
			EstatisticaTipo e = listaTipo.get(i);
			modelo1.addRow(new Object[] { e.getTipo(), String.format("%.2f", e.getMedia()) });
		}
		DefaultTableModel modelo2 = (DefaultTableModel) tabelaRanking.getModel();
		LinkedList<Cerveja> ranking = dao.rankingFavoritas(usuarioID);

		for (int i = 0; i < ranking.size(); i++) {
			Cerveja c = ranking.get(i);
			modelo2.addRow(new Object[] { c.getNome(), c.getNota() });
		}
		DefaultTableModel modelo3 = (DefaultTableModel) tabelaMes.getModel();
		LinkedList<EstatisticaMes> listaMes = dao.quantidadePorMes(usuarioID);

		for (int i = 0; i < listaMes.size(); i++) {
			EstatisticaMes m = listaMes.get(i);
			modelo3.addRow(new Object[] { m.getMes(), m.getQuantidade() });
		}
	}

	private void initComponents() {
		setBounds(100, 100, 1000, 800);
		setBackground(new Color(253, 206, 111));
		setBorder(new LineBorder(Color.BLACK, 4));
		setLayout(new MigLayout("", "[grow][grow][grow]", "[][grow]"));

		lblTitulo = new JLabel("Estatísticas");
		lblTitulo.setForeground(new Color(0, 0, 0));
		lblTitulo.setFont(new Font("Stencil", Font.BOLD, 35));
		add(lblTitulo, "cell 1 0,alignx center,gapbottom 15");

		painel = new JPanel();
		this.painel.setBorder(new LineBorder(new Color(0, 0, 0), 3));
		painel.setBackground(new Color(253, 206, 111));
		painel.setLayout(new MigLayout("", "[grow]", "[][][grow][][][grow][][][grow]"));
		add(painel, "cell 1 1,grow");

		lblMedia = new JLabel("Média das Avaliações por Tipo");
		lblMedia.setFont(new Font("Sylfaen", Font.BOLD, 20));
		painel.add(lblMedia, "cell 0 0");
		tabelaMedia = new JTable();

		tabelaMedia.setModel(new DefaultTableModel(new Object[][] {}, new String[] { "Estilo", "Média" }) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		});
		scrollMedia = new JScrollPane(tabelaMedia);
		painel.add(scrollMedia, "cell 0 1, grow, width 500, height 120");

		lblRanking = new JLabel("Ranking das Cervejas Favoritas");
		lblRanking.setFont(new Font("Sylfaen", Font.BOLD, 20));

		painel.add(lblRanking, "cell 0 2");

		tabelaRanking = new JTable();

		tabelaRanking.setModel(new DefaultTableModel(new Object[][] {}, new String[] { "Cerveja", "Avaliação" }) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		});
		scrollRanking = new JScrollPane(tabelaRanking);
		painel.add(scrollRanking, "cell 0 3, grow, width 500, height 150");

		lblMes = new JLabel("Quantidade de Degustações por Mês");
		lblMes.setFont(new Font("Sylfaen", Font.BOLD, 20));
		painel.add(lblMes, "cell 0 4");

		tabelaMes = new JTable();
		tabelaMes.setModel(new DefaultTableModel(new Object[][] {}, new String[] { "Mês", "Quantidade" }) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		});
		scrollMes = new JScrollPane(tabelaMes);
		painel.add(scrollMes, "cell 0 5, grow, width 500, height 120");
	}
}
