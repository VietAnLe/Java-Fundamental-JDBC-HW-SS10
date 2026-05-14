package exercises.btth.model;

public class Motorbike extends Vehicle{
    private int cylinderCapacity;

    public Motorbike(){}

    public Motorbike(String licensePlate, String brand, int cylinderCapacity){
        super(licensePlate, brand);
        this.cylinderCapacity = cylinderCapacity;
    }

    public int getCylinderCapacity() {
        return cylinderCapacity;
    }

    public void setCylinderCapacity(int cylinderCapacity) {
        this.cylinderCapacity = cylinderCapacity;
    }

    @Override
    public double calculateFee(){
        if(cylinderCapacity > 150){
            return 10000.0;
        }else {return 5000.0;}
    }

    public void bikeSound(){
        System.out.println("Groom groom...");
    }
}
