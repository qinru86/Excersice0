class Mug {
    String id;
    String material;
    int capacityML;
    String color;
    boolean hasHandle;
    boolean isInsulated;
    int temperatureC;
    String currentDrink;

    public Mug(String id, String material, int capacityML, String color, boolean hasHandle, boolean isInsulated, int temperatureC, String currentDrink) {
        this.id = id;
        this.material = material;
        this.capacityML = capacityML;
        this.color = color;
        this.hasHandle = hasHandle;
        this.isInsulated = isInsulated;
        this.temperatureC = temperatureC;
        this.currentDrink = currentDrink;
        System.out.println("Created Mug instance: " + id);
    }

    public void fillDrink(String drink) { this.currentDrink = drink; System.out.println(id + ": Filled with " + drink); }
    public void sip() { System.out.println(id + ": Sip..."); }
    public void wash() { System.out.println(id + ": Washing mug."); }
}