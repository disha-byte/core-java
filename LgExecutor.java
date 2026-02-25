class LgExecutor {
    public static void main(String[] args) {
        boolean createRefrigerator = Lg.createRefrigerator("LG","GL-T292RPZX",32999.0,260,"Silver", 2, true, true, "4 Star", 48.5);
        if(createRefrigerator) {
            Lg.getRefrigeratorDetails();
        } else {
            System.out.println("Refrigerator not created due to invalid details.");
        }
    }
}