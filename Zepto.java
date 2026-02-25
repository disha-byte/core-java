class Zepto {
    public static double search(String foodName) {
        double price = 0;
        if (foodName == "Samosa") {
            price = 25;
            return price;
        }
        else if (foodName == "Kachori") {
            price = 30;
            return price;
        }
        else if (foodName == "Pav Bhaji") {
            price = 85;
            return price;
        }
        else if (foodName == "Vada Pav") {
            price = 35;
            return price;
        }
        else if (foodName == "Bhel Puri") {
            price = 55;
            return price;
        }
        else if (foodName == "Sev Puri") {
            price = 60;
            return price;
        }
        else if (foodName == "Dahi Puri") {
            price = 65;
            return price;
        }
        else if (foodName == "Pani Puri") {
            price = 45;
            return price;
        }
        else if (foodName == "Aloo Tikki") {
            price = 50;
            return price;
        }
        else if (foodName == "Mirchi Bajji") {
            price = 40;
            return price;
        }
        else if (foodName == "Onion Pakoda") {
            price = 45;
            return price;
        }
        else if (foodName == "Bread Pakoda") {
            price = 50;
            return price;
        }
        else if (foodName == "Masala Corn") {
            price = 60;
            return price;
        }
        else if (foodName == "Veg Cutlet") {
            price = 55;
            return price;
        }
        else if (foodName == "French Fries") {
            price = 75;
            return price;
        }
        else if (foodName == "Cheese Balls") {
            price = 90;
            return price;
        }
        else if (foodName == "Nachos") {
            price = 85;
            return price;
        }
        else if (foodName == "Sandwich") {
            price = 70;
            return price;
        }
        else if (foodName == "Grilled Sandwich") {
            price = 85;
            return price;
        }
        else if (foodName == "Cheese Sandwich") {
            price = 95;
            return price;
        }
        else if (foodName == "Veg Burger") {
            price = 80;
            return price;
        }
        else if (foodName == "Cheese Burger") {
            price = 95;
            return price;
        }
        else if (foodName == "Taco") {
            price = 100;
            return price;
        }
        else if (foodName == "Garlic Bread") {
            price = 85;
            return price;
        }
        else if (foodName == "Stuffed Kulcha") {
            price = 90;
            return price;
        }

        else if (foodName == "Veg Noodles") {
            price = 95;
            return price;
        }
        else if (foodName == "Hakka Noodles") {
            price = 105;
            return price;
        }
        else if (foodName == "Schezwan Noodles") {
            price = 115;
            return price;
        }
        else if (foodName == "Chilli Garlic Noodles") {
            price = 125;
            return price;
        }
        else if (foodName == "Veg Fried Rice") {
            price = 100;
            return price;
        }
        else if (foodName == "Schezwan Fried Rice") {
            price = 110;
            return price;
        }
        else if (foodName == "Mushroom Fried Rice") {
            price = 120;
            return price;
        }
        else if (foodName == "Paneer Fried Rice") {
            price = 130;
            return price;
        }
        else if (foodName == "Gobi Manchurian") {
            price = 120;
            return price;
        }
        else if (foodName == "Paneer Manchurian") {
            price = 135;
            return price;
        }
        else if (foodName == "Chilli Paneer") {
            price = 145;
            return price;
        }
        else if (foodName == "Chilli Mushroom") {
            price = 140;
            return price;
        }
        else if (foodName == "Spring Roll") {
            price = 85;
            return price;
        }
        else if (foodName == "Veg Momos") {
            price = 90;
            return price;
        }
        else if (foodName == "Fried Momos") {
            price = 100;
            return price;
        }
        else if (foodName == "Steamed Momos") {
            price = 95;
            return price;
        }
        else if (foodName == "American Chopsuey") {
            price = 140;
            return price;
        }
        else if (foodName == "Chinese Bhel") {
            price = 90;
            return price;
        }
        else if (foodName == "Dragon Paneer") {
            price = 155;
            return price;
        }
        else if (foodName == "Hot and Sour Soup") {
            price = 80;
            return price;
        }
        else if (foodName == "Manchow Soup") {
            price = 85;
            return price;
        }
        else if (foodName == "Sweet Corn Soup") {
            price = 75;
            return price;
        }
        else if (foodName == "Chilli Potato") {
            price = 105;
            return price;
        }
        else if (foodName == "Honey Chilli Potato") {
            price = 115;
            return price;
        }
        else if (foodName == "Chilli Baby Corn") {
            price = 125;
            return price;
        }
        else if (foodName == "Veg Lollipop") {
            price = 95;
            return price;
        }
        else if (foodName == "Triple Schezwan Rice") {
            price = 160;
            return price;
        }
        else if (foodName == "Burnt Garlic Rice") {
            price = 135;
            return price;
        }
        else if (foodName == "Singapore Noodles") {
            price = 145;
            return price;
        }
        else if (foodName == "Thai Veg Curry") {
            price = 170;
            return price;
        }
        else {
            System.out.println("Food not found");
        }

        return price;
    }
	public static double search(String foodName,int quantity) {
        double price = 0 ;
        if (foodName == "Samosa") {
            price = 25 * quantity;
            return price;
        }
        else if (foodName == "Kachori") {
            price = 30 * quantity;
            return price;
        }
        else if (foodName == "Pav Bhaji") {
            price = 85 * quantity;
            return price;
        }
        else if (foodName == "Vada Pav") {
            price = 35 * quantity;
            return price;
        }
        else if (foodName == "Bhel Puri") {
            price = 55 * quantity;
            return price;
        }
        else if (foodName == "Sev Puri") {
            price = 60 * quantity;
            return price;
        }
        else if (foodName == "Dahi Puri") {
            price = 65 * quantity;
            return price;
        }
        else if (foodName == "Pani Puri") {
            price = 45 * quantity;
            return price;
        }
        else if (foodName == "Aloo Tikki") {
            price = 50 * quantity;
            return price;
        }
        else if (foodName == "Mirchi Bajji") {
            price = 40 * quantity;
            return price;
        }
        else if (foodName == "Onion Pakoda") {
            price = 45 * quantity;
            return price;
        }
        else if (foodName == "Bread Pakoda") {
            price = 50 * quantity;
            return price;
        }
        else if (foodName == "Masala Corn") {
            price = 60 * quantity;
            return price;
        }
        else if (foodName == "Veg Cutlet") {
            price = 55 * quantity;
            return price;
        }
        else if (foodName == "French Fries") {
            price = 75 * quantity;
            return price;
        }
        else if (foodName == "Cheese Balls") {
            price = 90 * quantity;
            return price;
        }
        else if (foodName == "Nachos") {
            price = 85 * quantity;
            return price;
        }
        else if (foodName == "Sandwich") {
            price = 70 * quantity;
            return price;
        }
        else if (foodName == "Grilled Sandwich") {
            price = 85 * quantity;
            return price;
        }
        else if (foodName == "Cheese Sandwich") {
            price = 95 * quantity;
            return price;
        }
        else if (foodName == "Veg Burger") {
            price = 80 * quantity;
            return price;
        }
        else if (foodName == "Cheese Burger") {
            price = 95 * quantity;
            return price;
        }
        else if (foodName == "Taco") {
            price = 100 * quantity;
            return price;
        }
        else if (foodName == "Garlic Bread") {
            price = 85 * quantity;
            return price;
        }
        else if (foodName == "Stuffed Kulcha") {
            price = 90 * quantity;
            return price;
        }

        else if (foodName == "Veg Noodles") {
            price = 95 * quantity;
            return price;
        }
        else if (foodName == "Hakka Noodles") {
            price = 105 * quantity;
            return price;
        }
        else if (foodName == "Schezwan Noodles") {
            price = 115 * quantity;
            return price;
        }
        else if (foodName == "Chilli Garlic Noodles") {
            price = 125 * quantity;
            return price;
        }
        else if (foodName == "Veg Fried Rice") {
            price = 100 * quantity;
            return price;
        }
        else if (foodName == "Schezwan Fried Rice") {
            price = 110 * quantity;
            return price;
        }
        else if (foodName == "Mushroom Fried Rice") {
            price = 120 * quantity;
            return price;
        }
        else if (foodName == "Paneer Fried Rice") {
            price = 130 * quantity;
            return price;
        }
        else if (foodName == "Gobi Manchurian") {
            price = 120 * quantity;
            return price;
        }
        else if (foodName == "Paneer Manchurian") {
            price = 135 * quantity;
            return price;
        }
        else if (foodName == "Chilli Paneer") {
            price = 145 * quantity;
            return price;
        }
        else if (foodName == "Chilli Mushroom") {
            price = 140 * quantity;
            return price;
        }
        else if (foodName == "Spring Roll") {
            price = 85 * quantity;
            return price;
        }
        else if (foodName == "Veg Momos") {
            price = 90 * quantity;
            return price;
        }
        else if (foodName == "Fried Momos") {
            price = 100 * quantity;
            return price;
        }
        else if (foodName == "Steamed Momos") {
            price = 95 * quantity;
            return price;
        }
        else if (foodName == "American Chopsuey") {
            price = 140 * quantity;
            return price;
        }
        else if (foodName == "Chinese Bhel") {
            price = 90 * quantity;
            return price;
        }
        else if (foodName == "Dragon Paneer") {
            price = 155 * quantity;
            return price;
        }
        else if (foodName == "Hot and Sour Soup") {
            price = 80 * quantity;
            return price;
        }
        else if (foodName == "Manchow Soup") {
            price = 85 * quantity;
            return price;
        }
        else if (foodName == "Sweet Corn Soup") {
            price = 75 * quantity;
            return price;
        }
        else if (foodName == "Chilli Potato") {
            price = 105 * quantity;
            return price;
        }
        else if (foodName == "Honey Chilli Potato") {
            price = 115 * quantity;
            return price;
        }
        else if (foodName == "Chilli Baby Corn") {
            price = 125 * quantity;
            return price;
        }
        else if (foodName == "Veg Lollipop") {
            price = 95 * quantity;
            return price;
        }
        else if (foodName == "Triple Schezwan Rice") {
            price = 160 * quantity;
            return price;
        }
        else if (foodName == "Burnt Garlic Rice") {
            price = 135 * quantity;
            return price;
        }
        else if (foodName == "Singapore Noodles") {
            price = 145 * quantity;
            return price;
        }
        else if (foodName == "Thai Veg Curry") {
            price = 170 * quantity;
            return price;
        }
        else {
            System.out.println("Food not found");
        }

        return price;
    }
}
