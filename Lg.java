class Lg {
    static String brand;
    static String model;
    static double price;
    static int capacity;           
    static String color;
    static int warrantyYears;
    static boolean isDoubleDoor;
    static boolean hasFreezer;
    static String energyRating;
    static double weight;        
    public static boolean createRefrigerator(String b, String m, double p,int cap, String c, int warranty, boolean doubleDoor, boolean freezer, String rating, double w) {
        boolean isRefrigeratorCreated = false;
        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isCapacityValid = false;
        boolean isColorValid = false;
        boolean isWarrantyValid = false;
        boolean isDoubleDoorValid = false;
        boolean isFreezerValid = false;
        boolean isRatingValid = false;
        boolean isWeightValid = false;
        if (b != null && !b.isEmpty()) {
            brand = b;
            isBrandValid = true;
        } else {
            System.out.println("Brand not valid");
        }

        if (m != null && !m.isEmpty()) {
            model = m;
            isModelValid = true;
        } else {
            System.out.println("Model not valid");
        }

        if (p > 0) {
            price = p;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        if (cap > 0) {
            capacity = cap;
            isCapacityValid = true;
        } else {
            System.out.println("Capacity not valid");
        }

        if (c != null && !c.isEmpty()) {
            color = c;
            isColorValid = true;
        } else {
            System.out.println("Color not valid");
        }

        if (warranty > 0) {
            warrantyYears = warranty;
            isWarrantyValid = true;
        } else {
            System.out.println("Warranty not valid");
        }

        isDoubleDoor = doubleDoor;
        isDoubleDoorValid = true;

        hasFreezer = freezer;
        isFreezerValid = true;

        if (rating != null && !rating.isEmpty()) {
            energyRating = rating;
            isRatingValid = true;
        } else {
            System.out.println("Energy rating not valid");
        }

        if (w > 0) {
            weight = w;
            isWeightValid = true;
        } else {
            System.out.println("Weight not valid");
        }

        if (isBrandValid && isModelValid && isPriceValid &&
            isCapacityValid && isColorValid && isWarrantyValid &&
            isDoubleDoorValid && isFreezerValid &&
            isRatingValid && isWeightValid) {

            isRefrigeratorCreated = true;
        }

        return isRefrigeratorCreated;
    }

    public static void getRefrigeratorDetails() {
        System.out.println("Fetching Refrigerator Details...........");
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Price : " + price);
        System.out.println("Capacity : " + capacity + " Litres");
        System.out.println("Color : " + color);
        System.out.println("Warranty Years : " + warrantyYears);
        System.out.println("Double Door : " + isDoubleDoor);
        System.out.println("Has Freezer : " + hasFreezer);
        System.out.println("Energy Rating : " + energyRating);
        System.out.println("Weight : " + weight + " kg");
    }
}