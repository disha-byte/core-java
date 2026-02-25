class PsFive {
    static String brand;
    static double price;
    static String storage;
    static String color;
    static int numberOfControllers;
    static boolean isDigitalEdition;
    static boolean isVRSupported;
    static String processor;
    static int warrantyYears;
    static double weight;
    public static boolean createPsFive(String b, double p, String s, String c,  int controllers, boolean digital, boolean vr, String proc,int warranty, double w) {
        boolean isPsCreated = false;
        boolean isBrandValid = false;
        boolean isPriceValid = false;
        boolean isStorageValid = false;
        boolean isColorValid = false;
        boolean isControllerValid = false;
        boolean isDigitalValid = false;
        boolean isVRValid = false;
        boolean isProcessorValid = false;
        boolean isWarrantyValid = false;
        boolean isWeightValid = false;
        if (b != null && !b.isEmpty()) {
            brand = b;
            isBrandValid = true;
        } else {
            System.out.println("Brand not valid");
        }

        if (p > 0) {
            price = p;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        if (s != null && !s.isEmpty()) {
            storage = s;
            isStorageValid = true;
        } else {
            System.out.println("Storage not valid");
        }

        if (c != null && !c.isEmpty()) {
            color = c;
            isColorValid = true;
        } else {
            System.out.println("Color not valid");
        }

        if (controllers > 0) {
            numberOfControllers = controllers;
            isControllerValid = true;
        } else {
            System.out.println("Controllers not valid");
        }

        isDigitalEdition = digital;
        isDigitalValid = true;

        isVRSupported = vr;
        isVRValid = true;

        if (proc != null && !proc.isEmpty()) {
            processor = proc;
            isProcessorValid = true;
        } else {
            System.out.println("Processor not valid");
        }

        if (warranty > 0) {
            warrantyYears = warranty;
            isWarrantyValid = true;
        } else {
            System.out.println("Warranty not valid");
        }

        if (w > 0) {
            weight = w;
            isWeightValid = true;
        } else {
            System.out.println("Weight not valid");
        }

        if (isBrandValid && isPriceValid && isStorageValid && isColorValid &&
            isControllerValid && isDigitalValid && isVRValid &&
            isProcessorValid && isWarrantyValid && isWeightValid) {

            isPsCreated = true;
        }

        return isPsCreated;
    }

    public static void getPsFiveDetails() {
        System.out.println("Fetching PS Five Details...........");
        System.out.println("Brand : " + brand);
        System.out.println("Price : " + price);
        System.out.println("Storage : " + storage);
        System.out.println("Color : " + color);
        System.out.println("Controllers : " + numberOfControllers);
        System.out.println("Digital Edition : " + isDigitalEdition);
        System.out.println("VR Supported : " + isVRSupported);
        System.out.println("Processor : " + processor);
        System.out.println("Warranty Years : " + warrantyYears);
        System.out.println("Weight : " + weight);
    }
}