class Ticket{
	String passengerName;
	static int ticketNo=5000;
	
	Ticket(String passengerName){
		
		this.passengerName=passengerName;
	}
	
	void displayTicket(){
		System.out.println("Ticket No: "+ticketNo++ +" Passenger: "+passengerName);
	}
	
	public static void main(String args[]){
		Ticket t1 = new Ticket("Vamika");
		Ticket t2 = new Ticket("Raj");
		
		t1.displayTicket();
		t2.displayTicket();
		
	}
}