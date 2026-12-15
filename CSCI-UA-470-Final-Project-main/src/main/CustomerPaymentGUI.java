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

public class CustomerPaymentGUI {

	private JFrame background;
	private JFrame previous;
	private JPanel contentPane;
	private JButton back_btn;
	private JLabel title_lbl;
	private JLabel amount_lbl;
	private JLabel vehicle_lbl;
	private JLabel card_num_lbl;
	private JTextField card_num_txt;
	private JLabel card_cvv_lbl;
	private JTextField card_cvv_txt;
	private JLabel card_exp_lbl;
	private JTextField card_exp_txt;
	private JButton pay_btn;
	private JLabel receipt_lbl;
	private double fee;
	private Vehicle vehicle;

	public CustomerPaymentGUI(JFrame previous) {
		this.previous = previous;
		background = new JFrame("Payment");
		background.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		background.setBounds(100, 100, 450, 360);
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

		title_lbl = new JLabel("Payment", SwingConstants.CENTER);
		title_lbl.setBounds(110, 30, 230, 16);
		contentPane.add(title_lbl);

		amount_lbl = new JLabel("", SwingConstants.CENTER);
		amount_lbl.setBounds(0, 60, 450, 16);
		contentPane.add(amount_lbl);

		vehicle_lbl = new JLabel("", SwingConstants.CENTER);
		vehicle_lbl.setBounds(0, 82, 450, 16);
		contentPane.add(vehicle_lbl);

		card_num_lbl = new JLabel("Card number");
		card_num_lbl.setBounds(60, 125, 100, 16);
		contentPane.add(card_num_lbl);

		card_num_txt = new JTextField();
		card_num_txt.setBounds(170, 120, 200, 26);
		contentPane.add(card_num_txt);
		card_num_txt.setColumns(10);

		card_cvv_lbl = new JLabel("CVV");
		card_cvv_lbl.setBounds(60, 165, 100, 16);
		contentPane.add(card_cvv_lbl);

		card_cvv_txt = new JTextField();
		card_cvv_txt.setBounds(170, 160, 200, 26);
		contentPane.add(card_cvv_txt);
		card_cvv_txt.setColumns(10);

		card_exp_lbl = new JLabel("Expiry (MM/YY)");
		card_exp_lbl.setBounds(60, 205, 110, 16);
		contentPane.add(card_exp_lbl);

		card_exp_txt = new JTextField();
		card_exp_txt.setBounds(170, 200, 200, 26);
		contentPane.add(card_exp_txt);
		card_exp_txt.setColumns(10);

		pay_btn = new JButton("Press to Pay");
		pay_btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String cardNum = card_num_txt.getText().trim();
				String cardCVV = card_cvv_txt.getText().trim();
				String cardEXP = card_exp_txt.getText().trim();
				if (cardNum.isEmpty() || cardCVV.isEmpty() || cardEXP.isEmpty()) {
					JOptionPane.showMessageDialog(background, "Please fill in all card details.");
					return;
				}
				pay(cardNum, cardCVV, cardEXP);
			}
		});
		pay_btn.setBounds(165, 245, 117, 29);
		contentPane.add(pay_btn);

		receipt_lbl = new JLabel("", SwingConstants.CENTER);
		receipt_lbl.setBounds(0, 110, 450, 80);
		contentPane.add(receipt_lbl);
	}

	public void show(int ticketNum) {
		VehicleManager vm = VehicleManager.get_instance();
		Vehicle vehicle = vm.get_vehicle(ticketNum);
		// error handling (internal check only, no extra messages)
		if (vehicle == null || !vehicle.getStatus().equals("PARKED")) {
			JOptionPane.showMessageDialog(previous,
					"Ticket #" + ticketNum + " does not match a parked vehicle.");
			return;
		}
		FeeCalculator fc = new FeeCalculator();
		double fee = fc.calculateFee(ticketNum);
		render(fee, vehicle);
		background.setLocation(previous.getLocation());
		previous.setVisible(false);
		background.setVisible(true);
	}

	private void render(double fee, Vehicle vehicle) {
		this.fee = fee;
		this.vehicle = vehicle;
		amount_lbl.setText("Amount: $" + String.format("%.2f", fee));
		vehicle_lbl.setText("Ticket #" + vehicle.getTicketNum() + ": " + vehicle.getType()
				+ " (" + vehicle.getLicense_plate() + ")");
	}

	public void pay(String cardNum, String cardCVV, String cardEXP) {
		PaymentGateway pgw = new PaymentGateway();
		pgw.submit_payment(cardNum, cardCVV, cardEXP, fee);
		VehicleManager vm = VehicleManager.get_instance();
		vm.set_status(vehicle, "AWAITING PICKUP");
		display_receipt();
	}

	public void go_back() {
		background.dispose();
		previous.setVisible(true);
	}

	private void display_receipt() {
		amount_lbl.setVisible(false);
		vehicle_lbl.setVisible(false);
		card_num_lbl.setVisible(false);
		card_num_txt.setVisible(false);
		card_cvv_lbl.setVisible(false);
		card_cvv_txt.setVisible(false);
		card_exp_lbl.setVisible(false);
		card_exp_txt.setVisible(false);
		pay_btn.setVisible(false);
		title_lbl.setText("Receipt");
		receipt_lbl.setText("<html><center>Amount paid: $" + String.format("%.2f", fee)
				+ "<br><br>The valet will bring you your vehicle shortly.</center></html>");
	}
}
