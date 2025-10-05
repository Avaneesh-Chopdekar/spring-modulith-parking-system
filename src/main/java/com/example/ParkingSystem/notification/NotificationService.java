package com.example.ParkingSystem.notification;

import com.example.ParkingSystem.event.VehicleEnteredEvent;
import com.example.ParkingSystem.event.VehicleExitedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @EventListener
    public void notifyOnVehicleEntry(VehicleEnteredEvent event) {
        // In a real system, this could be an email or SMS notification
        System.out.println("Notification: Vehicle " + event.vehicleNumber() + " has entered the parking lot at " + event.entryTime());
    }

    @EventListener
    public void notifyOnVehicleExit(VehicleExitedEvent event) {
        // In a real system, this could be an email or SMS notification
        System.out.println("Notification: Vehicle " + event.vehicleNumber() + " has exited the parking lot at " + event.exitTime());
    }
}
