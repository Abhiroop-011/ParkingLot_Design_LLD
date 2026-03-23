interface PricingStrategy{
    double calculateCost(ParkingTicket ticket, long exitTime);
}