package com.example.ParkingSystem.billing;

import com.example.ParkingSystem.event.VehicleExitedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class BillingService {
    private final BillingRecordRepository repository;

    public BillingService(BillingRecordRepository repository) {
        this.repository = repository;
    }

    @EventListener
    public void handleVehicleExit(VehicleExitedEvent event) {
        Duration duration = Duration.between(event.entryTime(), event.exitTime());
        double amount = Math.max(20, duration.toHours() * 50); // 50rs per hour
        BillingRecord record = new BillingRecord(null, event.vehicleNumber(), amount, event.exitTime());
        repository.save(record);
        System.out.println("Generated bill of amount " + amount + " for vehicle " + event.vehicleNumber() + " from " + event.entryTime() + " to " + event.exitTime());
    }
}
