class Blinkit {

    public static double search(String foodName) {

        double price = 0;

        if (foodName == "Andhra Chicken Biryani") {
            price = 189;
            return price;
        }
        else if (foodName == "Andhra Veg Biryani") {
            price = 164;
            return price;
        }
        else if (foodName == "Gongura Chicken") {
            price = 214;
            return price;
        }
        else if (foodName == "Gongura Mutton") {
            price = 244;
            return price;
        }
        else if (foodName == "Andhra Fish Curry") {
            price = 204;
            return price;
        }
        else if (foodName == "Pesarattu") {
            price = 84;
            return price;
        }
        else if (foodName == "Upma Pesarattu") {
            price = 94;
            return price;
        }
        else if (foodName == "Andhra Chilli Chicken") {
            price = 194;
            return price;
        }
        else if (foodName == "Kodi Vepudu") {
            price = 219;
            return price;
        }
        else if (foodName == "Royyala Vepudu") {
            price = 239;
            return price;
        }
        else if (foodName == "Ragi Mudde") {
            price = 74;
            return price;
        }
        else if (foodName == "Jolada Rotti") {
            price = 69;
            return price;
        }
        else if (foodName == "Ennegayi") {
            price = 134;
            return price;
        }
        else if (foodName == "Badnekai Palya") {
            price = 114;
            return price;
        }
        else if (foodName == "Yennegai Masala") {
            price = 144;
            return price;
        }
        else if (foodName == "Shenga Chutney") {
            price = 64;
            return price;
        }
        else if (foodName == "Hurali Saaru") {
            price = 104;
            return price;
        }
        else if (foodName == "Bassaru") {
            price = 114;
            return price;
        }
        else if (foodName == "Akkihitti") {
            price = 89;
            return price;
        }
        else if (foodName == "Kalu Pallya") {
            price = 119;
            return price;
        }
        else if (foodName == "Andhra Meals") {
            price = 174;
            return price;
        }
        else if (foodName == "North Karnataka Meals") {
            price = 164;
            return price;
        }
        else if (foodName == "Pulihora") {
            price = 94;
            return price;
        }
        else if (foodName == "Tomato Pappu") {
            price = 104;
            return price;
        }
        else if (foodName == "Bendakaya Fry") {
            price = 114;
            return price;
        }
        else if (foodName == "Gutthi Vankaya") {
            price = 134;
            return price;
        }
        else if (foodName == "Andhra Mutton Curry") {
            price = 234;
            return price;
        }
        else if (foodName == "Natu Kodi Pulusu") {
            price = 224;
            return price;
        }
        else if (foodName == "Ulavacharu") {
            price = 124;
            return price;
        }
        else if (foodName == "Ragi Sangati") {
            price = 84;
            return price;
        }
        else if (foodName == "Jonna Rotti") {
            price = 74;
            return price;
        }
        else if (foodName == "Mirchi Bajji Andhra") {
            price = 64;
            return price;
        }
        else if (foodName == "Punugulu") {
            price = 74;
            return price;
        }
        else if (foodName == "Chekkalu") {
            price = 54;
            return price;
        }
        else if (foodName == "Sakinalu") {
            price = 94;
            return price;
        }
        else if (foodName == "Kharabath") {
            price = 84;
            return price;
        }
        else if (foodName == "Kesari Bath") {
            price = 74;
            return price;
        }
        else if (foodName == "Bisi Bele Bath") {
            price = 114;
            return price;
        }
        else if (foodName == "Avarekai Palya") {
            price = 124;
            return price;
        }
        else if (foodName == "Majjige Huli") {
            price = 104;
            return price;
        }
        else if (foodName == "Andhra Fish Fry") {
            price = 214;
            return price;
        }
        else if (foodName == "Korameenu Fry") {
            price = 244;
            return price;
        }
        else if (foodName == "Kunda") {
            price = 84;
            return price;
        }
        else if (foodName == "Dharwad Peda") {
            price = 94;
            return price;
        }
        else if (foodName == "Obbattu") {
            price = 74;
            return price;
        }
        else if (foodName == "Shenga Holige") {
            price = 84;
            return price;
        }
        else if (foodName == "Karadantu") {
            price = 104;
            return price;
        }
        else if (foodName == "Chitranna") {
            price = 94;
            return price;
        }
        else if (foodName == "Mosaranna") {
            price = 84;
            return price;
        }
        else if (foodName == "Sambar Rice") {
            price = 94;
            return price;
        }
        else if (foodName == "Rasam Rice") {
            price = 84;
            return price;
        }
        else if (foodName == "Andhra Chicken Fry") {
            price = 204;
            return price;
        }
        else if (foodName == "Mutton Sukka") {
            price = 234;
            return price;
        }
        else if (foodName == "Jolada Rotti Meals") {
            price = 174;
            return price;
        }
        else if (foodName == "Ragi Mudde Meals") {
            price = 164;
            return price;
        }
        else {
            System.out.println("Food not found");
        }

        return price;
    }

    public static double search(String foodName , int quantity) {

        double price = 0 ;

        if (foodName == "Andhra Chicken Biryani") {
            price = 189 * quantity;
            return price;
        }
        else if (foodName == "Andhra Veg Biryani") {
            price = 164 * quantity;
            return price;
        }
        else if (foodName == "Gongura Chicken") {
            price = 214 * quantity;
            return price;
        }
        else if (foodName == "Gongura Mutton") {
            price = 244 * quantity;
            return price;
        }
        else if (foodName == "Andhra Fish Curry") {
            price = 204 * quantity;
            return price;
        }
        else if (foodName == "Pesarattu") {
            price = 84 * quantity;
            return price;
        }
        else if (foodName == "Upma Pesarattu") {
            price = 94 * quantity;
            return price;
        }
        else if (foodName == "Andhra Chilli Chicken") {
            price = 194 * quantity;
            return price;
        }
        else if (foodName == "Kodi Vepudu") {
            price = 219 * quantity;
            return price;
        }
        else if (foodName == "Royyala Vepudu") {
            price = 239 * quantity;
            return price;
        }
        else if (foodName == "Ragi Mudde") {
            price = 74 * quantity;
            return price;
        }
        else if (foodName == "Jolada Rotti") {
            price = 69 * quantity;
            return price;
        }
        else if (foodName == "Ennegayi") {
            price = 134 * quantity;
            return price;
        }
        else if (foodName == "Badnekai Palya") {
            price = 114 * quantity;
            return price;
        }
        else if (foodName == "Yennegai Masala") {
            price = 144 * quantity;
            return price;
        }
        else if (foodName == "Shenga Chutney") {
            price = 64 * quantity;
            return price;
        }
        else if (foodName == "Hurali Saaru") {
            price = 104 * quantity;
            return price;
        }
        else if (foodName == "Bassaru") {
            price = 114 * quantity;
            return price;
        }
        else if (foodName == "Akkihitti") {
            price = 89 * quantity;
            return price;
        }
        else if (foodName == "Kalu Pallya") {
            price = 119 * quantity;
            return price;
        }
        else if (foodName == "Andhra Meals") {
            price = 174 * quantity;
            return price;
        }
        else if (foodName == "North Karnataka Meals") {
            price = 164 * quantity;
            return price;
        }
        else if (foodName == "Pulihora") {
            price = 94 * quantity;
            return price;
        }
        else if (foodName == "Tomato Pappu") {
            price = 104 * quantity;
            return price;
        }
        else if (foodName == "Bendakaya Fry") {
            price = 114 * quantity;
            return price;
        }
        else if (foodName == "Gutthi Vankaya") {
            price = 134 * quantity;
            return price;
        }
        else if (foodName == "Andhra Mutton Curry") {
            price = 234 * quantity;
            return price;
        }
        else if (foodName == "Natu Kodi Pulusu") {
            price = 224 * quantity;
            return price;
        }
        else if (foodName == "Ulavacharu") {
            price = 124 * quantity;
            return price;
        }
        else if (foodName == "Ragi Sangati") {
            price = 84 * quantity;
            return price;
        }
        else if (foodName == "Jonna Rotti") {
            price = 74 * quantity;
            return price;
        }
        else if (foodName == "Mirchi Bajji Andhra") {
            price = 64 * quantity;
            return price;
        }
        else if (foodName == "Punugulu") {
            price = 74 * quantity;
            return price;
        }
        else if (foodName == "Chekkalu") {
            price = 54 * quantity;
            return price;
        }
        else if (foodName == "Sakinalu") {
            price = 94 * quantity;
            return price;
        }
        else if (foodName == "Kharabath") {
            price = 84 * quantity;
            return price;
        }
        else if (foodName == "Kesari Bath") {
            price = 74 * quantity;
            return price;
        }
        else if (foodName == "Bisi Bele Bath") {
            price = 114 * quantity;
            return price;
        }
        else if (foodName == "Avarekai Palya") {
            price = 124 * quantity;
            return price;
        }
        else if (foodName == "Majjige Huli") {
            price = 104 * quantity;
            return price;
        }
        else if (foodName == "Andhra Fish Fry") {
            price = 214 * quantity;
            return price;
        }
        else if (foodName == "Korameenu Fry") {
            price = 244 * quantity;
            return price;
        }
        else if (foodName == "Kunda") {
            price = 84 * quantity;
            return price;
        }
        else if (foodName == "Dharwad Peda") {
            price = 94 * quantity;
            return price;
        }
        else if (foodName == "Obbattu") {
            price = 74 * quantity;
            return price;
        }
        else if (foodName == "Shenga Holige") {
            price = 84 * quantity;
            return price;
        }
        else if (foodName == "Karadantu") {
            price = 104 * quantity;
            return price;
        }
        else if (foodName == "Chitranna") {
            price = 94 * quantity;
            return price;
        }
        else if (foodName == "Mosaranna") {
            price = 84 * quantity;
            return price;
        }
        else if (foodName == "Sambar Rice") {
            price = 94 * quantity;
            return price;
        }
        else if (foodName == "Rasam Rice") {
            price = 84 * quantity;
            return price;
        }
        else if (foodName == "Andhra Chicken Fry") {
            price = 204 * quantity;
            return price;
        }
        else if (foodName == "Mutton Sukka") {
            price = 234 * quantity;
            return price;
        }
        else if (foodName == "Jolada Rotti Meals") {
            price = 174 * quantity;
            return price;
        }
        else if (foodName == "Ragi Mudde Meals") {
            price = 164 * quantity;
            return price;
        }
        else {
            System.out.println("Food not found");
        }

        return price;
    }
	}
