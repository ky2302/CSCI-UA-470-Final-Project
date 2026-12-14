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
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ValetPickupGUI {

	private JFrame background;
	private JFrame previous;
	private JPanel contentPane;
	private JButton back_btn;
	private JLabel title_lbl;
	private JTable awaiting_tbl;
	private JPanel lot_pnl;
	private JLabel[] spot_lbls;
	private JLabel ticket_lbl;
	private JTextField ticket_txt;
	private JButton submit_btn;

	public ValetPickupGUI(JFrame previous) {
		this.previous = previous;
		background = new JFrame("Retrieve Vehicle");
		background.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		background.setBounds(100, 100, 970, 420);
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

		title_lbl = new JLabel("Awaiting Pickup");
		title_lbl.setBounds(20, 48, 200, 16);
		contentPane.add(title_lbl);

		DefaultTableModel model = new DefaultTableModel(
				new String[] { "Name", "Vehicle Status", "Ticket #" }, 0) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		awaiting_tbl = new JTable(model);
		awaiting_tbl.getColumnModel().getColumn(0).setPreferredWidth(80);
		awaiting_tbl.getColumnModel().getColumn(1).setPreferredWidth(180);
		awaiting_tbl.getColumnModel().getColumn(2).setPreferredWidth(60);
		JScrollPane scroll = new JScrollPane(awaiting_tbl);
		scroll.setBounds(20, 70, 350, 250);
		contentPane.add(scroll);

		JLabel lot_lbl = new JLabel("Parking lot");
		lot_lbl.setBounds(390, 48, 200, 16);
		contentPane.add(lot_lbl);

		lot_pnl = new JPanel(new GridLayout(0, 4, 8, 8));
		JPanel lot_wrap = new JPanel(new FlowLayout(FlowLayout.LEFT));
		lot_wrap.add(lot_pnl);
		JScrollPane lot_scroll = new JScrollPane(lot_wrap);
		lot_scroll.getVerticalScrollBar().setUnitIncrement(16);
		lot_scroll.setBounds(390, 70, 550, 262);
		contentPane.add(lot_scroll);

		ticket_lbl = new JLabel("Enter ticket # to pickup");
		ticket_lbl.setBounds(20, 345, 170, 16);
		contentPane.add(ticket_lbl);

		ticket_txt = new JTextField();
		ticket_txt.setBounds(190, 340, 100, 26);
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
				pickup_vehicle(ticket_num);
			}
		});
		submit_btn.setBounds(300, 340, 100, 29);
		contentPane.add(submit_btn);
	}

	public void show() {
		VehicleManager vm = VehicleManager.get_instance();
		Vehicle[] parking_lot = vm.get_parking_lot();
		render_lot(parking_lot);
		background.setLocation(previous.getLocation());
		previous.setVisible(false);
		background.setVisible(true);
	}

	public void pickup_vehicle(int ticket_num) {
		VehicleManager vm = VehicleManager.get_instance();
		// error handling (kept in code, left off the sequence diagram)
		Vehicle v = vm.get_vehicle(ticket_num);
		if (v == null || !v.getStatus().equals("AWAITING PICKUP")) {
			JOptionPane.showMessageDialog(background,
					"Ticket #" + ticket_num + " is not awaiting pickup.");
			return;
		}
		vm.set_status(ticket_num, "PICKED UP");
		go_back();
	}

	public void go_back() {
		background.dispose();
		previous.setVisible(true);
	}

	public void render_lot(Vehicle[] parking_lot) {
		DefaultTableModel model = (DefaultTableModel) awaiting_tbl.getModel();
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
					model.addRow(new Object[] { v.getName(),
							"Slot " + (i + 1) + ", awaiting pickup", v.getTicketNum() });
				}
			}
			lot_pnl.add(spot_lbls[i]);
		}
	}
}
