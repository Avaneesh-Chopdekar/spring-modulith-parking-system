package com.example.ParkingSystem.entry;

import com.example.ParkingSystem.event.VehicleEnteredEvent;
import com.example.ParkingSystem.event.VehicleExitedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ExitService {

    private final ApplicationEventPublisher eventPublisher;
    private final ParkingEntryRepository entryRepository;

    public ExitService(ApplicationEventPublisher eventPublisher, ParkingEntryRepository entryRepository) {
        this.eventPublisher = eventPublisher;
        this.entryRepository = entryRepository;
    }

    public void vehicleExit(String vehicleNumber) {
        ParkingEntry parkingEntry  = entryRepository.findByVehicleNumberAndActiveTrue(vehicleNumber)
                .orElseThrow(() -> new RuntimeException("No active entry found for vehicle: " + vehicleNumber));
        parkingEntry.setExitTime(LocalDateTime.now());
        parkingEntry.setActive(false);
        entryRepository.save(parkingEntry);
        // publish an event to slot allocation service
        eventPublisher.publishEvent(new VehicleExitedEvent(vehicleNumber, parkingEntry.getEntryTime(), parkingEntry.getExitTime()));
    }
}
