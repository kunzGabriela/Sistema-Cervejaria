
package Cervejaria;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

import net.miginfocom.swing.MigLayout;

public class PaginaInicial extends JPanel {

	private static final long serialVersionUID = 1L;

	private JLabel lblogo;
	private JLabel lblNewLabel_1;

	public PaginaInicial() {
		setBorder(new LineBorder(Color.BLACK, 5));
		initComponents();
	}

	private void initComponents() {

		setBackground(new Color(252, 197, 82));
		setLayout(new MigLayout("insets 0, fill", "[grow]", "[grow][]20[] [grow]"));
		ImageIcon icon = new ImageIcon(getClass().getResource("/img/logo.png"));
		Image img = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
		ImageIcon iconGrande = new ImageIcon(img);
		lblogo = new JLabel(iconGrande);
		add(lblogo, "cell 0 0, align center");
		
		lblNewLabel_1 = new JLabel("Bem Vindo");
		lblNewLabel_1.setForeground(Color.BLACK);
		lblNewLabel_1.setFont(new Font("Stencil", Font.BOLD, 50));
		add(lblNewLabel_1, "cell 0 1, align center");
		
		JLabel subtitulo = new JLabel("Sistema de Degustação");
		subtitulo.setForeground(Color.BLACK);
		subtitulo.setFont(new Font("Stencil", Font.BOLD, 35));
		add(subtitulo, "cell 0 2, align center");
	}
}
