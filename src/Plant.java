class Plant {
    String id;
    String species;
    String color;
    double heightCm;
    boolean isIndoor;
    int wateringIntervalDays;
    String lightRequirement;
    String soilMoistureLevel;

    public Plant(String id, String species, String color, double heightCm, boolean isIndoor, int wateringIntervalDays,
                 String lightRequirement, String soilMoistureLevel) {
        this.id = id;
        this.species = species;
        this.color = color;
        this.heightCm = heightCm;
        this.isIndoor = isIndoor;
        this.wateringIntervalDays = wateringIntervalDays;
        this.lightRequirement = lightRequirement;
        this.soilMoistureLevel = soilMoistureLevel;
        System.out.println("Created Plant instance: " + id);
    }

    public void water() { System.out.println(id + ": Watering plant."); }
    public void fertilize() { System.out.println(id + ": Fertilizing plant."); }
    public void moveTo(String location) { System.out.println(id + ": Moving plant to " + location); }
}