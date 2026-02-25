class AmazonRegistration {

    public static void main(String[] args) {

        register("Disha", "disha@gmail.com", "Disha@123");
        register("Disha", "disha@gmail.com", "Disha@123", "Bangalore");
    }

    public static void register(String name, String email, String password) {

        if(name != null && email != null && password != null) {
            System.out.println("\nAmazon Registration - Basic");
            System.out.println("Name: " + name);
            System.out.println("Email: " + email);
            System.out.println("Password: " + password);
            System.out.println("Account Created Successfully!");
        } else {
            System.out.println("Registration Failed!");
        }
    }

    public static void register(String name, String email, String password, String address) {

        if(name != null && email != null && password != null && address != null) {
            System.out.println("\nAmazon Registration - With Address");
            System.out.println("Name: " + name);
            System.out.println("Email: " + email);
            System.out.println("Password: " + password);
            System.out.println("Address: " + address);
            System.out.println("Account Created Successfully!");
        } else {
            System.out.println("Registration Failed!");
        }
    }
}