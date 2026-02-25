class ElevatorExecutor {
    public static void main(String[] args) {
        boolean createElevator = Elevator.createElevator(   "Otis",   10,   2,   12,   true,   1.5,
   "Skyline Apartments");
        if(createElevator) {
            Elevator.getElevatorDetails();
        } else {
            System.out.println("Elevator not created due to invalid details.");
        }
    }
}