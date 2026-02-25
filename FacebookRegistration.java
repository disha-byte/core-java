class FacebookRegistration {

    public static void main(String[] args) {

        register("Disha AJ", "disha@gmail.com", "Disha@123");
        register("Disha AJ", "disha@gmail.com", "Disha@123", 9876543210L);
    }

    public static void register(String name, String email, String password) {

        if(name != null && email != null && password != null) {
            System.out.println("\nFacebook Registration - Basic");
            System.out.println("Name: " + name);
            System.out.println("Email: " + email);
            System.out.println("Password: " + password);
            System.out.println("Account Created Successfully!");
        } else {
            System.out.println("Registration Failed!");
        }
    }

    public static void register(String name, String email, String password, long mobile) {

        if(name != null && email != null && password != null && mobile != 0) {
            System.out.println("\nFacebook Registration - With Mobile");
            System.out.println("Name: " + name);
            System.out.println("Email: " + email);
            System.out.println("Password: " + password);
            System.out.println("Mobile: " + mobile);
            System.out.println("Account Created Successfully!");
        } else {
            System.out.println("Registration Failed!");
        }
    }
}