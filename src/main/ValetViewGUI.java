package main;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ValetViewGUI {

	private JFrame background;
	private JFrame previous;
	private JPanel contentPane;
	private JButton back_btn;
	private JTable key_directory_tbl;
	private JPanel lot_pnl;
	private JLabel[] spot_lbls;

	public ValetViewGUI(JFrame previous) {
		this.previous = previous;
		background = new JFrame("Key / Vehicle Directory");
		background.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		background.setBounds(100, 100, 1145, 440);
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

		JLabel keys_lbl = new JLabel("Keys");
		keys_lbl.setBounds(20, 48, 100, 16);
		contentPane.add(keys_lbl);

		DefaultTableModel model = new DefaultTableModel(
				new String[] { "Name", "Vehicle Status", "Ticket #", "Time Parked", "Vehicle info" }, 0) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		key_directory_tbl = new JTable(model);
		key_directory_tbl.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		key_directory_tbl.getColumnModel().getColumn(0).setPreferredWidth(80);
		key_directory_tbl.getColumnModel().getColumn(1).setPreferredWidth(170);
		key_directory_tbl.getColumnModel().getColumn(2).setPreferredWidth(55);
		key_directory_tbl.getColumnModel().getColumn(3).setPreferredWidth(90);
		key_directory_tbl.getColumnModel().getColumn(4).setPreferredWidth(280);
		JScrollPane scroll = new JScrollPane(key_directory_tbl);
		scroll.setBounds(20, 70, 540, 320);
		contentPane.add(scroll);

		JLabel lot_lbl = new JLabel("Parking lot");
		lot_lbl.setBounds(575, 48, 200, 16);
		contentPane.add(lot_lbl);

		lot_pnl = new JPanel(new GridLayout(0, 4, 8, 8));
		JPanel lot_wrap = new JPanel(new FlowLayout(FlowLayout.LEFT));
		lot_wrap.add(lot_pnl);
		JScrollPane lot_scroll = new JScrollPane(lot_wrap);
		lot_scroll.getVerticalScrollBar().setUnitIncrement(16);
		lot_scroll.setBounds(575, 70, 550, 320);
		contentPane.add(lot_scroll);
	}

	public void show() {
		VehicleManager vm = VehicleManager.get_instance();
		List<Vehicle> all_vehicles = vm.get_all();
		Vehicle[] parking_lot = vm.get_parking_lot();
		render(all_vehicles, parking_lot);
		background.setLocation(previous.getLocation());
		previous.setVisible(false);
		background.setVisible(true);
	}

	public void go_back() {
		background.dispose();
		previous.setVisible(true);
	}

	private void render(List<Vehicle> vehicles, Vehicle[] parking_lot) {
		DefaultTableModel model = (DefaultTableModel) key_directory_tbl.getModel();
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("h:mm a");
		for (Vehicle v : vehicles) {
			// keys leave the directory once the vehicle has been picked up
			if (v.getStatus().equals("PICKED UP")) {
				continue;
			}
			String status = v.getStatus();
			for (int i = 0; i < parking_lot.length; i++) {
				if (parking_lot[i] == v) {
					status = status + " (slot " + (i + 1) + ")";
				}
			}
			long minutes = Duration.between(v.getDropoffTime(), LocalDateTime.now()).toMinutes();
			String elapsed = String.format("%d h %02d min", minutes / 60, minutes % 60);
			String info = v.getType() + " with license " + v.getLicense_plate()
					+ ", dropped off " + v.getDropoffTime().format(fmt);
			model.addRow(new Object[] { v.getName(), status, v.getTicketNum(), elapsed, info });
		}

		spot_lbls = new JLabel[parking_lot.length];
		for (int i = 0; i < parking_lot.length; i++) {
			Vehicle v = parking_lot[i];
			spot_lbls[i] = new JLabel("", SwingConstants.CENTER);
			spot_lbls[i].setPreferredSize(new Dimension(120, 75));
			spot_lbls[i].setBorder(BorderFactory.createLineBorder(Color.BLACK));
			spot_lbls[i].setOpaque(true);
			if (v == null) {
				spot_lbls[i].setText("<html><center>Slot " + (i + 1) + "<br>(empty)</center></html>");
			} else {
				// long plates are shortened so they fit in the slot
				String plate = v.getLicense_plate();
				if (plate.length() > 10) {
					plate = plate.substring(0, 9) + "\u2026";
				}
				// wide letters (e.g. WWWW) or a bigger font can still overflow: trim until it fits
				FontMetrics fm = spot_lbls[i].getFontMetrics(spot_lbls[i].getFont());
				int max_width = 120 - spot_lbls[i].getInsets().left - spot_lbls[i].getInsets().right - 6;
				while (fm.stringWidth(plate) > max_width && plate.length() > 2) {
					plate = plate.substring(0, plate.length() - 2) + "\u2026";
				}
				spot_lbls[i].setText("<html><center>Slot " + (i + 1) + "<br>Ticket #"
						+ v.getTicketNum() + "<br>" + plate + "</center></html>");
				// blue = parked, green = awaiting pickup
				spot_lbls[i].setBackground(new Color(204, 226, 255));
				if (v.getStatus().equals("AWAITING PICKUP")) {
					spot_lbls[i].setBackground(new Color(212, 237, 218));
				}
			}
			lot_pnl.add(spot_lbls[i]);
		}
	}
}
