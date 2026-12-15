package main;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomerPickupGUI {

	private JFrame background;
	private JFrame previous;
	private JPanel contentPane;
	private JButton back_btn;
	private JLabel title_lbl;
	private JLabel ticket_lbl;
	private JTextField ticket_txt;
	private JButton pickup_btn;

	public CustomerPickupGUI(JFrame previous) {
		this.previous = previous;
		background = new JFrame("Pick Up Vehicle");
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

		title_lbl = new JLabel("Pick up your vehicle", SwingConstants.CENTER);
		title_lbl.setBounds(110, 30, 230, 16);
		contentPane.add(title_lbl);

		ticket_lbl = new JLabel("Enter ticket #");
		ticket_lbl.setBounds(80, 95, 110, 16);
		contentPane.add(ticket_lbl);

		ticket_txt = new JTextField();
		ticket_txt.setBounds(200, 90, 150, 26);
		contentPane.add(ticket_txt);
		ticket_txt.setColumns(10);

		pickup_btn = new JButton("Pickup");
		pickup_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int ticketNum;
				try {
					ticketNum = Integer.parseInt(ticket_txt.getText().trim());
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(background, "Please enter a valid ticket number.");
					return;
				}
				pickup_vehicle(ticketNum);
			}
		});
		pickup_btn.setBounds(165, 145, 117, 29);
		contentPane.add(pickup_btn);
	}

	public void pickup_vehicle(int ticketNum) {
		CustomerPaymentGUI payg = new CustomerPaymentGUI(background);
		payg.show(ticketNum);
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
