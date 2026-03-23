class Slot{
    private String slotId;
    private boolean isTaken;
    private SlotType slotType;
    Slot(String slotId, SlotType st){
        this.slotId = slotId;
        this.isTaken = false;
        this.slotType = st;
    }

    public void setTaken(boolean taken){
        this.isTaken = taken;
    }

    public SlotType getSlotType(){
        return this.slotType;
    }

    public String getSlotId(){
        return this.slotId;
    }
}