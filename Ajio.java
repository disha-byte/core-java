class AjioRegister {
    /*public static void main(String[] args) {

        String title = "Join AJIO";
        String mobile = "7259656391";
        String otp = "7890";
        String fullName = "Disha";
        String email = "dd@gmail.com";
        String password = "9877654";
        boolean subscribeOffers = true;*/
		static void ajioRegister(String title, String mobile,String otp,String fullName,String email, String password , boolean subscribeOffers){

        System.out.println(title);
        System.out.println(mobile);
        System.out.println(otp);
        System.out.println(fullName);
        System.out.println(email);
        System.out.println(password);
        System.out.println("Subscribe to Offers: " + subscribeOffers);
    }
	public static void main(String[] register){
		ajioRegister("Join AJIO","7259656391","7890","Disha","dd@gmail.com", "9877654",true);
	}
}