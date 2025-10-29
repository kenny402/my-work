package models;

public class Vehicle {
    private int vehicleId;
    private int ownerId;
    private String plateNo;
    private String vehicleType;
    private String fuelType;
    private int year;
    private double mileage;

    public Vehicle() {}

    public Vehicle(int vehicleId, int ownerId, String plateNo, String vehicleType, String fuelType, int year, double mileage) {
        this.vehicleId = vehicleId;
        this.ownerId = ownerId;
        this.plateNo = plateNo;
        this.vehicleType = vehicleType;
        this.fuelType = fuelType;
        this.year = year;
        this.mileage = mileage;
    }

    // Getters and setters
    public int getVehicleId() { return vehicleId; }
    public void setVehicleId(int vehicleId) { this.vehicleId = vehicleId; }

    public int getOwnerId() { return ownerId; }
    public void setOwnerId(int ownerId) { this.ownerId = ownerId; }

    public String getPlateNo() { return plateNo; }
    public void setPlateNo(String plateNo) { this.plateNo = plateNo; }

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }

    public String getFuelType() { return fuelType; }
    public void setFuelType(String fuelType) { this.fuelType = fuelType; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public double getMileage() { return mileage; }
    public void setMileage(double mileage) { this.mileage = mileage; }
}
