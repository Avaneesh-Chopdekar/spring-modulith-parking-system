package com.example.ParkingSystem.allocation;

import com.example.ParkingSystem.event.VehicleEnteredEvent;
import com.example.ParkingSystem.event.VehicleExitedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class SlotAllocationService {


    private final SlotRepository slotRepository;

    public SlotAllocationService(SlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    @EventListener
    public void handleVehicleEntry(VehicleEnteredEvent event) {
        Slot slot = slotRepository.findFirstByAvailableTrue()
                .orElseThrow(() -> new RuntimeException("No available slots"));
        slot.setAvailable(false);
        slot.setVehicleNumber(event.vehicleNumber());
        slotRepository.save(slot);

        System.out.println("Allocated slot " + slot.getSlotCode() + " to vehicle " + event.vehicleNumber());
    }

    @EventListener
    public void handleVehicleExit(VehicleExitedEvent event) {
        Slot slot = slotRepository.findByVehicleNumber(event.vehicleNumber())
                .orElseThrow(() -> new RuntimeException("No slot found for vehicle: " + event.vehicleNumber()));
        slot.setAvailable(true);
        slot.setVehicleNumber(null);
        slotRepository.save(slot);

        System.out.println("Freed slot " + slot.getSlotCode() + " from vehicle " + event.vehicleNumber());
    }
}
