package main;

import java.time.Duration;
import java.time.LocalDateTime;

public class FeeCalculator {
	private double base_fee = 10.0;
	private double hourly_rate = 5.0;

	// fee = base fee + hourly rate for every started hour since drop off (min. 1 hour)
	public double calculateFee(int ticketNum) {
		VehicleManager vm = new VehicleManager();
		Vehicle v = vm.get_vehicle(ticketNum);
		if (v == null) {
			return 0;
		}
		long minutes = Duration.between(v.getDropoffTime(), LocalDateTime.now()).toMinutes();
		long hours = (minutes + 59) / 60;
		if (hours < 1) {
			hours = 1;
		}
		return base_fee + hourly_rate * hours;
	}
}
