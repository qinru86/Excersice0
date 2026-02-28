class Laptop {
    String id;
    String brand;
    String model;
    int ramGB;
    int storageGB;
    String os;
    double weightKg;
    boolean hasWebcam;

    public Laptop(String id, String brand, String model, int ramGB, int storageGB, String os, double weightKg, boolean hasWebcam) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.ramGB = ramGB;
        this.storageGB = storageGB;
        this.os = os;
        this.weightKg = weightKg;
        this.hasWebcam = hasWebcam;
        System.out.println("Created Laptop instance: " + id);
    }

    public void powerOn() { System.out.println(id + ": Powering on."); }
    public void openApp(String appName) { System.out.println(id + ": Opening app -> " + appName); }
    public void shutDown() { System.out.println(id + ": Shutting down."); }
}