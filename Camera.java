class Camera {

    static String brand;
    static String model;
    static double price;
    static int megapixel;
    static String lensType;
    static String color;
    static boolean isWifiEnabled;
    static boolean isVideoSupported;
    static int batteryCapacity;
    static double weight;

    public static boolean createCamera(String b, String m, double p, int mp, String lens,String c, boolean wifi, boolean video,int battery, double w) {
        boolean isCameraCreated = false;
        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isMPValid = false;
        boolean isLensValid = false;
        boolean isColorValid = false;
        boolean isWifiValid = false;
        boolean isVideoValid = false;
        boolean isBatteryValid = false;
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

        if (mp > 0) {
            megapixel = mp;
            isMPValid = true;
        } else {
            System.out.println("Megapixel not valid");
        }

        if (lens != null && !lens.isEmpty()) {
            lensType = lens;
            isLensValid = true;
        } else {
            System.out.println("Lens type not valid");
        }

        if (c != null && !c.isEmpty()) {
            color = c;
            isColorValid = true;
        } else {
            System.out.println("Color not valid");
        }

        isWifiEnabled = wifi;
        isWifiValid = true;

        isVideoSupported = video;
        isVideoValid = true;

        if (battery > 0) {
            batteryCapacity = battery;
            isBatteryValid = true;
        } else {
            System.out.println("Battery capacity not valid");
        }

        if (w > 0) {
            weight = w;
            isWeightValid = true;
        } else {
            System.out.println("Weight not valid");
        }

        if (isBrandValid && isModelValid && isPriceValid && isMPValid &&
            isLensValid && isColorValid && isWifiValid && isVideoValid &&
            isBatteryValid && isWeightValid) {

            isCameraCreated = true;
        }

        return isCameraCreated;
    }

    public static void getCameraDetails() {
        System.out.println("Fetching Camera Details...........");
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Price : " + price);
        System.out.println("Megapixel : " + megapixel);
        System.out.println("Lens Type : " + lensType);
        System.out.println("Color : " + color);
        System.out.println("WiFi Enabled : " + isWifiEnabled);
        System.out.println("Video Supported : " + isVideoSupported);
        System.out.println("Battery Capacity : " + batteryCapacity);
        System.out.println("Weight : " + weight);
    }
}