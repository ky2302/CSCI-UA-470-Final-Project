package main;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ValetParkGUI {

	private JFrame background;
	private JPanel contentPane;
	private JLabel prompt_lbl;
	private JLabel message_lbl;
	private JButton[] spot_btns;

	public ValetParkGUI() {
		background = new JFrame("Park Car");
		background.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		background.setBounds(160, 160, 450, 390);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		background.setContentPane(contentPane);
		contentPane.setLayout(null);

		prompt_lbl = new JLabel("", SwingConstants.CENTER);
		prompt_lbl.setBounds(0, 25, 450, 16);
		contentPane.add(prompt_lbl);

		message_lbl = new JLabel("", SwingConstants.CENTER);
		message_lbl.setBounds(0, 55, 450, 16);
		contentPane.add(message_lbl);
	}

	public void show() {
		VehicleManager vm = new VehicleManager();
		Vehicle[] lot = vm.get_parking_lot();
		Vehicle nextVehicle = vm.get_next_to_park();
		render(nextVehicle, lot);
		background.setVisible(true);
	}

	public void select_spot(Vehicle vehicle, int spotNumber) {
		VehicleManager vm = new VehicleManager();
		vm.park(vehicle, spotNumber);
		background.dispose();
	}

	private void render(Vehicle nextVehicle, Vehicle[] lot) {
		if (nextVehicle == null) {
			prompt_lbl.setText("No cars are waiting to be parked.");
		} else {
			prompt_lbl.setText("Where will you park ticket number " + nextVehicle.getTicketNum()
					+ " for " + nextVehicle.getName() + "?");
		}

		spot_btns = new JButton[lot.length];
		boolean lot_full = true;
		for (int i = 0; i < lot.length; i++) {
			spot_btns[i] = new JButton();
			if (lot[i] != null) {
				spot_btns[i].setText("<html><center>Slot " + (i + 1) + "<br>Ticket #"
						+ lot[i].getTicketNum() + "<br>" + lot[i].getLicense_plate() + "</center></html>");
				spot_btns[i].setEnabled(false);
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
			int col = i % 2;
			int row = i / 2;
			spot_btns[i].setBounds(70 + col * 160, 90 + row * 90, 150, 75);
			contentPane.add(spot_btns[i]);
		}

		if (nextVehicle != null && lot_full) {
			message_lbl.setText("The parking lot is full.");
		}
	}
}
