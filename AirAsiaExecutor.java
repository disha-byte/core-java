class AirAsiaExecutor {
    public static void main(String[] args) {
        AirAsia air = new AirAsia();
        air.addPassenger("	Disha");
        air.addPassenger("kavya");
        air.addPassenger("Rakshitha");
        air.addPassenger("Sneha");
        air.addPassenger("bhagya ");
        air.addPassenger("Amulya");
        air.addPassenger("Nikhitha");
        air.addPassenger("Kavana");
        air.addPassenger("neha");
        air.addPassenger("Adithi");
		air.addPassenger("Asha");
        air.addPassenger("Sanvi");
        air.addPassenger("Siksha");
        air.addPassenger("Prajna");
        air.addPassenger("Manavi");
        air.addPassenger("Divya ");
        air.addPassenger("Diya");
        air.addPassenger("Rithu");
        air.addPassenger("nehal");
		air.addPassenger("riya");
        air.addPassenger("Nehaa");
        air.addPassenger("Rajani");
        air.addPassenger("Swati ");
        air.addPassenger("Harshitha");
        air.addPassenger("Mayuri");
        air.addPassenger("Raksha");
        air.addPassenger("Shivani ");
        air.addPassenger("Trupti");
        air.addPassenger("Manvitha");

        air.getPassengers();
		 String passenger = air.getPassengersByIndex(3);
        System.out.println("Passenger is " + passenger);

        int index = air.getIndexByPasenger("Disha");
        System.out.println("Index is " + index);
		
		boolean updatePassenger("Disha" , "Divya");
		System.out.println("updated passenger"+passenger);
    }
}