class Swiggy{
public static double search(String foodName){
double price=0L;
if(foodName=="Biryani"){
price=100;
return price;
}
else if (foodName=="Veg Biryani"){
price=110;
return price;
}
else if(foodName=="Chicken Biryani"){
price=120;
return price;
}
else if(foodName=="Mutton Biryani"){
price=130;
return price;
}
else if(foodName=="Chicken dum biryani"){
price=140;
return price;
}
else if(foodName=="Mutton dum biryani"){
	price=150;
	return price;
}
else if(foodName=="veg dum biryani"){
	price=160;
	return price;
}
else if(foodName=="paneer biryani"){
	price=170;
	return price;
}
else if(foodName=="mushroom biryani"){
	price=180;
	return price;
}
else if(foodName=="paneer dum biryani"){
	price=190;
	return price;
}
else if(foodName=="mushroom dum biryani"){
	price=200;
	return price;
}
else if(foodName=="Egg biryani"){
	price=210;
	return price;
}
else if(foodName=="Egg fried rice"){
	price=220;
	return price;
}
else if(foodName=="Veg fried rice"){
	price=230;
	return price;
}
else if(foodName=="paneer fried rice"){
	price=240;
	return price;
}
else if(foodName=="mushroom fried rice"){
	price=250;
	return price;
}
else if(foodName=="Chicken fried rice"){
	price=260;
	return price;
}
else if(foodName=="Boneless chicken Biryani"){
	price=270;
	return price;
}
else if(foodName=="Chicken ghee roast"){
	price=280;
	return price;
}
else if(foodName=="Chicken butter masala"){
	price=290;
	return price;
}
else if(foodName=="veg masala"){
	price=300;
	return price;
}
else if(foodName=="chicken kabab"){
	price=310;
	return price;
}
else if(foodName=="chicken lolipop"){
	price=320;
	return price;
}
else if(foodName=="chicken fry"){
	price=330;
	return price;
}
else if(foodName=="chicken munchuriam"){
	price=340;
	return price;
}
else if(foodName=="lemon chicken"){
	price=350;
	return price;
}
else if(foodName=="chicken pepper dry"){
	price=360;
	return price;
}
else if(foodName=="chicken masala"){
	price=370;
	return price;
}
else if(foodName=="egg burji"){
	price=380;
	return price;
}
else if(foodName=="egg masala"){
	price=390;
	return price;
}
else if(foodName=="egg chilli"){
	price=400;
	return price;
}
else if(foodName=="chicken chilli"){
	price=410;
	return price;
}
else if(foodName=="egg pepper dry"){
	price=420;
	return price;
}
else if(foodName=="paneer manchurian"){
	price=430;
	return price;
}
else if(foodName=="paneer pepper dry"){
	price=440;
	return price;
}
else if(foodName=="paneer ghee roast"){
	price=450;
	return price;
}
else if(foodName=="paneer chilli"){
	price=460;
	return price;
}
else if(foodName=="paneer mattar masala"){
	price=470;
	return price;
}
else if(foodName=="paneer butter masala"){
	price=480;
	return price;
}
else if(foodName=="chicken kholapuri"){
	price=490;
	return price;
}
else if(foodName=="veg kholapuri"){
	price=500;
	return price;
}
else if(foodName=="mushroom masala"){
	price=510;
	return price;
}
else if(foodName=="mushroom chilli"){
	price=520;
	return price;
}
else if(foodName=="mushroom pepper dry"){
	price=530;
	return price;
}
else if(foodName=="mushroom manchuriam"){
	price=540;
	return price;
}
else if(foodName=="babycorn manchurian"){
	price=550;
	return price;
}
else if(foodName=="babycorn chilli"){
	price=560;
	return price;
}
else if(foodName=="babycorn pepper dry"){
	price=570;
	return price;
}
else if(foodName=="babycorn masala"){
	price=580;
	return price;
}
else if(foodName=="babycorn 65"){
	price=590;
	return price;
}
else if(foodName=="veg cutlet"){
	price=600;
	return price;
}
else if(foodName=="ghee rice"){
	price=90;
	return price;
}
else if(foodName=="roti"){
	price=80;
	return price;
}
else if(foodName=="butter roti"){
	price=70;
	return price;
}
else if(foodName=="tandoor naan"){
	price=60;
	return price;
}

else{
	System.out.println("food not found");
}
return price;
}
public static double search(String foodName, int quantity){
double price=0L;
if(foodName=="Biryani"){
price = 100 * quantity;
return price;
}
else if (foodName=="Veg Biryani"){
price = 110 * quantity;
return price;
}
else if(foodName=="Chicken Biryani"){
price = 120 * quantity;
return price;
}
else if(foodName=="Mutton Biryani"){
price = 130 * quantity;
return price;
}
else if(foodName=="Chicken dum biryani"){
price = 140 * quantity;
return price;
}
else if(foodName=="Mutton dum biryani"){
	price = 150 * quantity;
	return price;
}
else if(foodName=="veg dum biryani"){
	price = 160 * quantity;
	return price;
}
else if(foodName=="paneer biryani"){
	price = 170 * quantity;
	return price;
}
else if(foodName=="mushroom biryani"){
	price = 180 * quantity;
	return price;
}
else if(foodName=="paneer dum biryani"){
	price = 190 * quantity;
	return price;
}
else if(foodName=="mushroom dum biryani"){
	price = 200 * quantity;
	return price;
}
else if(foodName=="Egg biryani"){
	price = 210 * quantity;
	return price;
}
else if(foodName=="Egg fried rice"){
	price = 220 * quantity;
	return price;
}
else if(foodName=="Veg fried rice"){
	price = 230 * quantity;
	return price;
}
else if(foodName=="paneer fried rice"){
	price = 240 * quantity;
	return price;
}
else if(foodName=="mushroom fried rice"){
	price = 250 * quantity;
	return price;
}
else if(foodName=="Chicken fried rice"){
	price = 260 * quantity;
	return price;
}
else if(foodName=="Boneless chicken Biryani"){
	price = 270 * quantity;
	return price;
}
else if(foodName=="Chicken ghee roast"){
	price = 280 * quantity;
	return price;
}
else if(foodName=="Chicken butter masala"){
	price = 290 * quantity;
	return price;
}
else if(foodName=="veg masala"){
	price = 300 * quantity;
	return price;
}
else if(foodName=="chicken kabab"){
	price = 310 * quantity;
	return price;
}
else if(foodName=="chicken lolipop"){
	price = 320 * quantity;
	return price;
}
else if(foodName=="chicken fry"){
	price = 330 * quantity;
	return price;
}
else if(foodName=="chicken munchuriam"){
	price = 340 * quantity;
	return price;
}
else if(foodName=="lemon chicken"){
	price = 350 * quantity;
	return price;
}
else if(foodName=="chicken pepper dry"){
	price = 360 * quantity;
	return price;
}
else if(foodName=="chicken masala"){
	price = 370 * quantity;
	return price;
}
else if(foodName=="egg burji"){
	price = 380 * quantity;
	return price;
}
else if(foodName=="egg masala"){
	price = 390 * quantity;
	return price;
}
else if(foodName=="egg chilli"){
	price = 400 * quantity;
	return price;
}
else if(foodName=="chicken chilli"){
	price = 410 * quantity;
	return price;
}
else if(foodName=="egg pepper dry"){
	price = 420 * quantity;
	return price;
}
else if(foodName=="paneer manchurian"){
	price = 430 * quantity;
	return price;
}
else if(foodName=="paneer pepper dry"){
	price = 440 * quantity;
	return price;
}
else if(foodName=="paneer ghee roast"){
	price = 450 * quantity;
	return price;
}
else if(foodName=="paneer chilli"){
	price = 460 * quantity;
	return price;
}
else if(foodName=="paneer mattar masala"){
	price = 470 * quantity;
	return price;
}
else if(foodName=="paneer butter masala"){
	price = 480 * quantity;
	return price;
}
else if(foodName=="chicken kholapuri"){
	price = 490 * quantity;
	return price;
}
else if(foodName=="veg kholapuri"){
	price = 500 * quantity;
	return price;
}
else if(foodName=="mushroom masala"){
	price = 510 * quantity;
	return price;
}
else if(foodName=="mushroom chilli"){
	price = 520 * quantity;
	return price;
}
else if(foodName=="mushroom pepper dry"){
	price = 530 * quantity;
	return price;
}
else if(foodName=="mushroom manchuriam"){
	price = 540 * quantity;
	return price;
}
else if(foodName=="babycorn manchurian"){
	price = 550 * quantity;
	return price;
}
else if(foodName=="babycorn chilli"){
	price = 560 * quantity;
	return price;
}
else if(foodName=="babycorn pepper dry"){
	price = 570 * quantity;
	return price;
}
else if(foodName=="babycorn masala"){
	price = 580 * quantity;
	return price;
}
else if(foodName=="babycorn 65"){
	price = 590 * quantity;
	return price;
}
else if(foodName=="veg cutlet"){
	price = 600 * quantity;
	return price;
}
else if(foodName=="ghee rice"){
	price = 90 * quantity;
	return price;
}
else if(foodName=="roti"){
	price = 80 * quantity;
	return price;
}
else if(foodName=="butter roti"){
	price = 70 * quantity;
	return price;
}
else if(foodName=="tandoor naan"){
	price = 60 * quantity;
	return price;
}

else{
	System.out.println("food not found");
}
return price;
}
}
