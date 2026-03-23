import java.util.*;
class ParkingLot{
    private String name;
    private List<Floor> floors;
    private List<EntryGate> gates;

    public ParkingLot(String name, List<Floor> floors, List<EntryGate> gates) {
        this.name = name;
        this.floors = floors;
        this.gates = gates;
    }
    
    public List<Floor> getFloors(){
        return floors;
    }
    public List<EntryGate> getGates(){
        return gates;
    }
}