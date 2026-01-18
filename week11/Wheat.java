package week11;


public class Wheat extends Crop implements Transportable {
    private static final double YIELD_PER_HECTARE = 2500;
    private static final double WATER_PER_HECTARE = 6500000;
    private static final double TRANSPORT_COST_PER_KG = 2.8; 
    
    public Wheat(double landArea) {
        super("Wheat", "Winter", landArea);
    }
    
    @Override
    public double calculateYield() {
        return landArea * YIELD_PER_HECTARE;
    }
    
    @Override
    public double calculateWaterRequirement() {
        return landArea * WATER_PER_HECTARE;
    }
    
    @Override
    public double calculateTransportCost() {
        return calculateYield() * TRANSPORT_COST_PER_KG;
    }
    
    @Override
    public String getTransportMethod() {
        return "Truck/Tractor";
    }
}