package main;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartGUI {

	private JFrame background;
	private JPanel contentPane;
	private JLabel title_lbl;
	private JButton customer_btn;
	private JButton valet_btn;

	public StartGUI() {
		background = new JFrame("Valet Parking");
		background.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		background.setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		background.setContentPane(contentPane);
		contentPane.setLayout(null);

		title_lbl = new JLabel("Valet Parking System", SwingConstants.CENTER);
		title_lbl.setBounds(0, 30, 450, 16);
		contentPane.add(title_lbl);

		customer_btn = new JButton("Press for customer");
		customer_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				select_customer();
			}
		});
		customer_btn.setBounds(135, 80, 180, 40);
		contentPane.add(customer_btn);

		valet_btn = new JButton("Press for valet");
		valet_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				select_valet();
			}
		});
		valet_btn.setBounds(135, 145, 180, 40);
		contentPane.add(valet_btn);
	}

	public void select_valet() {
		ValetMainGUI vgui = new ValetMainGUI(background);
		vgui.show();
	}

	public void select_customer() {
		CustomerMainGUI cgu = new CustomerMainGUI(background);
		cgu.show();
	}

	public void show() {
		background.setVisible(true);
	}
}
