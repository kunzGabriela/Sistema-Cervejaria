package Cervejaria;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.LinkedList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.LineBorder;

import net.miginfocom.swing.MigLayout;

public class TelaGaleriaRotulos extends JPanel {

	private static final long serialVersionUID = 1L;
	private JLabel lblTitulo;
	private JPanel painelGaleria;
	private JScrollPane scroll;

	private CervejaDAO dao = new CervejaDAO();
	private int usuarioID;

	/**
	 * Create the panel.
	 */
	public TelaGaleriaRotulos() {
		usuarioID = TelaMenu.usuarioAtual.getId();

		initComponents();
		carregarGaleria();
	}

	public void carregarGaleria() {
		LinkedList<Cerveja> lista = dao.listar(usuarioID);
		if (lista.isEmpty()) {
			JLabel lblVazio = new JLabel("Nenhuma cerveja cadastrada!");
			lblVazio.setFont(new Font("Sylfaen", Font.BOLD, 20));
			painelGaleria.add(lblVazio);
		} else {
			for (int i = 0; i < lista.size(); i++) {
				Cerveja c = lista.get(i);
				JPanel card = new JPanel();
				card.setBackground(new Color(255, 230, 150));
				card.setBorder(new LineBorder(Color.BLACK, 2));
				card.setLayout(new MigLayout("", "[grow]", "[][][][]"));
				card.setPreferredSize(new java.awt.Dimension(220, 230));
				card.setMinimumSize(new java.awt.Dimension(220, 230));
				card.setMaximumSize(new java.awt.Dimension(220, 230));
				JLabel lblFoto = new JLabel("Sem imagem");
				lblFoto.setHorizontalAlignment(JLabel.CENTER);

				if (c.getFoto() != null) {
					ImageIcon imagem = new ImageIcon(c.getFoto());
					Image img = imagem.getImage();
					Image imagemRedimensionada = img.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
					lblFoto.setIcon(new ImageIcon(imagemRedimensionada));
					lblFoto.setText("");
				}
				card.add(lblFoto, "cell 0 0, alignx center, wrap");
				JLabel lblNome = new JLabel(c.getNome());
				lblNome.setFont(new Font("Sylfaen", Font.BOLD, 18));
				card.add(lblNome, "cell 0 1, alignx center, wrap");
				JLabel lblData = new JLabel("");
				lblData.setFont(new Font("Sylfaen", Font.PLAIN, 15));

				if (c.getData_decustacao() != null) {
					lblData.setText(c.getData_decustacao().toString());
				}
				card.add(lblData, "cell 0 2, alignx center, wrap");
				JButton btnDetalhes = new JButton("Ver detalhes");
				btnDetalhes.addActionListener(new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						Cerveja cerveja = dao.buscarPorId(c.getId(), usuarioID);
						if (cerveja != null) {
							TelaDetalhesCerveja tela = new TelaDetalhesCerveja(cerveja);
							JOptionPane.showMessageDialog(null, tela, "Detalhes da Degustação",
									JOptionPane.PLAIN_MESSAGE);
						} else {
							JOptionPane.showMessageDialog(null, "Não foi possível encontrar a cerveja!");
						}
					}
				});
				btnDetalhes.setBackground(new Color(213, 106, 0));
				btnDetalhes.setFont(new Font("Tahoma", Font.BOLD, 13));

				card.add(btnDetalhes, "cell 0 3, alignx center");
				painelGaleria.add(card, "width 220!, height 230!");
			}
		}
	}

	private void initComponents() {
		setBorder(new LineBorder(new Color(0, 0, 0), 4));
		setBackground(new Color(253, 206, 111));
		setBounds(100, 100, 1000, 800);
		setLayout(new MigLayout("", "[grow]", "[][][][grow]"));

		lblTitulo = new JLabel("Galeria de Rótulos");
		lblTitulo.setFont(new Font("Stencil", Font.BOLD, 35));
		add(lblTitulo, "cell 0 1, alignx center, wrap");

		painelGaleria = new JPanel();
		this.painelGaleria.setBorder(new LineBorder(new Color(0, 0, 0), 3));
		painelGaleria.setBackground(new Color(253, 206, 111));
		painelGaleria.setLayout(new MigLayout("wrap 3, insets 10, gap 15", "[220px!][220px!][220px!]", "[]"));
		scroll = new JScrollPane(painelGaleria);
		scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		add(scroll, "cell 0 3,width 750!,alignx center,height 550!,aligny top");

	}
}
