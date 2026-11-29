abstract class Vehicle {
    String helmet;
    int year;

    Vehicle(String helmet) {
        this.helmet = helmet;
    }

    Vehicle(String helmet, int year) {
        this.helmet = helmet;
        this.year = year;
    }

    abstract void getData();
    abstract void putData();
}

class TwoWheeler extends Vehicle {
    String brand, engineType, color;
    double cost;

    TwoWheeler(String helmet, int year) {
        super(helmet, year);
    }

    TwoWheeler(String helmet, int year, String brand,
               double cost, String engineType, String color) {
        super(helmet, year);
        this.brand = brand;
        this.cost = cost;
        this.engineType = engineType;
        this.color = color;
    }

    void getData() {
        System.out.println("Helmet: " + helmet);
        System.out.println("Year: " + year);
    }

    void putData() {
        System.out.println("Brand: " + brand);
        System.out.println("Cost: " + cost);
        System.out.println("Engine Type: " + engineType);
        System.out.println("Color: " + color);
    }
}

final class FourWheeler extends Vehicle {

    FourWheeler(String helmet) {
        super(helmet);
    }

    FourWheeler(String helmet, int year) {
        super(helmet, year);
    }

    void getData() {
        System.out.println("Helmet: " + helmet);
        System.out.println("Year: " + year);
    }

    void putData() {
        System.out.println("FourWheeler details");
    }
}

class MyTwoWheeler extends TwoWheeler {
    String ownerName;

    MyTwoWheeler(String helmet, int year, String brand,
                 double cost, String engineType, String color,
                 String ownerName) {

        super(helmet, year, brand, cost, engineType, color);
        this.ownerName = ownerName;
    }

    void displayOwner() {
        System.out.println("Owner Name: " + ownerName);
    }
}

class VehicleDemo {
    public static void main(String[] args) {

        MyTwoWheeler m = new MyTwoWheeler(
            "ISI", 2025, "Honda", 85000,
            "4 stroke", "Black", "Rahul"
        );

        System.out.println("--- My Two Wheeler ---");
        m.getData();
        m.putData();
        m.displayOwner();

        FourWheeler f = new FourWheeler("Not Applicable", 2024);

        System.out.println("\n--- Four Wheeler ---");
        f.getData();
        f.putData();
    }
}