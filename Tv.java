class Tv{
static boolean isOn;
static boolean power(){
if (isOn){
isOn=true;
System.out.println("the tv is on");
}else {
isOn=false;
System.out.println("the tv is off");
}
return isOn;
}
}
