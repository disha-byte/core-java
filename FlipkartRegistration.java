class FlipkartRegistration {

    public static void main(String[] args) {

        register("disha", "disha@gmail.com", "disha@123");
        register("disha", "disha@gmail.com", "disha@123", 560001);
    }

    public static void register(String name, String email, String password) {

        if(name != null && email != null && password != null) {
            System.out.println("\nFlipkart Registration - Basic");
            System.out.println("Name: " + name);
            System.out.println("Email: " + email);
            System.out.println("Password: " + password);
            System.out.println("Account Created Successfully!");
        } else {
            System.out.println("Registration Failed!");
        }
    }

    public static void register(String name, String email, String password, int pincode) {

        if(name != null && email != null && password != null && pincode != 0) {
            System.out.println("\nFlipkart Registration - With Pincode");
            System.out.println("Name: " + name);
            System.out.println("Email: " + email);
            System.out.println("Password: " + password);
            System.out.println("Pincode: " + pincode);
            System.out.println("Account Created Successfully!");
        } else {
            System.out.println("Registration Failed!");
        }
    }
}