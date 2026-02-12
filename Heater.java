class Heater{
static boolean isOn;
static boolean power(){
if(isOn==false){
isOn=true;
System.out.println("heater is started");
}else if(isOn==true){
isOn=false;
System.out.println("heater stopped");
}
return isOn;
}
}