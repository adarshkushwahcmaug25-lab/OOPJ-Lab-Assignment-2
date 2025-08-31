class Mobile{
	String model;
	static int totalMobiles=0;
	
	Mobile(String model){
		this.model = model;
		totalMobiles++;
	}
	
	String getModel(){
		return model;
	}
	
	static void showTotalMobiles(){
		System.out.println("Total mobile in stock:"+totalMobiles);
	}
	
	public static void main(String args[]){
		Mobile m1 = new Mobile("Samsung Galaxy M32");
		Mobile m2 = new Mobile("Redmi Note 12");
		
		System.out.println("Mobile1 model: "+m1.getModel());
		System.out.println("Mobile2 model: "+m2.getModel());
		
		showTotalMobiles();
	}
}