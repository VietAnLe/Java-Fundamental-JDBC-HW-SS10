package exercises.exercise04.presentation;

import exercises.exercise04.model.Car;

public class Main {
    public static void main(String[] args) {
        Car car = new Car();

        car.accelerate();
        car.printStatus();

        car.accelerate(30);
        car.printStatus();

        car.accelerate(20, 3);
        car.printStatus();
    }
}
