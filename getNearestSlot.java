import java.util.*;
class getNearestSlot implements GetSlotStrategy {
    
    private Map<String, Map<SlotType, TreeSet<SlotDistance>>> emptySlotsTree;
    
    private Map<String, Map<String, Double>> distanceMemory;

    public getNearestSlot(List<EntryGate> gates, List<Floor> floors) {
        this.emptySlotsTree = new HashMap<>();
        this.distanceMemory = new HashMap<>();
        
        calculateDistancesAtStartup(gates, floors); 
    }

    @Override
    public Slot getSlot(EntryGate gate, SlotType type) {
        TreeSet<SlotDistance> slotsForThisGate = emptySlotsTree.get(gate.getGateId()).get(type);
        
        if (slotsForThisGate == null || slotsForThisGate.isEmpty()) {
            return null;
        }

        return slotsForThisGate.first().getSlot(); 
    }

    @Override
    public void markSlotTaken(Slot slot) {
        for (String gateId : emptySlotsTree.keySet()) {
            TreeSet<SlotDistance> slotsForThisGate = emptySlotsTree.get(gateId).get(slot.getSlotType());
            
            if (slotsForThisGate != null) {
                slotsForThisGate.removeIf(sd -> sd.getSlot().getSlotId().equals(slot.getSlotId()));
            }
        }
    }

   @Override
    public void markSlotFree(Slot slot) {
        for (String gateId : emptySlotsTree.keySet()) {
            double distance = distanceMemory.get(gateId).get(slot.getSlotId());
            TreeSet<SlotDistance> slotsForThisGate = emptySlotsTree.get(gateId).get(slot.getSlotType());
            
            if (slotsForThisGate != null) {
                slotsForThisGate.add(new SlotDistance(slot, distance));
            }
        }
    }

    private void calculateDistancesAtStartup(List<EntryGate> gates, List<Floor> floors) {
        for (EntryGate gate : gates) {
            emptySlotsTree.put(gate.getGateId(), new EnumMap<>(SlotType.class));
            distanceMemory.put(gate.getGateId(), new HashMap<>());

            for (Floor floor : floors) {
                for (Slot slot : floor.getSlots()) {
                    
                    double dist = Math.abs(gate.getGateId().hashCode() - slot.getSlotId().hashCode()) % 100;
                    
                    distanceMemory.get(gate.getGateId()).put(slot.getSlotId(), dist);
                    
                    emptySlotsTree.get(gate.getGateId())
                        .computeIfAbsent(slot.getSlotType(), k -> new TreeSet<>())
                        .add(new SlotDistance(slot, dist));
                }
            }
        }
    }
}