class Girias {
    static String brand;
    static String model;
    static double price;
    static int capacity; 
    static String type; 
    static String color;
    static int warrantyYears;
    static boolean isFullyAutomatic;
    static int spinSpeed;
    static String energyRating;
    public static boolean createWashingMachine(String b, String m, double p,int cap, String t, String c,int warranty, boolean automatic,int speed, String rating) {
        boolean isWashingMachineCreated = false;
        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isCapacityValid = false;
        boolean isTypeValid = false;
        boolean isColorValid = false;
        boolean isWarrantyValid = false;
        boolean isAutomaticValid = false;
        boolean isSpinSpeedValid = false;
        boolean isRatingValid = false;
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

        if (t != null && !t.isEmpty()) {
            type = t;
            isTypeValid = true;
        } else {
            System.out.println("Type not valid");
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

        isFullyAutomatic = automatic;
        isAutomaticValid = true;

        if (speed > 0) {
            spinSpeed = speed;
            isSpinSpeedValid = true;
        } else {
            System.out.println("Spin speed not valid");
        }

        if (rating != null && !rating.isEmpty()) {
            energyRating = rating;
            isRatingValid = true;
        } else {
            System.out.println("Energy rating not valid");
        }

        if (isBrandValid && isModelValid && isPriceValid &&
            isCapacityValid && isTypeValid && isColorValid &&
            isWarrantyValid && isAutomaticValid &&
            isSpinSpeedValid && isRatingValid) {

            isWashingMachineCreated = true;
        }

        return isWashingMachineCreated;
    }

    public static void getWashingMachineDetails() {
        System.out.println("Fetching Washing Machine Details...........");
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Price : " + price);
        System.out.println("Capacity : " + capacity + " kg");
        System.out.println("Type : " + type);
        System.out.println("Color : " + color);
        System.out.println("Warranty Years : " + warrantyYears);
        System.out.println("Fully Automatic : " + isFullyAutomatic);
        System.out.println("Spin Speed : " + spinSpeed + " RPM");
        System.out.println("Energy Rating : " + energyRating);
    }
}