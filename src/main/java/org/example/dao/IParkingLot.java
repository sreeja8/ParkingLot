package org.example.dao;

import org.example.VehicleType;
import org.example.entity.ParkingSpot;

import java.util.ArrayList;
import java.util.Arrays;

public interface IParkingLot {
    void add(ParkingSpot parkingSpot);
    void remove(ParkingSpot parkingSpot);
    ArrayList<ParkingSpot> getParkingSpotList();
    int getParkingLotSize();
    ParkingSpot getAvailableParkingByType(VehicleType vehicleType);
}
