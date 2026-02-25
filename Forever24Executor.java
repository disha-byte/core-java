class Forever24Executor {
    public static void main(String[] args) {
        boolean createCloth = Forever24.createCloth( "Forever24", "T-Shirt", "M",   "Black",   1499.0,   "Cotton",   "Women",   "Printed",   true,   50,   20.0,   "India" );
        if(createCloth) {
            Forever24.getCloth();
        } else {
            System.out.println("Cloth not created due to invalid details.");
        }
    }
}