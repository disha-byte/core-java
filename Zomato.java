class Zomato {

    public static double search(String foodName) {
        double price = 0;

        if (foodName == "Idli") 
		{ price = 32; 
		return price; 
		}
        else if (foodName == "Mini Idli") 
		{
		price = 35; return price;
		}
        else if (foodName == "Rava Idli") 
		{
		price = 38; 
		return price; 
		}
        else if (foodName == "Sambar Idli")
		{ 
		price = 42; 
		return price; 
		}
        else if (foodName == "Vada") 
		{ 
		price = 27;
		return price;
		}
        else if (foodName == "Medu Vada")
		{ 
		price = 30; 
		return price; 
		}
        else if (foodName == "Masala Vada")
		{ 
		price = 28;
		return price; 
		}
        else if (foodName == "Dosa") 
		{ 
		price = 52;
		return price; 
		}
        else if (foodName == "Plain Dosa")
		{ 
		price = 42;
		return price;
		}
        else if (foodName == "Masala Dosa")
		{ 
		price = 62;
		return price;
		}
        else if (foodName == "Set Dosa") 
		{
		price = 57; 
		return price;
		}
        else if (foodName == "Rava Dosa") 
		{
		price = 67;
		return price;
		}
        else if (foodName == "Onion Dosa") 
		{
		price = 59;
		return price;
		}
        else if (foodName == "Mysore Dosa")
		{ 
		price = 65; 
		return price;
		}
        else if (foodName == "Butter Dosa") 
		{
		price = 70;
		return price; 
		}
        else if (foodName == "Ghee Dosa")
		{
		price = 72;
		return price;
		}
        else if (foodName == "Neer Dosa")
		{ 
		price = 55;
		return price;
		}
        else if (foodName == "Uttapam")
		{
		price = 58;
		return price;
		}
        else if (foodName == "Onion Uttapam")
		{ 
		price = 63;
		return price;
		}
        else if (foodName == "Tomato Uttapam")
		{ 
		price = 60;
		return price;
		}
        else if (foodName == "Pongal")
		{
		price = 47;
		return price;
		}
        else if (foodName == "Khara Pongal")
		{
		price = 50;
		return price;
		}
        else if (foodName == "Rava Pongal")
		{
		price = 48;
		return price;
		}
        else if (foodName == "Upma")
		{ 
		price = 37;
		return price;
		}
        else if (foodName == "Rava Upma") 
		{ 
		price = 40;
		return price;
		}
        else if (foodName == "Vegetable Upma")
		{ 
		price = 45;
		return price;
		}
        else if (foodName == "Kesari Bath")
		{
		price = 39;
		return price;
		}
        else if (foodName == "Khara Bath")
		{
		price = 41;
		return price; 
		}
        else if (foodName == "Chow Chow Bath") 
		{ 
		price = 55;
		return price;
		}
        else if (foodName == "Poori") 
		{ 
		price = 52;
		return price; 
		}
        else if (foodName == "Poori Sagu")
		{
		price = 60;
		return price;
		}
        else if (foodName == "Puttu") 
		{ price = 49;
		return price; }
        else if (foodName == "Kadala Curry") 
		{ price = 58; 
		return price; }
        else if (foodName == "Appam")
		{ price = 48;
		return price; }
        else if (foodName == "Appam with Stew")
		{ price = 65; 
		return price; }
        else if (foodName == "Idiyappam")
		{ price = 46; 
		return price; }
        else if (foodName == "Idiyappam with Coconut Milk")
		{ price = 60; 
		return price; }
        else if (foodName == "Akki Roti")
		{ price = 45;
		return price; }
        else if (foodName == "Ragi Roti")
		{ price = 44;
		return price; }
        else if (foodName == "Ragi Mudde")
		{ price = 33;
		return price; }
        else if (foodName == "Avalakki") 
		{ price = 35;
		return price; }
        else if (foodName == "Tomato Bath")
		{ price = 43; 
		return price; }
        else if (foodName == "Lemon Rice")
		{ price = 40;
		return price; }
        else if (foodName == "Puliyogare") 
		{ price = 42;
		return price; }
        else if (foodName == "Curd Rice")
		{ price = 38;
		return price; }
        else if (foodName == "Bisibele Bath") 
		{ price = 55; 
		return price; }
        else if (foodName == "Thatte Idli") 
		{ price = 36;
		return price; }
        else if (foodName == "Mallige Idli") 
		{ price = 37; 
		return price; }
        else if (foodName == "Kanchipuram Idli") 
		{ price = 45;
		return price; }
        else if (foodName == "Pesarattu")
		{ price = 50; 
		return price; }

        else {
            System.out.println("Food not found");
        }

        return price;
    }
	 public static double search(String foodName , int quantity) {
        double price = 0 ;

        if (foodName == "Idli") 
		{ price = 32 * quantity; 
		return price; 
		}
        else if (foodName == "Mini Idli") 
		{
		price = 35 * quantity; return price;
		}
        else if (foodName == "Rava Idli") 
		{
		price = 38 * quantity; 
		return price; 
		}
        else if (foodName == "Sambar Idli")
		{ 
		price = 42 * quantity; 
		return price; 
		}
        else if (foodName == "Vada") 
		{ 
		price = 27 * quantity;
		return price;
		}
        else if (foodName == "Medu Vada")
		{ 
		price = 30 * quantity; 
		return price; 
		}
        else if (foodName == "Masala Vada")
		{ 
		price = 28 * quantity;
		return price; 
		}
        else if (foodName == "Dosa") 
		{ 
		price = 52 * quantity;
		return price; 
		}
        else if (foodName == "Plain Dosa")
		{ 
		price = 42 * quantity;
		return price;
		}
        else if (foodName == "Masala Dosa")
		{ 
		price = 62 * quantity;
		return price;
		}
        else if (foodName == "Set Dosa") 
		{
		price = 57 * quantity; 
		return price;
		}
        else if (foodName == "Rava Dosa") 
		{
		price = 67 * quantity;
		return price;
		}
        else if (foodName == "Onion Dosa") 
		{
		price = 59 * quantity;
		return price;
		}
        else if (foodName == "Mysore Dosa")
		{ 
		price = 65 * quantity; 
		return price;
		}
        else if (foodName == "Butter Dosa") 
		{
		price = 70 * quantity;
		return price; 
		}
        else if (foodName == "Ghee Dosa")
		{
		price = 72 * quantity;
		return price;
		}
        else if (foodName == "Neer Dosa")
		{ 
		price = 55 * quantity;
		return price;
		}
        else if (foodName == "Uttapam")
		{
		price = 58 * quantity;
		return price;
		}
        else if (foodName == "Onion Uttapam")
		{ 
		price = 63 * quantity;
		return price;
		}
        else if (foodName == "Tomato Uttapam")
		{ 
		price = 60 * quantity;
		return price;
		}
        else if (foodName == "Pongal")
		{
		price = 47 * quantity;
		return price;
		}
        else if (foodName == "Khara Pongal")
		{
		price = 50 * quantity;
		return price;
		}
        else if (foodName == "Rava Pongal")
		{
		price = 48 * quantity;
		return price;
		}
        else if (foodName == "Upma")
		{ 
		price = 37 * quantity;
		return price;
		}
        else if (foodName == "Rava Upma") 
		{ 
		price = 40 * quantity;
		return price;
		}
        else if (foodName == "Vegetable Upma")
		{ 
		price = 45 * quantity;
		return price;
		}
        else if (foodName == "Kesari Bath")
		{
		price = 39 * quantity;
		return price;
		}
        else if (foodName == "Khara Bath")
		{
		price = 41 * quantity;
		return price; 
		}
        else if (foodName == "Chow Chow Bath") 
		{ 
		price = 55 * quantity;
		return price;
		}
        else if (foodName == "Poori") 
		{ 
		price = 52 * quantity;
		return price; 
		}
        else if (foodName == "Poori Sagu")
		{
		price = 60 * quantity;
		return price;
		}
        else if (foodName == "Puttu") 
		{ price = 49 * quantity;
		return price; }
        else if (foodName == "Kadala Curry") 
		{ price = 58 * quantity; 
		return price; }
        else if (foodName == "Appam")
		{ price = 48 * quantity;
		return price; }
        else if (foodName == "Appam with Stew")
		{ price = 65 * quantity; 
		return price; }
        else if (foodName == "Idiyappam")
		{ price = 46 * quantity; 
		return price; }
        else if (foodName == "Idiyappam with Coconut Milk")
		{ price = 60 * quantity; 
		return price; }
        else if (foodName == "Akki Roti")
		{ price = 45 * quantity;
		return price; }
        else if (foodName == "Ragi Roti")
		{ price = 44 * quantity;
		return price; }
        else if (foodName == "Ragi Mudde")
		{ price = 33 * quantity;
		return price; }
        else if (foodName == "Avalakki") 
		{ price = 35 * quantity;
		return price; }
        else if (foodName == "Tomato Bath")
		{ price = 43 * quantity; 
		return price; }
        else if (foodName == "Lemon Rice")
		{ price = 40 * quantity;
		return price; }
        else if (foodName == "Puliyogare") 
		{ price = 42 * quantity;
		return price; }
        else if (foodName == "Curd Rice")
		{ price = 38 * quantity;
		return price; }
        else if (foodName == "Bisibele Bath") 
		{ price = 55 * quantity; 
		return price; }
        else if (foodName == "Thatte Idli") 
		{ price = 36 * quantity;
		return price; }
        else if (foodName == "Mallige Idli") 
		{ price = 37 * quantity; 
		return price; }
        else if (foodName == "Kanchipuram Idli") 
		{ price = 45 * quantity;
		return price; }
        else if (foodName == "Pesarattu")
		{ price = 50 * quantity; 
		return price; }

        else {
            System.out.println("Food not found");
        }

        return price;
    }
}
