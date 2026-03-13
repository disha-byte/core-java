class Jacket {

    String brand;
    String color;
    String size;
    double price;
    String material;

    Jacket() {
        System.out.println("Default constructor invoked");
    }

    Jacket(String brand, String color, String size, double price, String material) {
        this.brand = brand;
        this.color = color;
        this.size = size;
        this.price = price;
        this.material = material;
    }
}