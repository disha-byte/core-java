class ElectricCar{
    static boolean isStarted;
	static boolean startOrStop(){
	    if(isStarted==false){
		   isStarted=true;
		   System.out.println("The electric car is started");
		   }
		   else if(isStarted==true){
		   isStarted=false;
		   System.out.println("the electric car is stopped");
		   }
		   return isStarted;
		   }
		   }