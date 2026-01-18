package week11;


public class Maize extends Crop implements Transportable {
    private static final double YIELD_PER_HECTARE = 2800; 
    private static final double WATER_PER_HECTARE = 5000000; 
    private static final double TRANSPORT_COST_PER_KG = 4.5; 
    
    public Maize(double landArea) {
        super("Maize", "Spring/Summer", landArea);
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