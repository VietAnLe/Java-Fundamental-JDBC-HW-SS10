package exercises.btth.model;

public class Car extends Vehicle{
    private int numberOfSeats;

    public Car(){}

    public Car(String licensePlate, String brand, int numberOfSeats){
        super(licensePlate, brand);
        this.numberOfSeats = numberOfSeats;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    @Override
    public double calculateFee(){
        if(numberOfSeats > 7){
            return 50000.0;
        }else {return 30000.0;}
    }

    public void carSound(){
        System.out.println("Ô tô đang đi qua trạm");
    }
}
