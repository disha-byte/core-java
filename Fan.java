class Fan{
static boolean isOn;
static boolean switchFan(){
    if(isOn){
	isOn=true;
	System.out.println("fan is ON");
	}else {
	isOn=false;
	System.out.println("fan is OFF");
	}
	return isOn;
	}
	}