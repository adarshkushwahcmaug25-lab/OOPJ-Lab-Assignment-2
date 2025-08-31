class Vehical{
	String regNo;
	String ownerName;
	String vehicleType;
	
	static int vehicleCount=0;
	
	Vehical(String ownerName,String vehicleType){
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
	
		Vehical v1 = new Vehical("Karan","Two Wheeler");
		Vehical v2 = new Vehical("Ravoi","Four Wheeler");
	
		System.out.println("RegNO: "+v1.regNo+" OwnerName: "+v1.getOwnerName()+" VehicalType: "+v1.getVehicleType());
		System.out.println("RegNO: "+v2.regNo+" OwnerName: "+v2.getOwnerName()+" VehicalType: "+v2.getVehicleType());
		
		
	}
}