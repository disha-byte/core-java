/*class BigDaddy{

	int bigDaddyId;
	String bigDaddyName;
	String location;
	int tables;
	String owner;
	String type;
	double entryFee;
	int rating;

	Casino casino;

	public void getCasinoDetails(){

		System.out.println("BigDaddy Id: "+this.bigDaddyId);
		System.out.println("BigDaddy Name: "+this.bigDaddyName);
		System.out.println("Location: "+this.location);
		System.out.println("Tables: "+this.tables);
		System.out.println("Owner: "+this.owner);
		System.out.println("Type: "+this.type);
		System.out.println("Entry Fee: "+this.entryFee);
		System.out.println("Rating: "+this.rating);

		this.casino.getCasinoDetails();

		System.out.println("------------------------------------");
	}
}*/
class BigDaddy {

	int id;
	String name;
	String reputation;
	Cassino cassino;

	public BigDaddy(int id , String name , String reputation , cassino) {
		this.id = id;
		this.name = name;
		this.reputation;
		this.cassino = cassino;
	}
	
	public void displayBigDaddyInfo() {
	
		System.out.println("ID is : " + this.id);
		System.out.println("Name : " + this.name);
		System.out.println("Reputation is : " + this.reputation);
		this.cassino.displayCassinoInfo();
		System.out.println("-------------------------------------------");
	
	
	}
}