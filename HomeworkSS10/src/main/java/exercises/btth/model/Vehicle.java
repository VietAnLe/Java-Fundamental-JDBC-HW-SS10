package exercises.btth.model;

public class Vehicle {
    private String licensePlate;
    private String brand;

    public Vehicle(){};

    public Vehicle(String licensePlate, String brand){
        this.licensePlate = licensePlate;
        this.brand = brand;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double calculateFee(){
        return 0.0;
    }
}
