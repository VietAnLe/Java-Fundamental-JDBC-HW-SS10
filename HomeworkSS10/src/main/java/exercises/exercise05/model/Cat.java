package exercises.exercise05.model;

public class Cat extends Mammal{
    public Cat(boolean hasFur) {
        super(hasFur);
    }

    public Cat(String name, int age, boolean hasFur) {
        super(name, age, hasFur);
    }

    @Override
    public void makeSound() {
        System.out.println("Meow meow");
    }

    public void climbTree(){
        System.out.println("Mimi is climbing a tree ");
    }
}
