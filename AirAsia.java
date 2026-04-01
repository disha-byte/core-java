class AirAsia {
	
	private String passengers[] = new String[30];   
	int index;
	
	public boolean addPassenger(String passenger){
		boolean isPassengerAdded = false;
		
		if(passenger != null && !passenger.isEmpty()){
		
		passengers[index] = passenger;
		index++;
		
		isPassengerAdded = true;
		
	}
	else{
		System.out.println(passenger+ "Passenger name not found!!");
	}
	
	return isPassengerAdded;
	}
	
	public void getPassengers(){
		for(String passenger : passengers){
			System.out.println(passenger);
		}
	}
	public String getPassengersByIndex(int index){
	   String passenger = null;
	   if(index < passengers.length){
		   passenger = passengers[index];
	   }
	   else{
		   System.out.println("Invalid index value "+index);
	   }
	   return passenger;
   }
   
   public int getIndexByPasenger(String pasenger){
	   int ind =0;
	   for (String passenger : passengers){
		   System.out.println(passenger);
		   if(passenger==passenger){
			   return ind;
		   }
		   ind++;
	   }
	   return ind;
	}
	public boolean updatePassenger(String existingPassenger , String updatedPassenger){
		boolean isPassengerUpdated= false;
		//for (String passengerName: passengers){
			for(int index=0; index<passenger.length; index++){
				if(updatedPassenger!=null && !updatePassenger.isEmpty()){
			if(passenger[index] == existingPassenger){
				passenger[index] = updatedPassenger;
				isPassengerUpdated=true;
			}
			}
		}
		if(isPassengerUpdated==false){
			System.out.println(existingPassenger+"not found");
			}
			return isPassengerUpdated;
				
}
	}	 
	
