class Forever24 {

    static String brand;
    static String clothType;
    static String size;
    static String color;
    static double price;
    static String material;
    static String gender;
    static String pattern;
    static boolean isAvailable;
    static int stockQuantity;
    static double discount;
    static String countryOfOrigin;

    public static boolean createCloth(String b, String type, String s, String c, double p, String m, String g, String pat, boolean available, int stock, double disc, String country) {

        boolean isClothCreated = false;

        boolean isBrandValid = false;
        boolean isTypeValid = false;
        boolean isSizeValid = false;
        boolean isColorValid = false;
        boolean isPriceValid = false;
        boolean isMaterialValid = false;
        boolean isGenderValid = false;
        boolean isPatternValid = false;
        boolean isAvailableValid = false;
        boolean isStockValid = false;
        boolean isDiscountValid = false;
        boolean isCountryValid = false;

        if (b != null && !b.isEmpty()) {
            brand = b;
            isBrandValid = true;
        } else {
            System.out.println("Brand not valid");
        }

        if (type != null && !type.isEmpty()) {
            clothType = type;
            isTypeValid = true;
        } else {
            System.out.println("Cloth type not valid");
        }

        if (s != null && !s.isEmpty()) {
            size = s;
            isSizeValid = true;
        } else {
            System.out.println("Size not valid");
        }

        if (c != null && !c.isEmpty()) {
            color = c;
            isColorValid = true;
        } else {
            System.out.println("Color not valid");
        }

        if (p > 0) {
            price = p;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        if (m != null && !m.isEmpty()) {
            material = m;
            isMaterialValid = true;
        } else {
            System.out.println("Material not valid");
        }

        if (g != null && !g.isEmpty()) {
            gender = g;
            isGenderValid = true;
        } else {
            System.out.println("Gender not valid");
        }

        if (pat != null && !pat.isEmpty()) {
            pattern = pat;
            isPatternValid = true;
        } else {
            System.out.println("Pattern not valid");
        }

        isAvailable = available;
        isAvailableValid = true;

        if (stock >= 0) {
            stockQuantity = stock;
            isStockValid = true;
        } else {
            System.out.println("Stock not valid");
        }

        if (disc >= 0) {
            discount = disc;
            isDiscountValid = true;
        } else {
            System.out.println("Discount not valid");
        }

        if (country != null && !country.isEmpty()) {
            countryOfOrigin = country;
            isCountryValid = true;
        } else {
            System.out.println("Country not valid");
        }

        if (isBrandValid && isTypeValid && isSizeValid &&
            isColorValid && isPriceValid && isMaterialValid &&
            isGenderValid && isPatternValid && isAvailableValid &&
            isStockValid && isDiscountValid && isCountryValid) {

            isClothCreated = true;
        }

        return isClothCreated;
    }

    public static void getCloth() {
        System.out.println("Fetching Cloth Details...........");
        System.out.println("Brand : " + brand);
        System.out.println("Cloth Type : " + clothType);
        System.out.println("Size : " + size);
        System.out.println("Color : " + color);
        System.out.println("Price : " + price);
        System.out.println("Material : " + material);
        System.out.println("Gender : " + gender);
        System.out.println("Pattern : " + pattern);
        System.out.println("Available : " + isAvailable);
        System.out.println("Stock Quantity : " + stockQuantity);
        System.out.println("Discount : " + discount + "%");
        System.out.println("Country of Origin : " + countryOfOrigin);
    }
}