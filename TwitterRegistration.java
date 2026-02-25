class TwitterRegistration {

    public static void main(String[] args) {

        register("disha", "dishs@gmail.com", "disha@123");
        register("disha", "disha@gmail.com", "disha@123", "India");
    }

    public static void register(String username, String email, String password) {

        if(username != null && email != null && password != null) {
            System.out.println("\nTwitter Registration - Basic");
            System.out.println("Username: " + username);
            System.out.println("Email: " + email);
            System.out.println("Password: " + password);
            System.out.println("Account Created Successfully!");
        } else {
            System.out.println("Registration Failed!");
        }
    }

    public static void register(String username, String email, String password, String country) {

        if(username != null && email != null && password != null && country != null) {
            System.out.println("\nTwitter Registration - With Country");
            System.out.println("Username: " + username);
            System.out.println("Email: " + email);
            System.out.println("Password: " + password);
            System.out.println("Country: " + country);
            System.out.println("Account Created Successfully!");
        } else {
            System.out.println("Registration Failed!");
        }
    }
}