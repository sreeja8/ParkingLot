package org.example.dao;

import org.example.Exception.DaoException;
import org.example.VehicleType;
import org.example.entity.ParkingSpot;

import java.util.ArrayList;

public class ParkingLotImpl implements IParkingLot{
    private ArrayList<ParkingSpot> parkingLotList;
    private int parkingLotSize;

    public ParkingLotImpl(int parkingLotSize) {
        this.parkingLotList = new ArrayList<>();
        this.parkingLotSize = parkingLotSize;
        //Prepare parking spots in parking lot
        for(int spot = 0; spot < 2; spot++) {
            ParkingSpot parkingSpot = new ParkingSpot(0,VehicleType.CAR,false);
            parkingLotList.add(parkingSpot);
        }
        for(int spot = 0; spot < 2; spot++) {
            ParkingSpot parkingSpot = new ParkingSpot(0,VehicleType.BIKE,false);
            parkingLotList.add(parkingSpot);
        }
    }

    @Override
    public void add(ParkingSpot parkingSpot) {
        try{
            parkingLotList.add(parkingSpot);
            return;
        }
        catch(Exception e){
            throw new DaoException("Unable to add parking spot");
        }
    }

    @Override
    public void remove(ParkingSpot parkingSpot) {
        try {
            parkingLotList.remove(parkingSpot);
            return;
        }
        catch (Exception e){
            throw new DaoException("Unable to remove parking spot");
        }
    }

    @Override
    public ArrayList<ParkingSpot> getParkingSpotList() {
        try{
            return parkingLotList;
        }
        catch (Exception e){
            throw new DaoException("Unable to get parking spot list");
        }
    }

    public int getParkingLotSize() {
        try{
            return parkingLotSize;
        }
        catch (Exception e){
            throw new DaoException("Unable to get parking lot size");
        }
    }

    public ParkingSpot getAvailableParkingByType(VehicleType vehicleType)
    {
        try{
            for(ParkingSpot parkingSpot : parkingLotList){
                if(parkingSpot.getVehicleType().equals(vehicleType) && parkingSpot.isOccupied() == false){
                    return parkingSpot;
                }
            }
            throw new DaoException("Unable to find available parking spot for vehicle type" + vehicleType);
        }
        catch (Exception e){
            throw new DaoException("Unable to get available parking by type");
        }
    }
}
