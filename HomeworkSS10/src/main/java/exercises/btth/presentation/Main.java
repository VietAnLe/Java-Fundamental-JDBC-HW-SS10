package exercises.btth.presentation;

import exercises.btth.model.Vehicle;
import exercises.btth.model.Car;
import exercises.btth.model.Motorbike;

public class Main {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[3];
        vehicles[0] = new Motorbike("29E2-437.24", "Honda", 110);
        vehicles[1] = new Motorbike("29A4-456.78", "Honda", 175);
        vehicles[2] = new Car("80A-123.45", "Honda", 4);

        for (int i = 0; i < 3; i++){
            if(vehicles[i] instanceof Motorbike){
                System.out.printf("Biển số xe: %s đi qua trạm mất %.2f VNĐ\n", vehicles[i].getLicensePlate(), vehicles[i].calculateFee());
                ((Motorbike) vehicles[i]).bikeSound();
            }else if(vehicles[i] instanceof Car){
                System.out.printf("Biển số xe : %s đi qua trạm mất %.2f VNĐ\n" , vehicles[i].getLicensePlate(),vehicles[i].calculateFee());
                ((Car) vehicles[i]).carSound();
            }
        }
    }
}
