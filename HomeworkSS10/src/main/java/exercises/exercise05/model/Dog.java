package exercises.exercise05.model;

public class Dog extends Mammal{
    public Dog(boolean hasFur) {
        super(hasFur);
    }

    public Dog(String name, int age, boolean hasFur) {
        super(name, age, hasFur);
    }

    @Override
    public void makeSound() {
        System.out.println("Woof woof");
    }

    public void fetchBall(){
        System.out.println("Buddy is fetching the ball");
    }
}
