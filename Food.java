class Food {
    static String name;
    static String type; 
    static double price;
    static int quantity; 
    static double rating;
    public static boolean createFood(String n, String t, double p, int q, double r) {
        boolean isFoodCreated = false;
        boolean isNameValid = false;
        boolean isTypeValid = false;
        boolean isPriceValid = false;
        boolean isQuantityValid = false;
        boolean isRatingValid = false;
        if (n != null && !n.isEmpty()) {
            name = n;
            isNameValid = true;
        } else {
            System.out.println("Food name not valid");
        }

        if (t != null && !t.isEmpty()) {
            type = t;
            isTypeValid = true;
        } else {
            System.out.println("Food type not valid");
        }

        if (p > 0) {
            price = p;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        if (q > 0) {
            quantity = q;
            isQuantityValid = true;
        } else {
            System.out.println("Quantity not valid");
        }

        if (r >= 0 && r <= 5) {
            rating = r;
            isRatingValid = true;
        } else {
            System.out.println("Rating not valid");
        }

        if (isNameValid && isTypeValid && isPriceValid &&
            isQuantityValid && isRatingValid) {

            isFoodCreated = true;
        }

        return isFoodCreated;
    }

    public static void getFoodDetails() {
        System.out.println("Fetching Food Details...........");
        System.out.println("Name : " + name);
        System.out.println("Type : " + type);
        System.out.println("Price : " + price);
        System.out.println("Quantity : " + quantity + " grams");
        System.out.println("Rating : " + rating);
    }
}