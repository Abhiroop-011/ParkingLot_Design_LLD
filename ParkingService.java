import java.util.*;
public class ParkingService{
    private GetSlotStrategy slotStrategy;
    private PricingStrategy costStrategy;

    private Map<SlotType, Integer> counter = new HashMap<>(Map.of(
        SlotType.SMALL, 0,
        SlotType.MEDIUM, 0,
        SlotType.LARGE, 0
    ));

    public ParkingService(GetSlotStrategy slotStrategy, PricingStrategy costStrategy) {
        this.slotStrategy = slotStrategy;
        this.costStrategy = costStrategy;
    }

    public boolean status(SlotType type){
        return (counter.get(type) > 0);
    }

    public ParkingTicket park(String vehicleNumber, long entryTime, EntryGate gate, SlotType type){
        if (!status(type)) {
            throw new RuntimeException("Parking lot is full for this vehicle type.");
        }

        Slot nearestSlot = slotStrategy.getSlot(gate, type);
        
        if(nearestSlot == null){
            throw new RuntimeException("System error: Slot mismatch.");
        }

        slotStrategy.markSlotTaken(nearestSlot);
        nearestSlot.setTaken(true);
        decrementCounter(type);

        return new ParkingTicket.TicketBuilder()
                .setTicketId(UUID.randomUUID().toString())
                .setVehicleNumber(vehicleNumber)
                .setEntryTime(entryTime)
                .setEntryGate(gate)
                .setAssignedSlot(nearestSlot)
                .build();
    }

    public double exit(ParkingTicket ticket, long exitTime){
            double cost = costStrategy.calculateCost(ticket, exitTime);

            Slot freedSlot = ticket.getAssignedSlot();
            freedSlot.setTaken(false);
            slotStrategy.markSlotFree(freedSlot);
            incrementCounter(freedSlot.getSlotType());

            return cost;
    }

    private void decrementCounter(SlotType type){
        counter.put(type, counter.get(type)-1);
    }

    private void incrementCounter(SlotType type){
        counter.put(type, counter.get(type)+1);
    }
}