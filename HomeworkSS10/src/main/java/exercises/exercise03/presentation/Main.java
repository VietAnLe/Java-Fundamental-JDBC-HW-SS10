package exercises.exercise03.presentation;

import exercises.exercise03.model.Computer;

public class Main {
    public static void main(String[] args) {
        Computer computer = new Computer();

        double basePrice = 20_000_000;
        double tax       = 0.10;
        double discount  = 0.05;

        System.out.println("=== Tính giá máy tính ===");

        System.out.println("\n[1] Chỉ giá gốc:");
        double p1 = computer.calculatePrice(basePrice);
        System.out.printf("Kết quả: %.0f VND%n", p1);

        System.out.println("\n[2] Giá gốc + thuế:");
        double p2 = computer.calculatePrice(basePrice, tax);
        System.out.printf("Kết quả: %.0f VND%n", p2);

        System.out.println("\n[3] Giá gốc + thuế + giảm giá:");
        double p3 = computer.calculatePrice(basePrice, tax, discount);
        System.out.printf("Kết quả: %.0f VND%n", p3);
    }
}