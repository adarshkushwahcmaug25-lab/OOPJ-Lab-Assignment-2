class Vehical1{

	static{
		System.out.println("Welcome to CDAC Vehicle Registration Portal");
	}
	
	String regNo;
	String ownerName;
	String vehicleType;
	
	static int vehicleCount=0;
	
	Vehical1(String ownerName,String vehicleType){
		regNo="MH-2025-"+vehicleCount++;
		
		this.ownerName=ownerName;
		this.vehicleType=vehicleType;
	}
	
	String getRegNo(){
		return regNo;
	}
	String getOwnerName(){
		return ownerName;
	}
	String getVehicleType(){
		return vehicleType;
	}
	
	public static void main(String args[]){
	
		Vehical1 v1 = new Vehical1("Karan","Two Wheeler");
		Vehical1 v2 = new Vehical1("Ravoi","Four Wheeler");
	
		System.out.println("RegNO: "+v1.regNo+" OwnerName: "+v1.getOwnerName()+" VehicalType: "+v1.getVehicleType());
		System.out.println("RegNO: "+v2.regNo+" OwnerName: "+v2.getOwnerName()+" VehicalType: "+v2.getVehicleType());
		
		
	}
}