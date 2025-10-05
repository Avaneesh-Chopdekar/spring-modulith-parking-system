package com.example.ParkingSystem.entry;

import com.example.ParkingSystem.event.VehicleEnteredEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EntryService {

    private final ApplicationEventPublisher eventPublisher;
    private final ParkingEntryRepository entryRepository;

    public EntryService(ApplicationEventPublisher eventPublisher, ParkingEntryRepository entryRepository) {
        this.eventPublisher = eventPublisher;
        this.entryRepository = entryRepository;
    }

    public void vehicleEntry(String vehicleNumber) {
        ParkingEntry parkingEntry = new ParkingEntry(null, vehicleNumber, LocalDateTime.now(), null, true);
        entryRepository.save(parkingEntry);
        // publish an event to slot allocation service
        eventPublisher.publishEvent(new VehicleEnteredEvent(vehicleNumber, parkingEntry.getEntryTime()));
    }
}
