class Light{
static boolean isOn;
static boolean switchLight(){
if(isOn){
isOn=true;
System.out.println("light is on");
}else {
isOn=false;
System.out.println("light is off");
}
return isOn;
}

}