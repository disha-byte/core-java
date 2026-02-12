class Ac{
static boolean isOn;
static boolean power(){
if (isOn){
isOn=true;
System.out.println("the AC is on");
}else {
isOn=false;
System.out.println("the AC is off");
}
return isOn;
}
}