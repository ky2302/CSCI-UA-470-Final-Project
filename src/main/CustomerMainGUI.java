package main;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomerMainGUI {

	private JFrame background;
	private JPanel contentPane;
	private JLabel title_lbl;
	private JButton dropoff_btn;
	private JButton pickup_btn;

	public CustomerMainGUI() {
		background = new JFrame("Customer");
		background.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		background.setBounds(130, 130, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		background.setContentPane(contentPane);
		contentPane.setLayout(null);

		title_lbl = new JLabel("Customer Menu", SwingConstants.CENTER);
		title_lbl.setBounds(0, 30, 450, 16);
		contentPane.add(title_lbl);

		dropoff_btn = new JButton("Drop off car");
		dropoff_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				display_dropoff();
			}
		});
		dropoff_btn.setBounds(135, 80, 180, 40);
		contentPane.add(dropoff_btn);

		pickup_btn = new JButton("Pick up car");
		pickup_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				display_pickup();
			}
		});
		pickup_btn.setBounds(135, 145, 180, 40);
		contentPane.add(pickup_btn);
	}

	public void display_dropoff() {
		CustomerDropoffGUI dropgu = new CustomerDropoffGUI();
		dropgu.show();
	}

	public void display_pickup() {
		CustomerPickupGUI pkg = new CustomerPickupGUI();
		pkg.show();
	}

	public void show() {
		background.setVisible(true);
	}
}
