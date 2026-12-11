package main;

import java.time.LocalDateTime;

public class Vehicle {
	private String license_plate;
	private String type;
	private String name;
	private String status;
	private int ticketNum;
	private LocalDateTime dropoffTime;
	private int spotNumber; // not in the class diagram yet: -1 = not in the lot

	public Vehicle(String name, String license_plate, String type, int ticketNum) {
		super();
		this.name = name;
		this.license_plate = license_plate;
		this.type = type;
		this.ticketNum = ticketNum;
		this.dropoffTime = LocalDateTime.now();
		this.spotNumber = -1;
	}

	public String getLicense_plate() {
		return license_plate;
	}
	public void setLicense_plate(String license_plate) {
		this.license_plate = license_plate;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public int getTicketNum() {
		return ticketNum;
	}
	public void setTicketNum(int ticketNum) {
		this.ticketNum = ticketNum;
	}
	public LocalDateTime getDropoffTime() {
		return dropoffTime;
	}
	public void setDropoffTime(LocalDateTime dropoffTime) {
		this.dropoffTime = dropoffTime;
	}
	public int getSpotNumber() {
		return spotNumber;
	}
	public void setSpotNumber(int spotNumber) {
		this.spotNumber = spotNumber;
	}

	@Override
	public String toString() {
		return "Vehicle [ticketNum=" + ticketNum + ", name=" + name + ", license_plate=" + license_plate
				+ ", type=" + type + ", status=" + status + "]";
	}
}
