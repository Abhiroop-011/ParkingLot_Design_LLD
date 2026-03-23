import java.util.EnumMap;
import java.util.Map;

public class HourlyPricingStrategy implements PricingStrategy{

    private Map<SlotType, Double> hourlyRates;

    public HourlyPricingStrategy() {
        this.hourlyRates = new EnumMap<>(SlotType.class);
        
        hourlyRates.put(SlotType.SMALL, 20.0);  
        hourlyRates.put(SlotType.MEDIUM, 50.0); 
        hourlyRates.put(SlotType.LARGE, 100.0);
    }

    @Override
    public double calculateCost(ParkingTicket ticket, long exitTime){
        long entryTime = ticket.getEntryTime();
        
        long duration = exitTime - entryTime;

        double durationInHours = Math.ceil(duration / (1000.0*60*60));

        if(duration == 0){
            duration = 1;
        }

        SlotType type = ticket.getAssignedSlot().getSlotType();
        double rate = hourlyRates.getOrDefault(type, 50.0); 

        return durationInHours * rate;
    }
}