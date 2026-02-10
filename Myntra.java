class MyntraRegister {
    /*public static void main(String[] args) {

        String title = "Sign up on Myntra";
         String title = "13678990";
        String otp = "7654";
        String fullName = "disha";
        String email = "dd@gmail.com";
        String password = "4567889";
        boolean agreeTerms = true;
*/
    static void myntraRegister( String title, String title1,String otp, String fullName, String email,String password, boolean agreeTerms){
        System.out.println(title);
        System.out.println(title1);
        System.out.println(otp);
        System.out.println(fullName);
        System.out.println(email);
        System.out.println(password);
        System.out.println("Agree to Terms & Conditions: " + agreeTerms);
    }
	public static void main (String[]register){
		myntraRegister("Sign up on Myntra","13678990","7654","disha","dd@gmail.com","4567889",true);
	}
}