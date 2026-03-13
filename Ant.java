class Pocket {

    String type;
    String color;
    double size;

    // Default Constructor
    Pocket() {
        System.out.println("Default constructor invoked");
    }

    // Parameterized Constructor
    Pocket(String type, String color, double size) {
        this.type = type;
        this.color = color;
        this.size = size;
    }
}