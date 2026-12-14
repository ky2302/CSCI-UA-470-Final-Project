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
	private JFrame previous;
	private JPanel contentPane;
	private JButton back_btn;
	private JLabel title_lbl;
	private JButton dropoff_btn;
	private JButton pickup_btn;

	public CustomerMainGUI(JFrame previous) {
		this.previous = previous;
		background = new JFrame("Customer");
		background.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		background.setBounds(100, 100, 450, 300);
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

		title_lbl = new JLabel("Customer Menu", SwingConstants.CENTER);
		title_lbl.setBounds(110, 30, 230, 16);
		contentPane.add(title_lbl);

		dropoff_btn = new JButton("Drop off vehicle");
		dropoff_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				display_dropoff();
			}
		});
		dropoff_btn.setBounds(135, 80, 180, 40);
		contentPane.add(dropoff_btn);

		pickup_btn = new JButton("Pick up vehicle");
		pickup_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				display_pickup();
			}
		});
		pickup_btn.setBounds(135, 145, 180, 40);
		contentPane.add(pickup_btn);
	}

	public void display_dropoff() {
		CustomerDropoffGUI dropgu = new CustomerDropoffGUI(background);
		dropgu.show();
	}

	public void display_pickup() {
		CustomerPickupGUI pkg = new CustomerPickupGUI(background);
		pkg.show();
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
