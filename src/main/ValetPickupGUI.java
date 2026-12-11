package main;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ValetPickupGUI {

	private JFrame background;
	private JPanel contentPane;
	private JLabel title_lbl;
	private JTable awaiting_tbl;
	private JLabel[] spot_lbls;
	private JLabel ticket_lbl;
	private JTextField ticket_txt;
	private JButton submit_btn;

	public ValetPickupGUI() {
		background = new JFrame("Retrieve Car");
		background.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		background.setBounds(160, 160, 720, 360);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		background.setContentPane(contentPane);
		contentPane.setLayout(null);

		title_lbl = new JLabel("Awaiting Pickup");
		title_lbl.setBounds(20, 20, 200, 16);
		contentPane.add(title_lbl);

		DefaultTableModel model = new DefaultTableModel(
				new String[] { "Name", "Car Status", "Ticket #" }, 0) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		awaiting_tbl = new JTable(model);
		awaiting_tbl.getColumnModel().getColumn(0).setPreferredWidth(80);
		awaiting_tbl.getColumnModel().getColumn(1).setPreferredWidth(180);
		awaiting_tbl.getColumnModel().getColumn(2).setPreferredWidth(60);
		JScrollPane scroll = new JScrollPane(awaiting_tbl);
		scroll.setBounds(20, 45, 340, 170);
		contentPane.add(scroll);

		ticket_lbl = new JLabel("Enter ticket # to pickup");
		ticket_lbl.setBounds(20, 245, 170, 16);
		contentPane.add(ticket_lbl);

		ticket_txt = new JTextField();
		ticket_txt.setBounds(190, 240, 100, 26);
		contentPane.add(ticket_txt);
		ticket_txt.setColumns(10);

		submit_btn = new JButton("Submit");
		submit_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int ticket_num;
				try {
					ticket_num = Integer.parseInt(ticket_txt.getText().trim());
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(background, "Please enter a valid ticket number.");
					return;
				}
				pickup_car(ticket_num);
			}
		});
		submit_btn.setBounds(300, 240, 100, 29);
		contentPane.add(submit_btn);
	}

	public void show() {
		VehicleManager vm = new VehicleManager();
		Vehicle[] parking_lot = vm.get_parking_lot();
		render_lot(parking_lot);
		background.setVisible(true);
	}

	public void pickup_car(int ticket_num) {
		VehicleManager vm = new VehicleManager();
		// error handling (kept in code, left off the sequence diagram)
		Vehicle v = vm.get_vehicle(ticket_num);
		if (v == null || !v.getStatus().equals("AWAITING PICKUP")) {
			JOptionPane.showMessageDialog(background,
					"Ticket #" + ticket_num + " is not awaiting pickup.");
			return;
		}
		vm.set_status(ticket_num, "PICKED UP");
		background.dispose();
	}

	public void render_lot(Vehicle[] parking_lot) {
		DefaultTableModel model = (DefaultTableModel) awaiting_tbl.getModel();
		spot_lbls = new JLabel[parking_lot.length];

		JLabel lot_lbl = new JLabel("Parking lot", SwingConstants.CENTER);
		lot_lbl.setBounds(390, 20, 300, 16);
		contentPane.add(lot_lbl);

		for (int i = 0; i < parking_lot.length; i++) {
			Vehicle v = parking_lot[i];
			spot_lbls[i] = new JLabel("", SwingConstants.CENTER);
			spot_lbls[i].setBorder(BorderFactory.createLineBorder(Color.BLACK));
			spot_lbls[i].setOpaque(true);
			if (v == null) {
				spot_lbls[i].setText("<html><center>Slot " + (i + 1) + "<br>(empty)</center></html>");
			} else {
				spot_lbls[i].setText("<html><center>Slot " + (i + 1) + "<br>Ticket #"
						+ v.getTicketNum() + "<br>" + v.getLicense_plate() + "</center></html>");
				if (v.getStatus().equals("AWAITING PICKUP")) {
					spot_lbls[i].setBackground(new Color(212, 237, 218));
					model.addRow(new Object[] { v.getName(),
							"Slot " + (i + 1) + ", awaiting pickup", v.getTicketNum() });
				}
			}
			int col = i % 2;
			int row = i / 2;
			spot_lbls[i].setBounds(395 + col * 150, 45 + row * 85, 140, 75);
			contentPane.add(spot_lbls[i]);
		}
	}
}
