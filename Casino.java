/*class Casino{

	int casinoId;
	String casinoName;
	String gameType;
	int machines;
	String manager;
	String country;
	double jackpot;
	int staff;

	public void getCasinoDetails(){

		System.out.println("Casino Id: "+this.casinoId);
		System.out.println("Casino Name: "+this.casinoName);
		System.out.println("Game Type: "+this.gameType);
		System.out.println("Machines: "+this.machines);
		System.out.println("Manager: "+this.manager);
		System.out.println("Country: "+this.country);
		System.out.println("Jackpot: "+this.jackpot);
		System.out.println("Staff: "+this.staff);
	}
}*/

class Cassino {

	int id;
	String location;
	String gamesAvailable;
	int revenue;

	public Cassino(int id , String location , String gamesAvailable , int revenue) {
		this.id = id;
		this.location = location;
		this.gamesAvailable = gamesAvailable;
		this.revenue = revenue;
	}
	
	public void displayCassinoInfo() {
		System.out.println("Id is : " + this.id);
		System.out.println("Location is : " + this.location);
		System.out.println("Games available : " + this.gamesAvailable);
		System.out.println("Revenue : " + this.revenue);
	}
}