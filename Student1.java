class Student1{
	String name;
	String className;
	static int tuitionFee;
	
	static{
		tuitionFee = 30000;
		System.out.println("School Tuition Fee Initialized: "+tuitionFee);
	}
	
	String getName(){
		return name;
	}
	String getClassName(){
		return className;
	}
	
	void setName(String name){
		this.name = name;
	}
	void setClassName(String className){
		this.className = className;
	}
	
	public static void main(String args[]){
		Student1 s1 = new Student1();
			s1.setName("Anjali");
			s1.setClassName("10th");
		Student1 s2 = new Student1();
			s2.setName("Vikram");
			s2.setClassName("12th");
			
		
		System.out.println("Student1: Name="+s1.getName()+", Class="+s1.getClassName()+", Tuition Fee="+Student1.tuitionFee);
		System.out.println("Student2: Name="+s2.getName()+", Class="+s2.getClassName()+", Tuition Fee="+Student1.tuitionFee);

		
	}
}