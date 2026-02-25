class EatSure {

    public static double search(String foodName) {
        double price = 0;

        if (foodName == "Green Salad") 
		{ price = 103; 
		return price; }
        else if (foodName == "Veg Salad")
		{ price = 93;
		return price; }
        else if (foodName == "Fruit Salad")
		{ price = 113;
		return price; }
        else if (foodName == "Sprouts Salad")
		{ price = 108;
		return price; }
        else if (foodName == "Chickpea Salad")
		{ price = 123; 
		return price; }
        else if (foodName == "Corn Salad")
		{ price = 118; 
		return price; }
        else if (foodName == "Paneer Salad")
		{ price = 143;
		return price; }
        else if (foodName == "Grilled Veg Salad") 
		{ price = 133; 
		return price; }
        else if (foodName == "Quinoa Salad") 
		{ price = 153;
		return price; }
        else if (foodName == "Protein Salad") 
		{ price = 163;
		return price; }

        else if (foodName == "Cut Apple")
		{ price = 43;
		return price; }
        else if (foodName == "Cut Papaya")
		{ price = 38; 
		return price; }
        else if (foodName == "Cut Pineapple")

		{ price = 48;
		return price; }
        else if (foodName == "Cut Watermelon")
		{ price = 33;
		return price; }
        else if (foodName == "Mixed Cut Fruits")
		{ price = 73;
		return price; }
        else if (foodName == "Seasonal Fruit Bowl")
		{ price = 83;
		return price; }
        else if (foodName == "Dry Fruit Bowl") 
		{ price = 123;
		return price; }
        else if (foodName == "Banana Bowl")
		{ price = 28;
		return price; }
        else if (foodName == "Apple Bowl")
		{ price = 53; 
		return price; }
        else if (foodName == "Papaya Bowl")
		{ price = 48;
		return price; }
        else if (foodName == "Orange Juice")
		{ price = 63;
		return price; }
        else if (foodName == "Apple Juice")
		{ price = 68; 
		return price; }
        else if (foodName == "Pineapple Juice")
		{ price = 73;
		return price; }
        else if (foodName == "Watermelon Juice")
		{ price = 53; 
		return price; }
        else if (foodName == "Mosambi Juice")
		{ price = 58;
		return price; }
        else if (foodName == "Carrot Juice")
		{ price = 48;
		return price; }
        else if (foodName == "Beetroot Juice")
		{ price = 53;
		return price; }
        else if (foodName == "Mixed Fruit Juice")
		{ price = 78;
		return price; }
        else if (foodName == "Pomegranate Juice")
		{ price = 93;
		return price; }
        else if (foodName == "ABC Juice")
		{ price = 103;
		return price; }
        else if (foodName == "Fruit Smoothie")
		{ price = 113;
		return price; }
        else if (foodName == "Banana Smoothie")
		{ price = 93;
		return price; }
        else if (foodName == "Strawberry Smoothie")
		{ price = 123;
		return price; }
        else if (foodName == "Mango Smoothie") 
		{ price = 133;
		return price; }
        else if (foodName == "Protein Smoothie")
		{ price = 163;
		return price; }
        else if (foodName == "Oats Bowl")
		{ price = 73;
		return price; }
        else if (foodName == "Overnight Oats")
		{ price = 93;
		return price; }
        else if (foodName == "Granola Bowl")
		{ price = 103;
		return price; }
        else if (foodName == "Curd with Fruits")
		{ price = 68;
		return price; }
        else if (foodName == "Yogurt Bowl")
		{ price = 78; 
		return price; }
        else if (foodName == "Boiled Corn") 
		{ price = 43; 
		return price; }
        else if (foodName == "Roasted Chana")
		{ price = 38;
		return price; }
        else if (foodName == "Peanut Chaat")
		{ price = 48;
		return price; }
        else if (foodName == "Sprouts Chaat")
		{ price = 58;
		return price; }
        else if (foodName == "Steamed Veg Bowl")
		{ price = 83; 
		return price; }

        else {
            System.out.println("Food not found");
        }

        return price;
    }
	
    public static double search(String foodName, int quantity) {
        double price = 0 ;

        if (foodName == "Green Salad") 
		{ price = 103 * quantity; 
		return price; }
        else if (foodName == "Veg Salad")
		{ price = 93 * quantity;
		return price; }
        else if (foodName == "Fruit Salad")
		{ price = 113 * quantity;
		return price; }
        else if (foodName == "Sprouts Salad")
		{ price = 108 * quantity;
		return price; }
        else if (foodName == "Chickpea Salad")
		{ price = 123 * quantity; 
		return price; }
        else if (foodName == "Corn Salad")
		{ price = 118 * quantity; 
		return price; }
        else if (foodName == "Paneer Salad")
		{ price = 143 * quantity;
		return price; }
        else if (foodName == "Grilled Veg Salad") 
		{ price = 133 * quantity; 
		return price; }
        else if (foodName == "Quinoa Salad") 
		{ price = 153 * quantity;
		return price; }
        else if (foodName == "Protein Salad") 
		{ price = 163 * quantity;
		return price; }

        else if (foodName == "Cut Apple")
		{ price = 43 * quantity;
		return price; }
        else if (foodName == "Cut Papaya")
		{ price = 38 * quantity; 
		return price; }
        else if (foodName == "Cut Pineapple")

		{ price = 48 * quantity;
		return price; }
        else if (foodName == "Cut Watermelon")
		{ price = 33 * quantity;
		return price; }
        else if (foodName == "Mixed Cut Fruits")
		{ price = 73 * quantity;
		return price; }
        else if (foodName == "Seasonal Fruit Bowl")
		{ price = 83 * quantity;
		return price; }
        else if (foodName == "Dry Fruit Bowl") 
		{ price = 123 * quantity;
		return price; }
        else if (foodName == "Banana Bowl")
		{ price = 28 * quantity;
		return price; }
        else if (foodName == "Apple Bowl")
		{ price = 53 * quantity; 
		return price; }
        else if (foodName == "Papaya Bowl")
		{ price = 48 * quantity;
		return price; }
        else if (foodName == "Orange Juice")
		{ price = 63 * quantity;
		return price; }
        else if (foodName == "Apple Juice")
		{ price = 68 * quantity; 
		return price; }
        else if (foodName == "Pineapple Juice")
		{ price = 73 * quantity;
		return price; }
        else if (foodName == "Watermelon Juice")
		{ price = 53 * quantity; 
		return price; }
        else if (foodName == "Mosambi Juice")
		{ price = 58 * quantity;
		return price; }
        else if (foodName == "Carrot Juice")
		{ price = 48 * quantity;
		return price; }
        else if (foodName == "Beetroot Juice")
		{ price = 53 * quantity;
		return price; }
        else if (foodName == "Mixed Fruit Juice")
		{ price = 78 * quantity;
		return price; }
        else if (foodName == "Pomegranate Juice")
		{ price = 93 * quantity;
		return price; }
        else if (foodName == "ABC Juice")
		{ price = 103 * quantity;
		return price; }
        else if (foodName == "Fruit Smoothie")
		{ price = 113 * quantity;
		return price; }
        else if (foodName == "Banana Smoothie")
		{ price = 93 * quantity;
		return price; }
        else if (foodName == "Strawberry Smoothie")
		{ price = 123 * quantity;
		return price; }
        else if (foodName == "Mango Smoothie") 
		{ price = 133 * quantity;
		return price; }
        else if (foodName == "Protein Smoothie")
		{ price = 163 * quantity;
		return price; }
        else if (foodName == "Oats Bowl")
		{ price = 73 * quantity;
		return price; }
        else if (foodName == "Overnight Oats")
		{ price = 93 * quantity;
		return price; }
        else if (foodName == "Granola Bowl")
		{ price = 103 * quantity;
		return price; }
        else if (foodName == "Curd with Fruits")
		{ price = 68 * quantity;
		return price; }
        else if (foodName == "Yogurt Bowl")
		{ price = 78 * quantity; 
		return price; }
        else if (foodName == "Boiled Corn") 
		{ price = 43 * quantity; 
		return price; }
        else if (foodName == "Roasted Chana")
		{ price = 38 * quantity;
		return price; }
        else if (foodName == "Peanut Chaat")
		{ price = 48 * quantity;
		return price; }
        else if (foodName == "Sprouts Chaat")
		{ price = 58 * quantity;
		return price; }
        else if (foodName == "Steamed Veg Bowl")
		{ price = 83 * quantity; 
		return price; }

        else {
            System.out.println("Food not found");
        }

        return price;
    }
}
