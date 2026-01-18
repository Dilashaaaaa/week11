package week11;



public class Rice extends Crop implements Transportable {
    private static final double YIELD_PER_HECTARE = 3500; 
    private static final double WATER_PER_HECTARE = 15000000; 
    private static final double TRANSPORT_COST_PER_KG = 3.5; 
    
    public Rice(double landArea) {
        super("Rice", "Monsoon", landArea);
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
        return "Tractor/Truck";
    }
}