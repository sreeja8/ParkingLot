package org.example.entity;

import org.example.VehicleType;

public class ParkingSpot {
    private int parkingSpotId;
    private VehicleType vehicleType;

    private boolean isOccupied;

    public ParkingSpot(int parkingSpotId, VehicleType vehicleType, boolean isOccupied) {
        this.parkingSpotId = parkingSpotId;
        this.vehicleType = vehicleType;
        this.isOccupied = isOccupied;
    }

    public int getParkingSpotId() {
        return parkingSpotId;
    }

    public void setParkingSpotId(int parkingSpotId) {
        this.parkingSpotId = parkingSpotId;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public boolean isOccupied() {
        return isOccupied;
    }
}
