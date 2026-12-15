package main;

import java.time.Duration;
import java.time.LocalDateTime;

public class FeeCalculator {
	private double per_minute_rate = 0.25;

	// fee = rate for every started minute since drop off (min. 1 minute)
	public double calculateFee(int ticketNum) {
		VehicleManager vm = VehicleManager.get_instance();
		Vehicle vehicle = vm.get_vehicle(ticketNum);
		if (vehicle == null) {
			return 0;
		}
		long seconds = Duration.between(vehicle.getDropoffTime(), LocalDateTime.now()).getSeconds();
		long minutes = (seconds + 59) / 60;
		if (minutes < 1) {
			minutes = 1;
		}
		return per_minute_rate * minutes;
	}
}
