class Smartphone {
    String id;
    String brand;
    String model;
    int storageGB;
    double screenSizeInches;
    boolean has5G;
    String os;
    int batteryPercent;

    public Smartphone(String id, String brand, String model, int storageGB, double screenSizeInches, boolean has5G, String os, int batteryPercent) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.storageGB = storageGB;
        this.screenSizeInches = screenSizeInches;
        this.has5G = has5G;
        this.os = os;
        this.batteryPercent = batteryPercent;
        System.out.println("Created Smartphone instance: " + id);
    }

    public void makeCall(String number) { System.out.println(id + ": Calling " + number); }
    public void sendText(String number, String message) { System.out.println(id + ": Text to " + number + " -> " + message); }
    public void installApp(String appName) { System.out.println(id + ": Installing app -> " + appName); }

    // Nested Class #1
    static class Camera {
        String id;
        int megapixels;
        boolean hasFlash;
        double aperture;
        String lensType;

        public Camera(String id, int megapixels, boolean hasFlash, double aperture, String lensType) {
            this.id = id;
            this.megapixels = megapixels;
            this.hasFlash = hasFlash;
            this.aperture = aperture;
            this.lensType = lensType;
            System.out.println("Created Smartphone.Camera instance: " + id);
        }

        public void takePhoto() { System.out.println(id + ": Taking photo."); }
        public void recordVideo() { System.out.println(id + ": Recording video."); }
        public void toggleFlash() { hasFlash = !hasFlash; System.out.println(id + ": Flash toggled -> " + hasFlash); }
    }

    // Nested Class #2
    static class Battery {
        String id;
        int capacityMah;
        int percent;
        boolean fastChargingSupported;
        String batteryType;

        public Battery(String id, int capacityMah, int percent, boolean fastChargingSupported, String batteryType) {
            this.id = id;
            this.capacityMah = capacityMah;
            this.percent = percent;
            this.fastChargingSupported = fastChargingSupported;
            this.batteryType = batteryType;
            System.out.println("Created Smartphone.Battery instance: " + id);
        }

        public void charge() { System.out.println(id + ": Charging..."); }
        public void drain(int amount) { percent -= amount; System.out.println(id + ": Battery drained, now " + percent + "%"); }
        public void showStatus() { System.out.println(id + ": Battery status -> " + percent + "%"); }
    }
}