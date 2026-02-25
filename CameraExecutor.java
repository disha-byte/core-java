class CameraExecutor {
    public static void main(String[] args) {
        boolean createCamera = Camera.createCamera("Canon", "EOS 1500D", 45999.0, 24, "Wide Angle", "Black",  true,true,1200, 475.5 );
        Camera.getCameraDetails();
    }
}