class Dominos {

    public static double search(String foodName) {
        double price = 0;

        if (foodName == "Margherita Pizza")
		{ price = 112;
		return price; }
        else if (foodName == "Farmhouse Pizza") 
		{ price = 263;
		return price; }
        else if (foodName == "Peppy Paneer Pizza")
		{ price = 273;
		return price; }
        else if (foodName == "Veg Extravaganza") 
		{ price = 313; 
		return price; }
        else if (foodName == "Deluxe Veggie")
		{ price = 253;
		return price; }
        else if (foodName == "Mexican Green Wave")
		{ price = 283;
		return price; }
        else if (foodName == "Cheese n Corn")
		{ price = 233;
		return price; }
        else if (foodName == "Paneer Makhani Pizza")
		{ price = 293;
		return price; }
        else if (foodName == "Indi Tandoori Paneer")
		{ price = 303; 
		return price; }
        else if (foodName == "Veggie Paradise")
		{ price = 243;
		return price; }
        else if (foodName == "Chicken Dominator")
		{ price = 353;
		return price; }
        else if (foodName == "Pepper Barbecue Chicken")
		{ price = 323;
		return price; }
        else if (foodName == "Chicken Sausage Pizza") 
		{ price = 283; 
		return price; }
        else if (foodName == "Chicken Golden Delight")
		{ price = 333; 
		return price; }
        else if (foodName == "Non Veg Supreme")
		{ price = 343; 
		return price; }
        else if (foodName == "Chicken Pepperoni") 
		{ price = 363; 
		return price; }
        else if (foodName == "Indi Chicken Tikka") 
		{ price = 313;
		return price; }
        else if (foodName == "Garlic Breadsticks") 
		{ price = 112; 
		return price; }
        else if (foodName == "Stuffed Garlic Bread") 
		{ price = 163; 
		return price; }
        else if (foodName == "Cheese Garlic Bread") 
		{ price = 143; 
		return price; }
        else if (foodName == "Taco Mexicana")
		{ price = 133; 
		return price; }
        else if (foodName == "Veg Parcel") 
		{ price = 73;
		return price; }
        else if (foodName == "Chicken Parcel") 
		{ price = 83; 
		return price; }
        else if (foodName == "Potato Wedges")
		{ price = 103;
		return price; }
        else if (foodName == "Chicken Wings")
		{ price = 193;
		return price; }
        else if (foodName == "Chicken Pepperoni Stuffed Bread")
		{ price = 183; 
		return price; }
        else if (foodName == "Paneer Stuffed Bread")
		{ price = 173;
		return price; }
        else if (foodName == "Zingy Parcel")
		{ price = 93; 
		return price; }
        else if (foodName == "Choco Lava Cake") 
		{ price = 113; 
		return price; }
        else if (foodName == "Butterscotch Mousse Cake") 
		{ price = 123;
		return price; }
        else if (foodName == "Brownie Fantasy") 
		{ price = 133;
		return price; }
        else if (foodName == "Vanilla Mousse") 
		{ price = 103; 
		return price; }
        else if (foodName == "Chocolate Mousse")
		{ price = 113; 
		return price; }
        else if (foodName == "Coca Cola")
		{ price = 73; 
		return price; }
        else if (foodName == "Pepsi")
		{ price = 76; 
		return price; }
        else if (foodName == "7Up") 
		{ price = 53; 
		return price; }
        else if (foodName == "Mirinda")
		{ price = 93; 
		return price; }
        else if (foodName == "Sprite") 
		{ price = 77; 
		return price; }
        else if (foodName == "Water Bottle") 
		{ price = 33; 
		return price; }
        else if (foodName == "Capsicum Pizza")
		{ price = 213;
		return price; }
        else if (foodName == "Onion Pizza")
		{ price = 203; 
		return price; }
        else if (foodName == "Tomato Pizza")
		{ price = 193;
		return price; }
        else if (foodName == "Double Cheese Margherita") 
		{ price = 233;
		return price; }
        else if (foodName == "Cheese Burst Pizza") 
		{ price = 263; 
		return price; }
        else if (foodName == "Veg Loaded Pizza")
		{ price = 283; 
		return price; }
        else if (foodName == "Chicken Loaded Pizza")
		{ price = 303; 
		return price; }
        else if (foodName == "Paneer Zingy Pizza")
		{ price = 273; 
		return price; }
        else if (foodName == "Spicy Chicken Pizza") 
		{ price = 313;
		return price; }
        else if (foodName == "Classic Corn Pizza")
		{ price = 223; 
		return price; }
        else if (foodName == "Italian Pasta Veg")
		{ price = 153; 
		return price; }

        else {
            System.out.println("Food not found");
        }

        return price;
    }
	 public static double search(String foodName , int quantity) {
        double price = 0 ;

        if (foodName == "Margherita Pizza")
		{ price = 112 * quantity;
		return price; }
        else if (foodName == "Farmhouse Pizza") 
		{ price = 263 * quantity;
		return price; }
        else if (foodName == "Peppy Paneer Pizza")
		{ price = 273 * quantity;
		return price; }
        else if (foodName == "Veg Extravaganza") 
		{ price = 313 * quantity; 
		return price; }
        else if (foodName == "Deluxe Veggie")
		{ price = 253 * quantity;
		return price; }
        else if (foodName == "Mexican Green Wave")
		{ price = 283 * quantity;
		return price; }
        else if (foodName == "Cheese n Corn")
		{ price = 233 * quantity;
		return price; }
        else if (foodName == "Paneer Makhani Pizza")
		{ price = 293 * quantity;
		return price; }
        else if (foodName == "Indi Tandoori Paneer")
		{ price = 303 * quantity; 
		return price; }
        else if (foodName == "Veggie Paradise")
		{ price = 243 * quantity;
		return price; }
        else if (foodName == "Chicken Dominator")
		{ price = 353 * quantity;
		return price; }
        else if (foodName == "Pepper Barbecue Chicken")
		{ price = 323 * quantity;
		return price; }
        else if (foodName == "Chicken Sausage Pizza") 
		{ price = 283 * quantity; 
		return price; }
        else if (foodName == "Chicken Golden Delight")
		{ price = 333 * quantity; 
		return price; }
        else if (foodName == "Non Veg Supreme")
		{ price = 343 * quantity; 
		return price; }
        else if (foodName == "Chicken Pepperoni") 
		{ price = 363 * quantity; 
		return price; }
        else if (foodName == "Indi Chicken Tikka") 
		{ price = 313 * quantity;
		return price; }
        else if (foodName == "Garlic Breadsticks") 
		{ price = 112 * quantity; 
		return price; }
        else if (foodName == "Stuffed Garlic Bread") 
		{ price = 163 * quantity; 
		return price; }
        else if (foodName == "Cheese Garlic Bread") 
		{ price = 143 * quantity; 
		return price; }
        else if (foodName == "Taco Mexicana")
		{ price = 133 * quantity; 
		return price; }
        else if (foodName == "Veg Parcel") 
		{ price = 73 * quantity;
		return price; }
        else if (foodName == "Chicken Parcel") 
		{ price = 83 * quantity; 
		return price; }
        else if (foodName == "Potato Wedges")
		{ price = 103 * quantity;
		return price; }
        else if (foodName == "Chicken Wings")
		{ price = 193 * quantity;
		return price; }
        else if (foodName == "Chicken Pepperoni Stuffed Bread")
		{ price = 183 * quantity; 
		return price; }
        else if (foodName == "Paneer Stuffed Bread")
		{ price = 173 * quantity;
		return price; }
        else if (foodName == "Zingy Parcel")
		{ price = 93 * quantity; 
		return price; }
        else if (foodName == "Choco Lava Cake") 
		{ price = 113 * quantity; 
		return price; }
        else if (foodName == "Butterscotch Mousse Cake") 
		{ price = 123 * quantity;
		return price; }
        else if (foodName == "Brownie Fantasy") 
		{ price = 133 * quantity;
		return price; }
        else if (foodName == "Vanilla Mousse") 
		{ price = 103 * quantity; 
		return price; }
        else if (foodName == "Chocolate Mousse")
		{ price = 113 * quantity; 
		return price; }
        else if (foodName == "Coca Cola")
		{ price = 73 * quantity; 
		return price; }
        else if (foodName == "Pepsi")
		{ price = 76 * quantity; 
		return price; }
        else if (foodName == "7Up") 
		{ price = 53 * quantity; 
		return price; }
        else if (foodName == "Mirinda")
		{ price = 93 * quantity; 
		return price; }
        else if (foodName == "Sprite") 
		{ price = 77 * quantity; 
		return price; }
        else if (foodName == "Water Bottle") 
		{ price = 33 * quantity; 
		return price; }
        else if (foodName == "Capsicum Pizza")
		{ price = 213 * quantity;
		return price; }
        else if (foodName == "Onion Pizza")
		{ price = 203 * quantity; 
		return price; }
        else if (foodName == "Tomato Pizza")
		{ price = 193 * quantity;
		return price; }
        else if (foodName == "Double Cheese Margherita") 
		{ price = 233 * quantity;
		return price; }
        else if (foodName == "Cheese Burst Pizza") 
		{ price = 263 * quantity; 
		return price; }
        else if (foodName == "Veg Loaded Pizza")
		{ price = 283 * quantity; 
		return price; }
        else if (foodName == "Chicken Loaded Pizza")
		{ price = 303 * quantity; 
		return price; }
        else if (foodName == "Paneer Zingy Pizza")
		{ price = 273 * quantity; 
		return price; }
        else if (foodName == "Spicy Chicken Pizza") 
		{ price = 313 * quantity;
		return price; }
        else if (foodName == "Classic Corn Pizza")
		{ price = 223 * quantity; 
		return price; }
        else if (foodName == "Italian Pasta Veg")
		{ price = 153 * quantity; 
		return price; }

        else {
            System.out.println("Food not found");
        }

        return price;
    }
}
