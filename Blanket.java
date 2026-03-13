class Bucket {
    String brand;
    String color;
    int capacity;
    double price;
    String material;
    Bucket() {
        System.out.println("Default constructor invoked");
    }

    Bucket(String brand, String color, int capacity, double price, String material) {
        this.brand = brand;
        this.color = color;
        this.capacity = capacity;
        this.price = price;
        this.material = material;
    }
}