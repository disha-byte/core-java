class FacebookRegister {
    static void facebookRegister(String heading, String firstname,String surname,long mobile,String newpass, String dob,String gender,String signup){
	/*public static void main(String[] args) {
        String heading = "Create a new account";
        String firstname = "Disha ";
        String surname = "A J";
        long mobile = 7259656391L;
        String newpass = "disha@310804";
        String dob = "31aug2004";
        String gender = "Female";
        String signup = "Sign Up";*/
	

        System.out.println(heading);
        System.out.println(firstname);
        System.out.println(surname);
        System.out.println(mobile);
        System.out.println(newpass);
        System.out.println(dob);
        System.out.println(gender);
        System.out.println(signup);
    }
	public static void main(String[] Register){
	    facebookRegister("create an account","Disha ","A J",7259656391L,"disha@310804", "31aug2004","Female", "Sign Up");
}		
}