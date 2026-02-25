class MedLifePharma {
    static String medicineName;
    static String manufacturer;
    static double price;
    static String expiryDate;
    static String dosage;              
    static boolean isPrescriptionRequired;
    static int stockQuantity;
    static String type;               
    public static boolean createMedicine(String name, String manu,  double p, String expiry,  String dose, boolean prescription, int stock, String t) {
        boolean isMedicineCreated = false;
        boolean isNameValid = false;
        boolean isManufacturerValid = false;
        boolean isPriceValid = false;
        boolean isExpiryValid = false;
        boolean isDosageValid = false;
        boolean isPrescriptionValid = false;
        boolean isStockValid = false;
        boolean isTypeValid = false;
        if (name != null && !name.isEmpty()) {
            medicineName = name;
            isNameValid = true;
        } else {
            System.out.println("Medicine name not valid");
        }

        if (manu != null && !manu.isEmpty()) {
            manufacturer = manu;
            isManufacturerValid = true;
        } else {
            System.out.println("Manufacturer not valid");
        }

        if (p > 0) {
            price = p;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        if (expiry != null && !expiry.isEmpty()) {
            expiryDate = expiry;
            isExpiryValid = true;
        } else {
            System.out.println("Expiry date not valid");
        }

        if (dose != null && !dose.isEmpty()) {
            dosage = dose;
            isDosageValid = true;
        } else {
            System.out.println("Dosage not valid");
        }

        isPrescriptionRequired = prescription;
        isPrescriptionValid = true;

        if (stock >= 0) {
            stockQuantity = stock;
            isStockValid = true;
        } else {
            System.out.println("Stock quantity not valid");
        }

        if (t != null && !t.isEmpty()) {
            type = t;
            isTypeValid = true;
        } else {
            System.out.println("Type not valid");
        }

        if (isNameValid && isManufacturerValid && isPriceValid &&
            isExpiryValid && isDosageValid && isPrescriptionValid &&
            isStockValid && isTypeValid) {

            isMedicineCreated = true;
        }

        return isMedicineCreated;
    }

    public static void getMedicine() {
        System.out.println("Fetching Medicine Details...........");
        System.out.println("Medicine Name : " + medicineName);
        System.out.println("Manufacturer : " + manufacturer);
        System.out.println("Price : " + price);
        System.out.println("Expiry Date : " + expiryDate);
        System.out.println("Dosage : " + dosage);
        System.out.println("Prescription Required : " + isPrescriptionRequired);
        System.out.println("Stock Quantity : " + stockQuantity);
        System.out.println("Type : " + type);
    }
}