package main;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ValetViewGUI {

	private JFrame background;
	private JPanel contentPane;
	private JTable key_directory_tbl;
	private JLabel[] spot_lbls;

	public ValetViewGUI() {
		background = new JFrame("Key / Car Directory");
		background.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		background.setBounds(160, 160, 880, 360);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		background.setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel keys_lbl = new JLabel("Keys");
		keys_lbl.setBounds(20, 20, 100, 16);
		contentPane.add(keys_lbl);

		DefaultTableModel model = new DefaultTableModel(
				new String[] { "Name", "Car Status", "Ticket #", "Vehicle info" }, 0) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		key_directory_tbl = new JTable(model);
		key_directory_tbl.getColumnModel().getColumn(0).setPreferredWidth(70);
		key_directory_tbl.getColumnModel().getColumn(1).setPreferredWidth(170);
		key_directory_tbl.getColumnModel().getColumn(2).setPreferredWidth(55);
		key_directory_tbl.getColumnModel().getColumn(3).setPreferredWidth(300);
		JScrollPane scroll = new JScrollPane(key_directory_tbl);
		key_directory_tbl.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		scroll.setBounds(20, 45, 520, 260);
		contentPane.add(scroll);

		JLabel lot_lbl = new JLabel("Parking lot", SwingConstants.CENTER);
		lot_lbl.setBounds(550, 20, 300, 16);
		contentPane.add(lot_lbl);

		spot_lbls = new JLabel[VehicleManager.LOT_SIZE];
		for (int i = 0; i < spot_lbls.length; i++) {
			spot_lbls[i] = new JLabel("<html><center>Slot " + (i + 1) + "<br>(empty)</center></html>",
					SwingConstants.CENTER);
			spot_lbls[i].setBorder(BorderFactory.createLineBorder(Color.BLACK));
			int col = i % 2;
			int row = i / 2;
			spot_lbls[i].setBounds(555 + col * 150, 45 + row * 85, 140, 75);
			contentPane.add(spot_lbls[i]);
		}
	}

	public void show() {
		VehicleManager vm = new VehicleManager();
		List<Vehicle> all_vehicles = vm.get_all();
		render(all_vehicles);
		background.setVisible(true);
	}

	private void render(List<Vehicle> vehicles) {
		DefaultTableModel model = (DefaultTableModel) key_directory_tbl.getModel();
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("h:mm a");
		for (Vehicle v : vehicles) {
			// keys leave the directory once the car has been picked up
			if (v.getStatus().equals("PICKED UP")) {
				continue;
			}
			String status = v.getStatus();
			if (v.getSpotNumber() >= 0) {
				status = status + " (slot " + (v.getSpotNumber() + 1) + ")";
				spot_lbls[v.getSpotNumber()].setText("<html><center>Slot " + (v.getSpotNumber() + 1)
						+ "<br>Ticket #" + v.getTicketNum() + "<br>" + v.getLicense_plate()
						+ "</center></html>");
			}
			String info = v.getType() + " with license " + v.getLicense_plate()
					+ ", dropped off " + v.getDropoffTime().format(fmt);
			model.addRow(new Object[] { v.getName(), status, v.getTicketNum(), info });
		}
	}
}
