package exercises.exercise05.presentation;

import exercises.exercise05.model.Cat;
import exercises.exercise05.model.Dog;
import exercises.exercise05.model.Elephant;
import exercises.exercise05.model.Mammal;
import exercises.exercise05.model.Animal;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Mammal[] mammals = new Mammal[3];
        mammals[0] = new Dog("Buddy",5 ,true);
        mammals[1] = new Cat("Mimi",3 ,true);
        mammals[2] = new Elephant("Voi",10,false);
        do {
            System.out.println("""
                    =======================MENU=================
                    1. Tạo đối tượng và hiển thị thông tin
                    2. Gọi makeSound của từng con vật
                    3. Gọi eat() và eat(String)
                    4. Kiểm tra đa hình runtime (makeSound())
                    5. Gọi phương thức đặc trưng của từng loài
                    6. Thoát
                    Nhập lựa chọn của bạn : 
                    """);
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice){
                case 1 : {
                    if(mammals.length == 0){
                        System.out.println("Danh sách trống !");
                        break;
                    }
                    System.out.println("Danh sách động vật :");
                    for (Mammal mammal : mammals) {
                        mammal.showInfo();
                    }
                    break;
                }
                case 2 : {
                    for (Mammal mammal : mammals) {
                        mammal.makeSound();
                    }
                    break;
                }
                case 3 : {
                    for (Mammal mammal : mammals) {
                        mammal.eat();
                        mammal.eat("grass");
                    }
                    break;
                }
                case 4 : {
                    Animal[] animals = mammals;
                    System.out.println("Kiểm tra đa hình runtime qua tham chiếu Animal:");
                    for (Animal animal : animals) {
                        animal.makeSound();
                    }
                    break;
                }
                case 5 : {
                    for (Mammal mammal : mammals) {
                        if (mammal instanceof Dog dog) {
                            dog.fetchBall();
                        } else if (mammal instanceof Cat cat) {
                            cat.climbTree();
                        } else if (mammal instanceof Elephant elephant) {
                            elephant.sprayWater();
                        }
                    }
                    break;
                }
                case 6 : {
                    System.out.println("Tạm biệt !!!");
                    System.exit(0);
                }
                default: {
                    System.out.println("Lựa chọn không đúng ");
                    break;
                }
            }
        }while(true);
    }
}