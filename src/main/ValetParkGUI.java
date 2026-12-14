package main;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ValetParkGUI {

	private JFrame background;
	private JFrame previous;
	private JPanel contentPane;
	private JButton back_btn;
	private JLabel prompt_lbl;
	private JLabel message_lbl;
	private JPanel lot_pnl;
	private JButton[] spot_btns;

	public ValetParkGUI(JFrame previous) {
		this.previous = previous;
		background = new JFrame("Park Vehicle");
		background.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		background.setBounds(100, 100, 600, 480);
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

		prompt_lbl = new JLabel("", SwingConstants.CENTER);
		prompt_lbl.setBounds(110, 45, 380, 16);
		contentPane.add(prompt_lbl);

		message_lbl = new JLabel("", SwingConstants.CENTER);
		message_lbl.setBounds(110, 68, 380, 16);
		contentPane.add(message_lbl);

		// spots sit in a grid that scrolls when the lot is large
		lot_pnl = new JPanel(new GridLayout(0, 4, 8, 8));
		JPanel lot_wrap = new JPanel(new FlowLayout(FlowLayout.LEFT));
		lot_wrap.add(lot_pnl);
		JScrollPane scroll = new JScrollPane(lot_wrap);
		scroll.getVerticalScrollBar().setUnitIncrement(16);
		scroll.setBounds(20, 95, 545, 330);
		contentPane.add(scroll);
	}

	public void show() {
		VehicleManager vm = VehicleManager.get_instance();
		Vehicle[] lot = vm.get_parking_lot();
		Vehicle nextVehicle = vm.get_next_to_park();
		render(nextVehicle, lot);
		background.setLocation(previous.getLocation());
		previous.setVisible(false);
		background.setVisible(true);
	}

	public void select_spot(Vehicle vehicle, int spotNumber) {
		VehicleManager vm = VehicleManager.get_instance();
		vm.park(vehicle, spotNumber);
		go_back();
	}

	public void go_back() {
		background.dispose();
		previous.setVisible(true);
	}

	private void render(Vehicle nextVehicle, Vehicle[] lot) {
		if (nextVehicle == null) {
			prompt_lbl.setText("No vehicles are waiting to be parked.");
		} else {
			prompt_lbl.setText("Where will you park ticket number " + nextVehicle.getTicketNum()
					+ " for " + nextVehicle.getName() + "?");
		}

		spot_btns = new JButton[lot.length];
		boolean lot_full = true;
		for (int i = 0; i < lot.length; i++) {
			spot_btns[i] = new JButton();
			spot_btns[i].setPreferredSize(new Dimension(120, 75));
			if (lot[i] != null) {
				// taken slots look like the other screens: blue = parked, green = awaiting pickup
				spot_btns[i].setContentAreaFilled(false);
				spot_btns[i].setOpaque(true);
				spot_btns[i].setBorder(BorderFactory.createLineBorder(Color.BLACK));
				// long plates are shortened so they fit in the slot
				String plate = lot[i].getLicense_plate();
				if (plate.length() > 10) {
					plate = plate.substring(0, 9) + "\u2026";
				}
				// wide letters (e.g. WWWW) or a bigger font can still overflow: trim until it fits
				FontMetrics fm = spot_btns[i].getFontMetrics(spot_btns[i].getFont());
				int max_width = 120 - spot_btns[i].getInsets().left - spot_btns[i].getInsets().right - 6;
				while (fm.stringWidth(plate) > max_width && plate.length() > 2) {
					plate = plate.substring(0, plate.length() - 2) + "\u2026";
				}
				spot_btns[i].setText("<html><center>Slot " + (i + 1) + "<br>Ticket #"
						+ lot[i].getTicketNum() + "<br>" + plate + "</center></html>");
				spot_btns[i].setBackground(new Color(204, 226, 255));
				if (lot[i].getStatus().equals("AWAITING PICKUP")) {
					spot_btns[i].setBackground(new Color(212, 237, 218));
				}
				final int taken = i + 1;
				spot_btns[i].addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						message_lbl.setText("Slot " + taken + " is taken. Pick an empty slot.");
					}
				});
			} else {
				lot_full = false;
				spot_btns[i].setText("<html><center>Slot " + (i + 1) + "<br>Press here</center></html>");
				spot_btns[i].setEnabled(nextVehicle != null);
				final Vehicle vehicle = nextVehicle;
				final int spotNumber = i;
				spot_btns[i].addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						select_spot(vehicle, spotNumber);
					}
				});
			}
			lot_pnl.add(spot_btns[i]);
		}

		if (nextVehicle != null && lot_full) {
			message_lbl.setText("The parking lot is full.");
		}
	}
}
