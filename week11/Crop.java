package week11;



public abstract class Crop {
    protected String cropName;
    protected String season;
    protected double landArea; 
    
    
    public Crop(String cropName, String season, double landArea) {
        this.cropName = cropName;
        this.season = season;
        this.landArea = landArea;
    }
    

    public abstract double calculateYield(); 
    public abstract double calculateWaterRequirement(); 
    
    public void displayCropInfo() {
        System.out.println("Crop Name: " + cropName);
        System.out.println("Season: " + season);
        System.out.println("Land Area: " + landArea + " hectares");
        System.out.println("Expected Yield: " + calculateYield() + " kg");
        System.out.println("Water Requirement: " +  calculateWaterRequirement() + " liters");
    
    }
    
    
    public String getCropName() {
        return cropName;
    }
    
    public String getSeason() {
        return season;
    }
    
    public double getLandArea() {
        return landArea;
    }

    public void setCropName(String cropName) {
        if (cropName != null ) {
            this.cropName = cropName;
        } else {
            System.out.println("Error: Crop name cannot be empty");
        }
    }
    
    public void setSeason(String season) {
        if (season != null) {
            this.season = season;
        } else {
            System.out.println("Error: Season cannot be empty");
        }
    }
    
    public void setLandArea(double landArea) {
        if (landArea > 0) {
            this.landArea = landArea;
        } else {
            System.out.println("Error: Land area must be positive");
        }
    }
}