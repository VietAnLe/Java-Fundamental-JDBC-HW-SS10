package exercises.exercise05.model;

public class Animal {
    private String name;
    private int age ;

    public Animal() {
    }

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void showInfo(){
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
    }

    public void makeSound(){
        System.out.println("Make sound");
    }

    public void eat(){}

    public void eat(String food){
        System.out.println("Động vật ăn : " + food);
    }
}