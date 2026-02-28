public class Main {
    public static void main(String[] args) {

        // 1) Car (3)
        Car car1 = new Car("Car-1", "Toyota", "Camry", 2020, "Gray", 50000, "Hybrid", true);
        Car car2 = new Car("Car-2", "Honda", "Civic", 2018, "White", 72000, "Gas", false);
        Car car3 = new Car("Car-3", "Tesla", "Model 3", 2022, "Black", 21000, "Electric", true);

        // 2) Laptop (3)
        Laptop laptop1 = new Laptop("Laptop-1", "Apple", "MacBook Pro", 16, 512, "macOS", 1.6, true);
        Laptop laptop2 = new Laptop("Laptop-2", "Dell", "XPS", 32, 1024, "Windows", 1.8, true);
        Laptop laptop3 = new Laptop("Laptop-3", "Lenovo", "ThinkPad", 16, 256, "Windows", 1.9, false);

        // 3) Mug (3)
        Mug mug1 = new Mug("Mug-1", "Ceramic", 350, "White", true, false, 45, "Coffee");
        Mug mug2 = new Mug("Mug-2", "Steel", 500, "Silver", true, true, 60, "Tea");
        Mug mug3 = new Mug("Mug-3", "Glass", 300, "Clear", false, false, 30, "Water");

        // 4) Book (3)
        Book book1 = new Book("Book-1", "Clean Code", "Robert C. Martin", 464, "English", "Programming", 2008, true);
        Book book2 = new Book("Book-2", "The Hobbit", "J.R.R. Tolkien", 310, "English", "Fantasy", 1937, false);
        Book book3 = new Book("Book-3", "Sapiens", "Yuval Noah Harari", 498, "English", "History", 2011, true);

        // 5) Backpack (3)
        Backpack bag1 = new Backpack("Bag-1", "Black", 25, "Nylon", 1.1, 6, true, true);
        Backpack bag2 = new Backpack("Bag-2", "Blue", 18, "Polyester", 0.9, 4, false, true);
        Backpack bag3 = new Backpack("Bag-3", "Gray", 30, "Canvas", 1.3, 8, true, false);

        // 6) DeskLamp (3)
        DeskLamp lamp1 = new DeskLamp("Lamp-1", "LED", 3, true, 6500, "Black", 12.5, true);
        DeskLamp lamp2 = new DeskLamp("Lamp-2", "Halogen", 1, false, 3000, "White", 9.0, false);
        DeskLamp lamp3 = new DeskLamp("Lamp-3", "LED", 5, true, 4000, "Silver", 15.0, true);

        // 7) Cat (3)
        Cat cat1 = new Cat("Cat-1", "Mochi", "British Shorthair", 2, "Gray", 4.8, true, "Fish");
        Cat cat2 = new Cat("Cat-2", "Luna", "Siamese", 1, "Cream", 3.9, false, "Chicken");
        Cat cat3 = new Cat("Cat-3", "Tiger", "Tabby", 3, "Brown", 5.2, true, "Tuna");

        // 8) Bicycle (3)
        Bicycle bike1 = new Bicycle("Bike-1", "Giant", "Road", 18, "Black", 9.2, true, 700);
        Bicycle bike2 = new Bicycle("Bike-2", "Trek", "Mountain", 21, "Red", 13.5, true, 650);
        Bicycle bike3 = new Bicycle("Bike-3", "Specialized", "Hybrid", 16, "Blue", 11.0, false, 600);

        // 9) Plant (3)
        Plant plant1 = new Plant("Plant-1", "Pothos", "Green", 12, true, 2, "Indirect", "Moist");
        Plant plant2 = new Plant("Plant-2", "Cactus", "Green", 8, false, 14, "Direct", "Dry");
        Plant plant3 = new Plant("Plant-3", "Monstera", "Green", 20, true, 3, "Bright Indirect", "Damp");

        // 10) Smartphone (3) + nested objects
        Smartphone phone1 = new Smartphone("Phone-1", "Apple", "iPhone", 128, 6.1, true, "iOS", 85);
        Smartphone phone2 = new Smartphone("Phone-2", "Samsung", "Galaxy", 256, 6.5, true, "Android", 60);
        Smartphone phone3 = new Smartphone("Phone-3", "Google", "Pixel", 128, 6.3, false, "Android", 40);

        // Optional method calls
        car1.startEngine();
        laptop2.openApp("IDE");
        mug3.fillDrink("Water");
        book1.readPages(10);
        bag1.addItem("Notebook");
        lamp1.turnOn();
        cat1.meow();
        bike2.brake();
        plant3.water();
        phone1.makeCall("123-456-7890");

        // Instantiate nested classes (to clearly prove requirement)
        Smartphone.Camera cam1 = new Smartphone.Camera("Camera-1", 12, true, 1.8, "Wide");
        Smartphone.Battery bat1 = new Smartphone.Battery("Battery-1", 4000, 80, true, "Li-Ion");
        cam1.takePhoto();
        bat1.charge();
    }
}