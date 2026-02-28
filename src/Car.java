class Car {
    String id;
    String brand;
    String model;
    int year;
    String color;
    int mileage;
    String fuelType;
    boolean hasSunroof;

    public Car(String id, String brand, String model, int year, String color, int mileage, String fuelType, boolean hasSunroof) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.mileage = mileage;
        this.fuelType = fuelType;
        this.hasSunroof = hasSunroof;
        System.out.println("Created Car instance: " + id);
    }

    public void startEngine() { System.out.println(id + ": Engine started."); }
    public void drive(int miles) { System.out.println(id + ": Driving " + miles + " miles."); }
    public void honk() { System.out.println(id + ": Honk honk!"); }
}