class Bicycle {
    String id;
    String brand;
    String type;
    int gearCount;
    String color;
    double weightKg;
    boolean hasBell;
    int wheelSizeMm;

    public Bicycle(String id, String brand, String type, int gearCount, String color, double weightKg, boolean hasBell, int wheelSizeMm) {
        this.id = id;
        this.brand = brand;
        this.type = type;
        this.gearCount = gearCount;
        this.color = color;
        this.weightKg = weightKg;
        this.hasBell = hasBell;
        this.wheelSizeMm = wheelSizeMm;
        System.out.println("Bicycle created: " + id);
    }

    public void pedal() { System.out.println(id + ": Pedaling..."); }
    public void brake() { System.out.println(id + ": Braking."); }
    public void ringBell() { System.out.println(id + ": Ring ring!"); }
}