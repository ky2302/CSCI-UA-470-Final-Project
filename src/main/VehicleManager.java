package main;

import java.util.ArrayList;
import java.util.List;

// Singleton: every class shares the one VehicleManager from get_instance()
public class VehicleManager {
	private static VehicleManager instance;
	public static final int LOT_SIZE = 12;
	private List<Vehicle> all_vehicles;
	private Vehicle[] parking_lot;

	private VehicleManager() {
		all_vehicles = new ArrayList<Vehicle>();
		parking_lot = new Vehicle[LOT_SIZE];
	}

	public static VehicleManager get_instance() {
		if (instance == null) {
			instance = new VehicleManager();
		}
		return instance;
	}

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
		if (status.equals("PICKED UP")) {
			for (int i = 0; i < parking_lot.length; i++) {
				if (parking_lot[i] == vehicle) {
					parking_lot[i] = null;
				}
			}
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
