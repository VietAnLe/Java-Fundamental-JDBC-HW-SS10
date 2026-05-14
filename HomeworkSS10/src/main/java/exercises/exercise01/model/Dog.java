package exercises.exercise01.model;

public class Dog extends Animal{

    public Dog(String name){
        this.name = name;
    }

    public void makeSound(){
        System.out.println("name : " + super.name);
    }
}
