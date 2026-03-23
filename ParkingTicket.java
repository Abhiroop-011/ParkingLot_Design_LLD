class ParkingTicket{
    private final String ticketId;
    private final String vehicleNumber;
    private final long entryTime;
    private final EntryGate entryGate;
    private final Slot assignedSlot;

    private ParkingTicket(TicketBuilder builder){
        this.ticketId = builder.ticketId;
        this.vehicleNumber = builder.vehicleNumber;
        this.entryTime = builder.entryTime;
        this.entryGate = builder.entryGate;
        this.assignedSlot = builder.assignedSlot;
    }

    public static class TicketBuilder{
        private String ticketId;
        private String vehicleNumber;
        private long entryTime;
        private EntryGate entryGate;
        private Slot assignedSlot;

        public TicketBuilder setTicketId(String ticketId) { this.ticketId = ticketId; return this; }
        public TicketBuilder setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; return this; }
        public TicketBuilder setEntryTime(long entryTime) { this.entryTime = entryTime; return this; }
        public TicketBuilder setEntryGate(EntryGate entryGate) { this.entryGate = entryGate; return this; }
        public TicketBuilder setAssignedSlot(Slot assignedSlot) { this.assignedSlot = assignedSlot; return this; }

        public ParkingTicket build(){
            return new ParkingTicket(this); 
        }
    }

    public String getTicketId(){
        return ticketId;
    }

    public String getVehicleNumber(){
        return vehicleNumber;
    }

    public long getEntryTime(){
        return entryTime;
    }

    public EntryGate getEntryGate(){
        return entryGate;
    }

    public Slot getAssignedSlot(){
        return assignedSlot;
    }
}