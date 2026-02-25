class MedLifePharmaExecutor {
    public static void main(String[] args) {
        boolean createMedicine = MedLifePharma.createMedicine(  "Paracetamol",  "MedLife Pharma Pvt Ltd",  45.0,  "12-2027",  "500mg",   false,   200,   "Tablet"  );
        if(createMedicine) {
            MedLifePharma.getMedicine();
        } else {
            System.out.println("Medicine not created due to invalid details.");
        }
    }
}