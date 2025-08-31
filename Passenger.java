class Passenger{
	String name;
	int age;
	String seatType;
	
	static int totalPassengersBooked = 0;
	
	Passenger(String name, int age){
		totalPassengersBooked++;
		
		this.name=name;
		this.age=age;
		
		this.seatType="General";
	}
	Passenger(String name,int age,String seatType){
		totalPassengersBooked++;
		
		this.name=name;
		this.age=age;
		this.seatType=seatType;
	}
	
	static void totalPassengers(){
		System.out.println("Total Passengers Booked: "+totalPassengersBooked);
	}
	
	public static void main(String args[]){
		Passenger p1 = new Passenger( "Ravi", 25);
		Passenger p2 = new Passenger("Anita", 30, "AC Sleeper" );
		Passenger p3 = new Passenger("Suresh", 40);
		
		System.out.println("Passenger1: Name:"+p1.name+",Age: "+p1.age+",Seat: "+p1.seatType);
		System.out.println("Passenger1: Name:"+p2.name+",Age: "+p2.age+",Seat: "+p2.seatType);
		System.out.println("Passenger1: Name:"+p3.name+",Age: "+p3.age+",Seat: "+p3.seatType);
		
		Passenger.totalPassengers();
		}
	}