public class SlotDistance implements Comparable<SlotDistance> {
    private Slot slot;
    private double distance;

    public SlotDistance(Slot slot, double distance) {
        this.slot = slot;
        this.distance = distance;
    }

    public Slot getSlot() { return slot; }

    @Override
    public int compareTo(SlotDistance other) {
        int distCompare = Double.compare(this.distance, other.distance);
        
        if (distCompare == 0) {
            return this.slot.getSlotId().compareTo(other.slot.getSlotId());
        }
        return distCompare;
    }
}