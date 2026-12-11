package main;

public class PaymentGateway {

	// stand-in for a real payment processor: every payment is approved
	public void submit_payment(String cardNum, String cardCVV, String cardEXP, double amount) {
		String last4 = cardNum;
		if (cardNum.length() > 4) {
			last4 = cardNum.substring(cardNum.length() - 4);
		}
		System.out.println("Payment of $" + String.format("%.2f", amount)
				+ " approved for card ending in " + last4);
	}
}
