class Refrigerator{
static boolean isOn;
static boolean power(){
if(isOn==false){
isOn=true;
System.out.println("refrigerator is started");
}else if(isOn==true){
isOn=false;
System.out.println("refrigerator stopped");
}
return isOn;
}
}