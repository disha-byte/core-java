class LinkedInRegistration {

    public static void main(String[] args) {

        register("disha", "disha@gmail.com", "disha@123");
        register("disha", "disha@gmail.com", "disha@123", "Software Engineer");
    }

    public static void register(String name, String email, String password) {

        if(name != null && email != null && password != null) {
            System.out.println("\nLinkedIn Registration - Basic");
            System.out.println("Name: " + name);
            System.out.println("Email: " + email);
            System.out.println("Password: " + password);
            System.out.println("Profile Created Successfully!");
        } else {
            System.out.println("Registration Failed!");
        }
    }

    public static void register(String name, String email, String password, String jobTitle) {

        if(name != null && email != null && password != null && jobTitle != null) {
            System.out.println("\nLinkedIn Registration - With Job Title");
            System.out.println("Name: " + name);
            System.out.println("Email: " + email);
            System.out.println("Password: " + password);
            System.out.println("Job Title: " + jobTitle);
            System.out.println("Profile Created Successfully!");
        } else {
            System.out.println("Registration Failed!");
        }
    }
}