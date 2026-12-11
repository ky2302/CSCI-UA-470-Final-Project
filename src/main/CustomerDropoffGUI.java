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

public class CustomerDropoffGUI {

	private JFrame background;
	private JPanel contentPane;
	private JLabel title_lbl;
	private JLabel name_lbl;
	private JTextField name_txt;
	private JLabel type_lbl;
	private JTextField type_txt;
	private JLabel license_lbl;
	private JTextField license_txt;
	private JButton submit_btn;
	private JLabel confirm_lbl;

	public CustomerDropoffGUI() {
		background = new JFrame("Drop Off Car");
		background.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		background.setBounds(160, 160, 450, 360);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		background.setContentPane(contentPane);
		contentPane.setLayout(null);

		title_lbl = new JLabel("Drop off your car", SwingConstants.CENTER);
		title_lbl.setBounds(0, 20, 450, 16);
		contentPane.add(title_lbl);

		name_lbl = new JLabel("Name");
		name_lbl.setBounds(60, 65, 100, 16);
		contentPane.add(name_lbl);

		name_txt = new JTextField();
		name_txt.setBounds(170, 60, 200, 26);
		contentPane.add(name_txt);
		name_txt.setColumns(10);

		type_lbl = new JLabel("Car type");
		type_lbl.setBounds(60, 105, 100, 16);
		contentPane.add(type_lbl);

		type_txt = new JTextField();
		type_txt.setBounds(170, 100, 200, 26);
		contentPane.add(type_txt);
		type_txt.setColumns(10);

		license_lbl = new JLabel("License #");
		license_lbl.setBounds(60, 145, 100, 16);
		contentPane.add(license_lbl);

		license_txt = new JTextField();
		license_txt.setBounds(170, 140, 200, 26);
		contentPane.add(license_txt);
		license_txt.setColumns(10);

		submit_btn = new JButton("Submit");
		submit_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String name = name_txt.getText().trim();
				String license = license_txt.getText().trim();
				String type = type_txt.getText().trim();
				if (name.isEmpty() || license.isEmpty() || type.isEmpty()) {
					JOptionPane.showMessageDialog(background, "Please fill in every field.");
					return;
				}
				int ticket_num = dropoff(name, license, type);
				confirm_lbl.setText("<html>Name: " + name + "<br>Type: " + type
						+ "<br>License #: " + license
						+ "<br><b>Ticket number: " + ticket_num + "</b></html>");
				submit_btn.setEnabled(false);
			}
		});
		submit_btn.setBounds(165, 185, 117, 29);
		contentPane.add(submit_btn);

		confirm_lbl = new JLabel("");
		confirm_lbl.setBounds(60, 225, 330, 80);
		contentPane.add(confirm_lbl);
	}

	public int dropoff(String name, String license, String type) {
		VehicleManager vm = new VehicleManager();
		int ticket_num = vm.new_dropoff(name, license, type);
		return ticket_num;
	}

	public void show() {
		background.setVisible(true);
	}
}
