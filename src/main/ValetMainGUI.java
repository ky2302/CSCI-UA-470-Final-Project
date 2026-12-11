package main;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ValetMainGUI {

	private JFrame background;
	private JPanel contentPane;
	private JLabel title_lbl;
	private JButton park_btn;
	private JButton overview_btn;
	private JButton pickup_btn; // not in the class diagram yet

	public ValetMainGUI() {
		background = new JFrame("Valet");
		background.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		background.setBounds(130, 130, 450, 320);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		background.setContentPane(contentPane);
		contentPane.setLayout(null);

		title_lbl = new JLabel("Valet Menu", SwingConstants.CENTER);
		title_lbl.setBounds(0, 25, 450, 16);
		contentPane.add(title_lbl);

		park_btn = new JButton("Park Car");
		park_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				display_park();
			}
		});
		park_btn.setBounds(125, 65, 200, 40);
		contentPane.add(park_btn);

		overview_btn = new JButton("View Key/Car Directory");
		overview_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				display_view();
			}
		});
		overview_btn.setBounds(125, 125, 200, 40);
		contentPane.add(overview_btn);

		pickup_btn = new JButton("Retrieve car");
		pickup_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				display_pickup();
			}
		});
		pickup_btn.setBounds(125, 185, 200, 40);
		contentPane.add(pickup_btn);
	}

	public void display_pickup() {
		ValetPickupGUI pgui = new ValetPickupGUI();
		pgui.show();
	}

	public void display_park() {
		ValetParkGUI pg = new ValetParkGUI();
		pg.show();
	}

	public void display_view() {
		ValetViewGUI vvgui = new ValetViewGUI();
		vvgui.show();
	}

	public void show() {
		background.setVisible(true);
	}
}
