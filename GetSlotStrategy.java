interface GetSlotStrategy{
    Slot getSlot(EntryGate gate, SlotType type);
    void markSlotFree(Slot slot);
    void markSlotTaken(Slot slot);
}