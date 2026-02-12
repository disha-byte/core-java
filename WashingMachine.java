class WashingMachine{
static boolean isOn;
static boolean start(){
if(isOn==false){
isOn=true;
System.out.println("washing machine is started");
}else if(isOn==true){
isOn=false;
System.out.println("washing machine stopped");
}
return isOn;
}
}