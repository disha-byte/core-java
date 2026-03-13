class CoffeeRunner {

    public static void main(String[] args) {

        System.out.println("-----------Default Constructor Coffee-----------\n");

        Coffee c1 = new Coffee(); c1.brand="Nescafe"; c1.price=120; System.out.println(c1.brand+" "+c1.price);
        Coffee c2 = new Coffee(); c2.brand="Bru"; c2.price=110; System.out.println(c2.brand+" "+c2.price);
        Coffee c3 = new Coffee(); c3.brand="Starbucks"; c3.price=350; System.out.println(c3.brand+" "+c3.price);
        Coffee c4 = new Coffee(); c4.brand="CCD"; c4.price=250; System.out.println(c4.brand+" "+c4.price);
        Coffee c5 = new Coffee(); c5.brand="Davidoff"; c5.price=500; System.out.println(c5.brand+" "+c5.price);
        Coffee c6 = new Coffee(); c6.brand="Nescafe Gold"; c6.price=300; System.out.println(c6.brand+" "+c6.price);
        Coffee c7 = new Coffee(); c7.brand="Lavazza"; c7.price=450; System.out.println(c7.brand+" "+c7.price);
        Coffee c8 = new Coffee(); c8.brand="Blue Tokai"; c8.price=420; System.out.println(c8.brand+" "+c8.price);
        Coffee c9 = new Coffee(); c9.brand="Sleepy Owl"; c9.price=380; System.out.println(c9.brand+" "+c9.price);
        Coffee c10 = new Coffee(); c10.brand="Rage"; c10.price=340; System.out.println(c10.brand+" "+c10.price);
        Coffee c11 = new Coffee(); c11.brand="Colombian"; c11.price=360; System.out.println(c11.brand+" "+c11.price);
        Coffee c12 = new Coffee(); c12.brand="Arabica"; c12.price=400; System.out.println(c12.brand+" "+c12.price);
        Coffee c13 = new Coffee(); c13.brand="Robusta"; c13.price=280; System.out.println(c13.brand+" "+c13.price);
        Coffee c14 = new Coffee(); c14.brand="Costa"; c14.price=320; System.out.println(c14.brand+" "+c14.price);
        Coffee c15 = new Coffee(); c15.brand="Barista"; c15.price=290; System.out.println(c15.brand+" "+c15.price);
        Coffee c16 = new Coffee(); c16.brand="Classic"; c16.price=200; System.out.println(c16.brand+" "+c16.price);
        Coffee c17 = new Coffee(); c17.brand="Strong"; c17.price=210; System.out.println(c17.brand+" "+c17.price);
        Coffee c18 = new Coffee(); c18.brand="Premium"; c18.price=430; System.out.println(c18.brand+" "+c18.price);
        Coffee c19 = new Coffee(); c19.brand="Italian"; c19.price=390; System.out.println(c19.brand+" "+c19.price);
        Coffee c20 = new Coffee(); c20.brand="French"; c20.price=410; System.out.println(c20.brand+" "+c20.price);
        Coffee c21 = new Coffee(); c21.brand="Dark Roast"; c21.price=370; System.out.println(c21.brand+" "+c21.price);
        Coffee c22 = new Coffee(); c22.brand="Light Roast"; c22.price=330; System.out.println(c22.brand+" "+c22.price);
        Coffee c23 = new Coffee(); c23.brand="Mocha"; c23.price=350; System.out.println(c23.brand+" "+c23.price);
        Coffee c24 = new Coffee(); c24.brand="Caramel"; c24.price=360; System.out.println(c24.brand+" "+c24.price);
        Coffee c25 = new Coffee(); c25.brand="Vanilla"; c25.price=340; System.out.println(c25.brand+" "+c25.price);


        System.out.println("\n-----------Parameterized Constructor Coffee-----------");

        Coffee p1 = new Coffee("Nescafe",120); System.out.println(p1.brand+" "+p1.price);
        Coffee p2 = new Coffee("Bru",110); System.out.println(p2.brand+" "+p2.price);
        Coffee p3 = new Coffee("Starbucks",350); System.out.println(p3.brand+" "+p3.price);
        Coffee p4 = new Coffee("CCD",250); System.out.println(p4.brand+" "+p4.price);
        Coffee p5 = new Coffee("Davidoff",500); System.out.println(p5.brand+" "+p5.price);
        Coffee p6 = new Coffee("Nescafe Gold",300); System.out.println(p6.brand+" "+p6.price);
        Coffee p7 = new Coffee("Lavazza",450); System.out.println(p7.brand+" "+p7.price);
        Coffee p8 = new Coffee("Blue Tokai",420); System.out.println(p8.brand+" "+p8.price);
        Coffee p9 = new Coffee("Sleepy Owl",380); System.out.println(p9.brand+" "+p9.price);
        Coffee p10 = new Coffee("Rage",340); System.out.println(p10.brand+" "+p10.price);
        Coffee p11 = new Coffee("Colombian",360); System.out.println(p11.brand+" "+p11.price);
        Coffee p12 = new Coffee("Arabica",400); System.out.println(p12.brand+" "+p12.price);
        Coffee p13 = new Coffee("Robusta",280); System.out.println(p13.brand+" "+p13.price);
        Coffee p14 = new Coffee("Costa",320); System.out.println(p14.brand+" "+p14.price);
        Coffee p15 = new Coffee("Barista",290); System.out.println(p15.brand+" "+p15.price);
        Coffee p16 = new Coffee("Classic",200); System.out.println(p16.brand+" "+p16.price);
        Coffee p17 = new Coffee("Strong",210); System.out.println(p17.brand+" "+p17.price);
        Coffee p18 = new Coffee("Premium",430); System.out.println(p18.brand+" "+p18.price);
        Coffee p19 = new Coffee("Italian",390); System.out.println(p19.brand+" "+p19.price);
        Coffee p20 = new Coffee("French",410); System.out.println(p20.brand+" "+p20.price);
        Coffee p21 = new Coffee("Dark Roast",370); System.out.println(p21.brand+" "+p21.price);
        Coffee p22 = new Coffee("Light Roast",330); System.out.println(p22.brand+" "+p22.price);
        Coffee p23 = new Coffee("Mocha",350); System.out.println(p23.brand+" "+p23.price);
        Coffee p24 = new Coffee("Caramel",360); System.out.println(p24.brand+" "+p24.price);
        Coffee p25 = new Coffee("Vanilla",340); System.out.println(p25.brand+" "+p25.price);

    }
}