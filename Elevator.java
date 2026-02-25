class Elevator {
    static String brand;
    static int capacity;          
    static int currentFloor;
    static int maxFloor;
    static boolean isWorking;
    static double speed;          
    static String buildingName;
    public static boolean createElevator(String b, int cap, int current,int max, boolean working,double spd, String building) {
        boolean isElevatorCreated = false;
        boolean isBrandValid = false;
        boolean isCapacityValid = false;
        boolean isCurrentFloorValid = false;
        boolean isMaxFloorValid = false;
        boolean isWorkingValid = false;
        boolean isSpeedValid = false;
        boolean isBuildingValid = false;

        if (b != null && !b.isEmpty()) {
            brand = b;
            isBrandValid = true;
        } else {
            System.out.println("Brand not valid");
        }

        if (cap > 0) {
            capacity = cap;
            isCapacityValid = true;
        } else {
            System.out.println("Capacity not valid");
        }

        if (current >= 0) {
            currentFloor = current;
            isCurrentFloorValid = true;
        } else {
            System.out.println("Current floor not valid");
        }

        if (max > 0 && max >= current) {
            maxFloor = max;
            isMaxFloorValid = true;
        } else {
            System.out.println("Max floor not valid");
        }

        isWorking = working;
        isWorkingValid = true;

        if (spd > 0) {
            speed = spd;
            isSpeedValid = true;
        } else {
            System.out.println("Speed not valid");
        }

        if (building != null && !building.isEmpty()) {
            buildingName = building;
            isBuildingValid = true;
        } else {
            System.out.println("Building name not valid");
        }

        if (isBrandValid && isCapacityValid && isCurrentFloorValid &&
            isMaxFloorValid && isWorkingValid &&
            isSpeedValid && isBuildingValid) {

            isElevatorCreated = true;
        }

        return isElevatorCreated;
    }

    public static void getElevatorDetails() {
        System.out.println("Fetching Elevator Details...........");
        System.out.println("Brand : " + brand);
        System.out.println("Capacity : " + capacity + " persons");
        System.out.println("Current Floor : " + currentFloor);
        System.out.println("Max Floor : " + maxFloor);
        System.out.println("Working Status : " + isWorking);
        System.out.println("Speed : " + speed + " m/s");
        System.out.println("Building Name : " + buildingName);
    }
}