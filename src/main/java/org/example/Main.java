package org.example;

import org.example.dao.IParkingLot;
import org.example.dao.ParkingLotImpl;
import org.example.entity.ParkingSpot;
import org.example.entity.Ticket;
import org.example.entity.Vehicle;
import org.example.service.IParkingLotService;
import org.example.service.ParkingLotServiceImpl;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        int parkingLotSize = 4;
        IParkingLot parkingLot = new ParkingLotImpl(parkingLotSize);
        IParkingLotService parkingLotService = new ParkingLotServiceImpl(parkingLot);

        Vehicle car1 = new Vehicle(1, VehicleType.CAR);
        Vehicle car2 = new Vehicle(2, VehicleType.CAR);
        Vehicle car3 = new Vehicle(3, VehicleType.CAR);
        Vehicle bike1 = new Vehicle(4, VehicleType.BIKE);

        Ticket ticket1 = parkingLotService.park(car1);
        Ticket ticket2 = parkingLotService.park(car2);
        Ticket ticket3 = parkingLotService.park(car3);
        parkingLotService.unpark(ticket2);
        parkingLotService.park(bike1);
    }
}

/*
Requirements:
1. User should be able to park, unpark
2. Support multiple vehicle types
3. When a user parks, they should be asssigned a ticket
 */