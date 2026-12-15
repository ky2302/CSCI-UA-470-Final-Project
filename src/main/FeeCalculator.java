package main;

import java.time.Duration;
import java.time.LocalDateTime;

public class FeeCalculator {
	private double per_minute_rate = 0.25;

	public double calculateFee(int ticketNum) {
		VehicleManager vm = VehicleManager.get_instance();
		Vehicle v = vm.get_vehicle(ticketNum);
		if (v == null) {
			return 0;
		}
		long seconds = Duration.between(v.getDropoffTime(), LocalDateTime.now()).getSeconds();
		long minutes = (seconds + 59) / 60;
		if (minutes < 1) {
			minutes = 1;
		}
		return per_minute_rate * minutes;
	}
}
