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
	private JFrame previous;
	private JPanel contentPane;
	private JButton back_btn;
	private JLabel title_lbl;
	private JButton park_btn;
	private JButton overview_btn;
	private JButton pickup_btn;

	public ValetMainGUI(JFrame previous) {
		this.previous = previous;
		background = new JFrame("Valet");
		background.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		background.setBounds(100, 100, 450, 320);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		background.setContentPane(contentPane);
		contentPane.setLayout(null);

		back_btn = new JButton("← Back");
		back_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				go_back();
			}
		});
		back_btn.setBounds(10, 10, 90, 26);
		contentPane.add(back_btn);

		title_lbl = new JLabel("Valet Menu", SwingConstants.CENTER);
		title_lbl.setBounds(110, 30, 230, 16);
		contentPane.add(title_lbl);

		park_btn = new JButton("Park Vehicle");
		park_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				display_park();
			}
		});
		park_btn.setBounds(115, 70, 220, 40);
		contentPane.add(park_btn);

		overview_btn = new JButton("View Key/Vehicle Directory");
		overview_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				display_view();
			}
		});
		overview_btn.setBounds(115, 130, 220, 40);
		contentPane.add(overview_btn);

		pickup_btn = new JButton("Retrieve Vehicle");
		pickup_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				display_pickup();
			}
		});
		pickup_btn.setBounds(115, 190, 220, 40);
		contentPane.add(pickup_btn);
	}

	public void display_pickup() {
		ValetPickupGUI pgui = new ValetPickupGUI(background);
		pgui.show();
	}

	public void display_park() {
		ValetParkGUI pg = new ValetParkGUI(background);
		pg.show();
	}

	public void display_view() {
		ValetViewGUI vvgui = new ValetViewGUI(background);
		vvgui.show();
	}

	public void show() {
		background.setLocation(previous.getLocation());
		previous.setVisible(false);
		background.setVisible(true);
	}

	public void go_back() {
		background.dispose();
		previous.setVisible(true);
	}
}
