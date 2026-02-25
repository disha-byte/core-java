class UberEats {

    public static double search(String foodName) {
        double price = 0;

        if (foodName == "Chocolate Cake")
		{ price = 308; 
		return price; }
        else if (foodName == "Black Forest Cake")
		{ price = 358; 
		return price; }
        else if (foodName == "White Forest Cake") 
		{ price = 348;
		return price; }
        else if (foodName == "Red Velvet Cake") 
		{ price = 408;
		return price; }
        else if (foodName == "Butterscotch Cake")
		{ price = 328; 
		return price; }
        else if (foodName == "Pineapple Cake")
		{ price = 288; 
		return price; }
        else if (foodName == "Strawberry Cake") 
		{ price = 318; 
		return price; }
        else if (foodName == "Vanilla Cake") 
		{ price = 268; 
		return price; }
        else if (foodName == "Truffle Cake")
		{ price = 378; 
		return price; }
        else if (foodName == "KitKat Cake")
		{ price = 428;
		return price; }
        else if (foodName == "Ferrero Rocher Cake") 
		{ price = 458;
		return price; }
        else if (foodName == "Oreo Cake")
		{ price = 338;
		return price; }
        else if (foodName == "Blueberry Cake") 
		{ price = 368; 
		return price; }
        else if (foodName == "Mango Cake")
		{ price = 298; 
		return price; }
        else if (foodName == "Caramel Cake")
		{ price = 328; 
		return price; }
        else if (foodName == "Coffee Cake") 
		{ price = 318; 
		return price; }
        else if (foodName == "Walnut Cake")
		{ price = 348; 
		return price; }
        else if (foodName == "Almond Cake")
		{ price = 358;
		return price; }
        else if (foodName == "Fruit Cake")
		{ price = 288; 
		return price; }
        else if (foodName == "Cheesecake") 
		{ price = 388; 
		return price; }
        else if (foodName == "New York Cheesecake")
		{ price = 428; 
		return price; }
        else if (foodName == "Chocolate Brownie")
		{ price = 208;
		return price; }
        else if (foodName == "Walnut Brownie") 
		{ price = 228;
		return price; }
        else if (foodName == "Ice Cream Sundae") 
		{ price = 188; 
		return price; }
        else if (foodName == "Vanilla Ice Cream") 
		{ price = 108;
		return price; }
        else if (foodName == "Chocolate Ice Cream") 
		{ price = 118;
		return price; }
        else if (foodName == "Strawberry Ice Cream") 
		{ price = 128; 
		return price; }
        else if (foodName == "Butterscotch Ice Cream") 
		{ price = 138;
		return price; }
        else if (foodName == "Kulfi")
		{ price = 98; 
		return price; }
        else if (foodName == "Rabdi")
		{ price = 148;
		return price; }
        else if (foodName == "Gulab Jamun")
		{ price = 88; 
		return price; }
        else if (foodName == "Rasgulla")
		{ price = 78;
		return price; }
        else if (foodName == "Rasmalai") 
		{ price = 158;
		return price; }
        else if (foodName == "Kaju Katli") 
		{ price = 508;
		return price; }
        else if (foodName == "Mysore Pak")
		{ price = 268; 
		return price; }
        else if (foodName == "Jalebi")
		{ price = 98; 
		return price; }
        else if (foodName == "Laddu")
		{ price = 88; 
		return price; }
        else if (foodName == "Barfi") 
		{ price = 188;
		return price; }
        else if (foodName == "Milk Cake")
		{ price = 218; 
		return price; }
        else if (foodName == "Chocolate Mousse")
		{ price = 238; 
		return price; }
        else if (foodName == "Tiramisu")
		{ price = 458; 
		return price; }
        else if (foodName == "Donut")
		{ price = 68; 
		return price; }
        else if (foodName == "Choco Lava Cake")
		{ price = 178;

		return price; }
        else if (foodName == "Cupcake")
		{ price = 78; 
		return price; }
        else if (foodName == "Macarons")
		{ price = 308; 
		return price; }
        else if (foodName == "Apple Pie")
		{ price = 288; 
		return price; }
        else if (foodName == "Banana Cake") 
		{ price = 298;
		return price; }
        else if (foodName == "Carrot Cake") 
		{ price = 318; 
		return price; }
        else if (foodName == "Blackcurrant Cake") 
		{ price = 338; 
		return price; }
        else if (foodName == "Pudding")
		{ price = 158;
		return price; }

        else {
            System.out.println("Food not found");
        }

        return price;
    }
	public static double search(String foodName, int quantity) {
        double price = 0;

        if (foodName == "Chocolate Cake")
		{ price = 308 * quantity; 
		return price; }
        else if (foodName == "Black Forest Cake")
		{ price = 358 * quantity; 
		return price; }
        else if (foodName == "White Forest Cake") 
		{ price = 348 * quantity;
		return price; }
        else if (foodName == "Red Velvet Cake") 
		{ price = 408 * quantity;
		return price; }
        else if (foodName == "Butterscotch Cake")
		{ price = 328 * quantity; 
		return price; }
        else if (foodName == "Pineapple Cake")
		{ price = 288 * quantity; 
		return price; }
        else if (foodName == "Strawberry Cake") 
		{ price = 318 * quantity; 
		return price; }
        else if (foodName == "Vanilla Cake") 
		{ price = 268 * quantity; 
		return price; }
        else if (foodName == "Truffle Cake")
		{ price = 378 * quantity; 
		return price; }
        else if (foodName == "KitKat Cake")
		{ price = 428 * quantity;
		return price; }
        else if (foodName == "Ferrero Rocher Cake") 
		{ price = 458 * quantity;
		return price; }
        else if (foodName == "Oreo Cake")
		{ price = 338 * quantity;
		return price; }
        else if (foodName == "Blueberry Cake") 
		{ price = 368 * quantity; 
		return price; }
        else if (foodName == "Mango Cake")
		{ price = 298 * quantity; 
		return price; }
        else if (foodName == "Caramel Cake")
		{ price = 328 * quantity; 
		return price; }
        else if (foodName == "Coffee Cake") 
		{ price = 318 * quantity; 
		return price; }
        else if (foodName == "Walnut Cake")
		{ price = 348 * quantity; 
		return price; }
        else if (foodName == "Almond Cake")
		{ price = 358 * quantity;
		return price; }
        else if (foodName == "Fruit Cake")
		{ price = 288 * quantity; 
		return price; }
        else if (foodName == "Cheesecake") 
		{ price = 388 * quantity; 
		return price; }
        else if (foodName == "New York Cheesecake")
		{ price = 428 * quantity; 
		return price; }
        else if (foodName == "Chocolate Brownie")
		{ price = 208 * quantity;
		return price; }
        else if (foodName == "Walnut Brownie") 
		{ price = 228 * quantity;
		return price; }
        else if (foodName == "Ice Cream Sundae") 
		{ price = 188 * quantity; 
		return price; }
        else if (foodName == "Vanilla Ice Cream") 
		{ price = 108 * quantity;
		return price; }
        else if (foodName == "Chocolate Ice Cream") 
		{ price = 118 * quantity;
		return price; }
        else if (foodName == "Strawberry Ice Cream") 
		{ price = 128 * quantity; 
		return price; }
        else if (foodName == "Butterscotch Ice Cream") 
		{ price = 138 * quantity;
		return price; }
        else if (foodName == "Kulfi")
		{ price = 98 * quantity; 
		return price; }
        else if (foodName == "Rabdi")
		{ price = 148 * quantity;
		return price; }
        else if (foodName == "Gulab Jamun")
		{ price = 88 * quantity; 
		return price; }
        else if (foodName == "Rasgulla")
		{ price = 78 * quantity;
		return price; }
        else if (foodName == "Rasmalai") 
		{ price = 158 * quantity;
		return price; }
        else if (foodName == "Kaju Katli") 
		{ price = 508 * quantity;
		return price; }
        else if (foodName == "Mysore Pak")
		{ price = 268 * quantity; 
		return price; }
        else if (foodName == "Jalebi")
		{ price = 98 * quantity; 
		return price; }
        else if (foodName == "Laddu")
		{ price = 88 * quantity; 
		return price; }
        else if (foodName == "Barfi") 
		{ price = 188 * quantity;
		return price; }
        else if (foodName == "Milk Cake")
		{ price = 218 * quantity; 
		return price; }
        else if (foodName == "Chocolate Mousse")
		{ price = 238 * quantity; 
		return price; }
        else if (foodName == "Tiramisu")
		{ price = 458 * quantity; 
		return price; }
        else if (foodName == "Donut")
		{ price = 68 * quantity; 
		return price; }
        else if (foodName == "Choco Lava Cake")
		{ price = 178 * quantity;

		return price; }
        else if (foodName == "Cupcake")
		{ price = 78 * quantity; 
		return price; }
        else if (foodName == "Macarons")
		{ price = 308 * quantity; 
		return price; }
        else if (foodName == "Apple Pie")
		{ price = 288 * quantity; 
		return price; }
        else if (foodName == "Banana Cake") 
		{ price = 298 * quantity;
		return price; }
        else if (foodName == "Carrot Cake") 
		{ price = 318 * quantity; 
		return price; }
        else if (foodName == "Blackcurrant Cake") 
		{ price = 338 * quantity; 
		return price; }
        else if (foodName == "Pudding")
		{ price = 158 * quantity;
		return price; }

        else {
            System.out.println("Food not found");
        }

        return price;
    }
}
