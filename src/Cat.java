class Cat {
    String id;
    String name;
    String breed;
    int ageYears;
    String color;
    double weightKg;
    boolean isVaccinated;
    String favoriteFood;

    public Cat(String id, String name, String breed, int ageYears, String color, double weightKg, boolean isVaccinated, String favoriteFood) {
        this.id = id;
        this.name = name;
        this.breed = breed;
        this.ageYears = ageYears;
        this.color = color;
        this.weightKg = weightKg;
        this.isVaccinated = isVaccinated;
        this.favoriteFood = favoriteFood;
        System.out.println("Created Cat instance: " + id + " (" + name + ")");
    }

    public void meow() { System.out.println(id + ": Meow!"); }
    public void eat(String food) { System.out.println(id + ": Eating " + food); }
    public void sleep() { System.out.println(id + ": Sleeping..."); }
}