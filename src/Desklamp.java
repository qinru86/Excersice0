class DeskLamp {
    String id;
    String bulbType;
    int brightnessLevel;
    boolean isDimmable;
    int colorTemperatureK;
    String color;
    double heightCm;
    boolean isOn;

    public DeskLamp(String id, String bulbType, int brightnessLevel, boolean isDimmable, int colorTemperatureK,
                    String color, double heightCm, boolean isOn) {
        this.id = id;
        this.bulbType = bulbType;
        this.brightnessLevel = brightnessLevel;
        this.isDimmable = isDimmable;
        this.colorTemperatureK = colorTemperatureK;
        this.color = color;
        this.heightCm = heightCm;
        this.isOn = isOn;
        System.out.println("Created DeskLamp instance: " + id);
    }

    public void turnOn() { isOn = true; System.out.println(id + ": Lamp turned on."); }
    public void turnOff() { isOn = false; System.out.println(id + ": Lamp turned off."); }
    public void setBrightness(int level) { brightnessLevel = level; System.out.println(id + ": Brightness set to " + level); }
}