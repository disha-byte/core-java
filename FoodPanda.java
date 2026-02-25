class FoodPanda{

    public static double search(String foodName) {

        double price = 0;

        if (foodName == "Fish Fry") {
            price = 196;
            return price;
        }
        else if (foodName == "Fish Curry") {
            price = 186;
            return price;
        }
        else if (foodName == "Fish Masala") {
            price = 206;
            return price;
        }
        else if (foodName == "Fish Tikka") {
            price = 226;
            return price;
        }
        else if (foodName == "Fish 65") {
            price = 216;
            return price;
        }
        else if (foodName == "Fish Manchurian") {
            price = 236;
            return price;
        }
        else if (foodName == "Fish Biryani") {
            price = 246;
            return price;
        }
        else if (foodName == "Prawn Fry") {
            price = 266;
            return price;
        }
        else if (foodName == "Prawn Curry") {
            price = 256;
            return price;
        }
        else if (foodName == "Prawn Masala") {
            price = 276;
            return price;
        }
        else if (foodName == "Prawn Biryani") {
            price = 286;
            return price;
        }
        else if (foodName == "Prawn 65") {
            price = 266;
            return price;
        }
        else if (foodName == "Prawn Tikka") {
            price = 296;
            return price;
        }
        else if (foodName == "Crab Masala") {
            price = 306;
            return price;
        }
        else if (foodName == "Crab Curry") {
            price = 296;
            return price;
        }
        else if (foodName == "Crab Fry") {
            price = 316;
            return price;
        }
        else if (foodName == "Lobster Butter Garlic") {
            price = 356;
            return price;
        }
        else if (foodName == "Lobster Masala") {
            price = 346;
            return price;
        }
        else if (foodName == "Squid Fry") {
            price = 276;
            return price;
        }
        else if (foodName == "Squid Masala") {
            price = 286;
            return price;
        }
        else if (foodName == "Calamari Rings") {
            price = 296;
            return price;
        }
        else if (foodName == "Octopus Fry") {
            price = 326;
            return price;
        }
        else if (foodName == "Octopus Masala") {
            price = 336;
            return price;
        }
        else if (foodName == "Seafood Platter") {
            price = 396;
            return price;
        }
        else if (foodName == "Grilled Fish") {
            price = 226;
            return price;
        }
        else if (foodName == "Tandoori Fish") {
            price = 236;
            return price;
        }
        else if (foodName == "Fish Pulusu") {
            price = 216;
            return price;
        }
        else if (foodName == "Prawn Pulusu") {
            price = 266;
            return price;
        }
        else if (foodName == "Crab Pulusu") {
            price = 306;
            return price;
        }
        else if (foodName == "Fish Molee") {
            price = 246;
            return price;
        }
        else if (foodName == "Malabar Fish Curry") {
            price = 256;
            return price;
        }
        else if (foodName == "Goan Fish Curry") {
            price = 266;
            return price;
        }
        else if (foodName == "Fish Cutlet") {
            price = 176;
            return price;
        }
        else if (foodName == "Prawn Cutlet") {
            price = 206;
            return price;
        }
        else if (foodName == "Fish Pakora") {
            price = 186;
            return price;
        }
        else if (foodName == "Prawn Pakora") {
            price = 216;
            return price;
        }
        else if (foodName == "Fish Soup") {
            price = 166;
            return price;
        }
        else if (foodName == "Seafood Soup") {
            price = 196;
            return price;
        }
        else if (foodName == "Fish Noodles") {
            price = 226;
            return price;
        }
        else if (foodName == "Prawn Noodles") {
            price = 246;
            return price;
        }
        else if (foodName == "Fish Fried Rice") {
            price = 236;
            return price;
        }
        else if (foodName == "Prawn Fried Rice") {
            price = 256;
            return price;
        }
        else if (foodName == "Crab Fried Rice") {
            price = 276;
            return price;
        }
        else if (foodName == "Garlic Butter Prawns") {
            price = 296;
            return price;
        }
        else if (foodName == "Chilli Prawns") {
            price = 286;
            return price;
        }
        else if (foodName == "Fish Kebab") {
            price = 226;
            return price;
        }
        else if (foodName == "Prawn Kebab") {
            price = 266;
            return price;
        }
        else if (foodName == "Fish Thali") {
            price = 246;
            return price;
        }
        else if (foodName == "Prawn Thali") {
            price = 276;
            return price;
        }
        else if (foodName == "Crab Thali") {
            price = 306;
            return price;
        }
        else if (foodName == "Dry Fish Fry") {
            price = 196;
            return price;
        }
        else if (foodName == "Anchovy Fry") {
            price = 186;
            return price;
        }
        else if (foodName == "Mackerel Fry") {
            price = 206;
            return price;
        }
        else if (foodName == "Sardine Fry") {
            price = 176;
            return price;
        }
        else {
            System.out.println("Food not found");
        }

        return price;
    }
	public static double search(String foodName, int quantity ) {

        double price = 0 ;

        if (foodName == "Fish Fry") {
            price = 196 * quantity;
            return price;
        }
        else if (foodName == "Fish Curry") {
            price = 186 * quantity;
            return price;
        }
        else if (foodName == "Fish Masala") {
            price = 206 * quantity;
            return price;
        }
        else if (foodName == "Fish Tikka") {
            price = 226 * quantity;
            return price;
        }
        else if (foodName == "Fish 65") {
            price = 216 * quantity;
            return price;
        }
        else if (foodName == "Fish Manchurian") {
            price = 236 * quantity;
            return price;
        }
        else if (foodName == "Fish Biryani") {
            price = 246 * quantity;
            return price;
        }
        else if (foodName == "Prawn Fry") {
            price = 266 * quantity;
            return price;
        }
        else if (foodName == "Prawn Curry") {
            price = 256 * quantity;
            return price;
        }
        else if (foodName == "Prawn Masala") {
            price = 276 * quantity;
            return price;
        }
        else if (foodName == "Prawn Biryani") {
            price = 286 * quantity;
            return price;
        }
        else if (foodName == "Prawn 65") {
            price = 266 * quantity;
            return price;
        }
        else if (foodName == "Prawn Tikka") {
            price = 296 * quantity;
            return price;
        }
        else if (foodName == "Crab Masala") {
            price = 306 * quantity;
            return price;
        }
        else if (foodName == "Crab Curry") {
            price = 296 * quantity;
            return price;
        }
        else if (foodName == "Crab Fry") {
            price = 316 * quantity;
            return price;
        }
        else if (foodName == "Lobster Butter Garlic") {
            price = 356 * quantity;
            return price;
        }
        else if (foodName == "Lobster Masala") {
            price = 346 * quantity;
            return price;
        }
        else if (foodName == "Squid Fry") {
            price = 276 * quantity;
            return price;
        }
        else if (foodName == "Squid Masala") {
            price = 286 * quantity;
            return price;
        }
        else if (foodName == "Calamari Rings") {
            price = 296 * quantity;
            return price;
        }
        else if (foodName == "Octopus Fry") {
            price = 326 * quantity;
            return price;
        }
        else if (foodName == "Octopus Masala") {
            price = 336 * quantity;
            return price;
        }
        else if (foodName == "Seafood Platter") {
            price = 396 * quantity;
            return price;
        }
        else if (foodName == "Grilled Fish") {
            price = 226 * quantity;
            return price;
        }
        else if (foodName == "Tandoori Fish") {
            price = 236 * quantity;
            return price;
        }
        else if (foodName == "Fish Pulusu") {
            price = 216 * quantity;
            return price;
        }
        else if (foodName == "Prawn Pulusu") {
            price = 266 * quantity;
            return price;
        }
        else if (foodName == "Crab Pulusu") {
            price = 306 * quantity;
            return price;
        }
        else if (foodName == "Fish Molee") {
            price = 246 * quantity;
            return price;
        }
        else if (foodName == "Malabar Fish Curry") {
            price = 256 * quantity;
            return price;
        }
        else if (foodName == "Goan Fish Curry") {
            price = 266 * quantity;
            return price;
        }
        else if (foodName == "Fish Cutlet") {
            price = 176 * quantity;
            return price;
        }
        else if (foodName == "Prawn Cutlet") {
            price = 206 * quantity;
            return price;
        }
        else if (foodName == "Fish Pakora") {
            price = 186 * quantity;
            return price;
        }
        else if (foodName == "Prawn Pakora") {
            price = 216 * quantity;
            return price;
        }
        else if (foodName == "Fish Soup") {
            price = 166 * quantity;
            return price;
        }
        else if (foodName == "Seafood Soup") {
            price = 196 * quantity;
            return price;
        }
        else if (foodName == "Fish Noodles") {
            price = 226 * quantity;
            return price;
        }
        else if (foodName == "Prawn Noodles") {
            price = 246 * quantity;
            return price;
        }
        else if (foodName == "Fish Fried Rice") {
            price = 236 * quantity;
            return price;
        }
        else if (foodName == "Prawn Fried Rice") {
            price = 256 * quantity;
            return price;
        }
        else if (foodName == "Crab Fried Rice") {
            price = 276 * quantity;
            return price;
        }
        else if (foodName == "Garlic Butter Prawns") {
            price = 296 * quantity;
            return price;
        }
        else if (foodName == "Chilli Prawns") {
            price = 286 * quantity;
            return price;
        }
        else if (foodName == "Fish Kebab") {
            price = 226 * quantity;
            return price;
        }
        else if (foodName == "Prawn Kebab") {
            price = 266 * quantity;
            return price;
        }
        else if (foodName == "Fish Thali") {
            price = 246 * quantity;
            return price;
        }
        else if (foodName == "Prawn Thali") {
            price = 276 * quantity;
            return price;
        }
        else if (foodName == "Crab Thali") {
            price = 306 * quantity;
            return price;
        }
        else if (foodName == "Dry Fish Fry") {
            price = 196 * quantity;
            return price;
        }
        else if (foodName == "Anchovy Fry") {
            price = 186 * quantity;
            return price;
        }
        else if (foodName == "Mackerel Fry") {
            price = 206 * quantity;
            return price;
        }
        else if (foodName == "Sardine Fry") {
            price = 176 * quantity;
            return price;
        }
        else {
            System.out.println("Food not found");
        }

        return price;
    }
}
