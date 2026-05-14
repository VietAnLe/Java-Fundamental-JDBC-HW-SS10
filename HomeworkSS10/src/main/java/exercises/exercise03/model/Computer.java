package exercises.exercise03.model;

public class Computer {

    public double calculatePrice(double basePrice) {
        System.out.println("Công thức: Giá gốc");
        return basePrice;
    }

    public double calculatePrice(double basePrice, double tax) {
        System.out.println("Công thức: Giá gốc + Thuế (VAT)");
        return basePrice + (basePrice * tax);
    }

    public double calculatePrice(double basePrice, double tax, double discount) {
        System.out.println("Công thức: Giá gốc + Thuế (VAT) - Giảm giá");
        return basePrice + (basePrice * tax) - (basePrice * discount);
    }
}
