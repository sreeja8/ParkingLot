package org.example.service;

import org.example.entity.Ticket;
import org.example.entity.Vehicle;

public interface IParkingLotService {
    Ticket park(Vehicle vehicle);
    void unpark(Ticket ticket);
}
