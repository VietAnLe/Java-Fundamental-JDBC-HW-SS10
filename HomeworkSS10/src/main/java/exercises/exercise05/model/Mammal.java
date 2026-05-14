package exercises.exercise05.model;

public class Mammal extends Animal{
    private boolean hasFur ;

    public Mammal(boolean hasFur) {
    }

    public Mammal(String name, int age, boolean hasFur) {
        super(name, age);
        this.hasFur = hasFur;
    }

    public boolean isHasFur() {
        return hasFur;
    }

    public void setHasFur(boolean hasFur) {
        this.hasFur = hasFur;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        if (hasFur) {
            System.out.println("Động vật có lông");
        }else {
            System.out.println("Động vật không có lông");
        }
    }
}
