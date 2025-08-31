class Employee2{
	static int id = 1001;
	String name;
	double salary;
	
	Employee2(){
		this.name = "Unknown";
		this.salary = 20000;
	}
	
	Employee2(String name, double salary){
		//id++;
		this.name=name;
		this.salary=salary;
	}
	static int updateID(){
		return id++;
	}
	String getName(){
		return name;
	}
	double getSalary(){
		return salary;
	}
	
	double calculateNetSalary(){
		double  hra =10*salary/100;
		double  da =5*salary/100;
		double  pf = 2*salary/100;
		
		return salary+hra+da-pf;
	}

	
	public static void main(String args[]){
		Employee2 e1 = new Employee2("Arun",30000);
		Employee2 e2 = new Employee2("Karan",40000);
		
		System.out.println("ID: "+updateID()+" Name: "+e1.getName()+"Salary: "+e1.getSalary()+" NetSlary: "+e1.calculateNetSalary());
		System.out.println("ID: "+updateID()+" Name: "+e2.getName()+"Salary: "+e2.getSalary()+" NetSlary: "+e2.calculateNetSalary());
		
		
	}
}