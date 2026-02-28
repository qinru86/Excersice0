class Backpack {
    String id;
    String color;
    int capacityLiters;
    String material;
    double weightKg;
    int pocketCount;
    boolean hasLaptopSleeve;
    boolean isWaterResistant;

    public Backpack(String id, String color, int capacityLiters, String material, double weightKg, int pocketCount,
                    boolean hasLaptopSleeve, boolean isWaterResistant) {
        this.id = id;
        this.color = color;
        this.capacityLiters = capacityLiters;
        this.material = material;
        this.weightKg = weightKg;
        this.pocketCount = pocketCount;
        this.hasLaptopSleeve = hasLaptopSleeve;
        this.isWaterResistant = isWaterResistant;
        System.out.println("Created Backpack instance: " + id);
    }

    public void addItem(String item) { System.out.println(id + ": Added item -> " + item); }
    public void removeItem(String item) { System.out.println(id + ": Removed item -> " + item); }
    public void zipUp() { System.out.println(id + ": Zipped up."); }
}