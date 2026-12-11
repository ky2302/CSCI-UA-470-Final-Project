package main;

import java.util.ArrayList;
import java.util.List;

public class VehicleManager {
	// static so every GUI that does "new VehicleManager()" sees the same data
	// for the whole session (no Singleton, per the team's design notes)
	public static final int LOT_SIZE = 4;
	private static List<Vehicle> all_vehicles = new ArrayList<Vehicle>();
	private static Vehicle[] parking_lot = new Vehicle[LOT_SIZE];

	public int new_dropoff(String name, String license, String type) {
		int ticketNum = all_vehicles.size() + 1;
		Vehicle v = new Vehicle(name, license, type, ticketNum);
		v.setStatus("AWAITING PARKING");
		all_vehicles.add(v);
		return ticketNum;
	}

	public Vehicle[] get_parking_lot() {
		return parking_lot;
	}

	// vehicle with status "AWAITING PARKING" and the lowest ticket number
	public Vehicle get_next_to_park() {
		for (Vehicle v : all_vehicles) {
			if (v.getStatus().equals("AWAITING PARKING")) {
				return v;
			}
		}
		return null;
	}

	public void park(Vehicle vehicle, int spotNumber) {
		parking_lot[spotNumber] = vehicle;
		vehicle.setSpotNumber(spotNumber);
		vehicle.setStatus("PARKED");
	}

	public Vehicle get_vehicle(int ticketNum) {
		for (Vehicle v : all_vehicles) {
			if (v.getTicketNum() == ticketNum) {
				return v;
			}
		}
		return null;
	}

	public void set_status(Vehicle vehicle, String status) {
		vehicle.setStatus(status);
		// a picked-up vehicle leaves the lot, so its spot opens up again
		if (status.equals("PICKED UP") && vehicle.getSpotNumber() >= 0) {
			parking_lot[vehicle.getSpotNumber()] = null;
			vehicle.setSpotNumber(-1);
		}
	}

	public void set_status(int ticketNum, String status) {
		Vehicle v = get_vehicle(ticketNum);
		if (v != null) {
			set_status(v, status);
		}
	}

	public List<Vehicle> get_all() {
		return all_vehicles;
	}
}
