package exercises.exercise05.model;

public class Elephant extends Mammal{
    public Elephant(boolean hasFur) {
        super(hasFur);
    }

    public Elephant(String name, int age, boolean hasFur) {
        super(name, age, hasFur);
    }

    @Override
    public void makeSound() {
        System.out.println("Pawooooooo");
    }

    public void sprayWater(){
        System.out.println("Dumbo is spray watter");
    }
}
