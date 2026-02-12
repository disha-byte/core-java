class Mixer{
static boolean isOn;
static boolean power(){
if(isOn==false){
isOn=true;
System.out.println("mixer is started");
}else if(isOn==true){
isOn=false;
System.out.println("mixer is stopped");
}
return isOn;
}
}