package org.example.service;

import org.example.Exception.CustomException;
import org.example.Exception.DaoException;
import org.example.VehicleType;
import org.example.dao.IParkingLot;
import org.example.dao.ParkingLotImpl;
import org.example.entity.ParkingSpot;
import org.example.entity.Ticket;
import org.example.entity.Vehicle;

import java.util.ArrayList;
import java.util.Random;

public class ParkingLotServiceImpl implements IParkingLotService{
    IParkingLot parkingLot;
    public ParkingLotServiceImpl(IParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }

    @Override
    public Ticket park(Vehicle vehicle) {
        try{
            VehicleType vehicleType = vehicle.getVehicleType();
            ParkingSpot parkingSpot = parkingLot.getAvailableParkingByType(vehicleType);
            parkingSpot.setOccupied(true);
            Random random = new Random();
            Ticket ticket = new Ticket(random.nextInt(), vehicle, parkingSpot);
            System.out.println("Successfully parked vehicle " + ticket.getVehicle().getVehicleType() + ticket.getVehicle().getVehicleId());
            return ticket;
        }
        catch (DaoException e){
            throw new DaoException(e.getMessage());
        }
        catch(Exception e){
            throw new CustomException("Error occurred while parking");
        }
    }

    @Override
    public void unpark(Ticket ticket) {
        try{
            ParkingSpot parkingSpot = ticket.getParkingSpot();
            parkingSpot.setOccupied(false);
            System.out.println("Successfully unparked "+ ticket.getVehicle().getVehicleId());
        }
        catch (Exception e){
            throw new CustomException("Error occurred while unparking"+ e);
        }
    }
}
