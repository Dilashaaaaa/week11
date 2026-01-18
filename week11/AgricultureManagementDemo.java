package week11;


// Main class for Smart Agriculture Management System (without arrays)
public class AgricultureManagementDemo {
    public static void main(String[] args) {
        
        Crop rice = new Rice(0.5);
        Crop wheat = new Wheat(0.3);
        Crop maize = new Maize(0.2);
        
        rice.displayCropInfo();
        Transportable riceTransport = (Transportable) rice;
        System.out.println("Transport Method: " + riceTransport.getTransportMethod());
        System.out.println("Transport Cost: NPR " + riceTransport.calculateTransportCost());
        
        wheat.displayCropInfo();
        Transportable wheatTransport = (Transportable) wheat;
        System.out.println("Transport Method: " + wheatTransport.getTransportMethod());
        System.out.println("Transport Cost: NPR " +wheatTransport.calculateTransportCost());
        
        maize.displayCropInfo();
        Transportable maizeTransport = (Transportable) maize;
        System.out.println("Transport Method: " + maizeTransport.getTransportMethod());
        System.out.println("Transport Cost: NPR " + maizeTransport.calculateTransportCost());
        
        double totalLandArea = rice.getLandArea() + wheat.getLandArea() + maize.getLandArea();
        double totalYield = rice.calculateYield() + wheat.calculateYield() + maize.calculateYield();
        double totalWaterRequirement = rice.calculateWaterRequirement() + 
                                       wheat.calculateWaterRequirement() + 
                                       maize.calculateWaterRequirement();
        double totalTransportCost = riceTransport.calculateTransportCost() + 
                                    wheatTransport.calculateTransportCost() + 
                                    maizeTransport.calculateTransportCost();
        
        System.out.println("Total Land Area: " + totalLandArea + " hectares");
        System.out.println("Total Expected Yield: " + totalYield + " kg");
        System.out.println("Total Water Requirement: " + totalWaterRequirement + " liters");
        System.out.println("Total Transport Cost: NPR " + totalTransportCost);
        System.out.println("Average Yield per Hectare: " +  totalYield / totalLandArea + " kg");
    }
}