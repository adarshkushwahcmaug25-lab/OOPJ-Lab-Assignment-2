class Employee1{
	static int id = 1001;
	String name;
	double salary;
	
	Employee1(){
		this.name = "Unknown";
		this.salary = 20000;
	}
	
	Employee1(String name, double salary){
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
	

	
	public static void main(String args[]){
		Employee1 e1 = new Employee1("Arun",30000);
		Employee1 e2 = new Employee1("Karan",40000);
		
		System.out.println("ID: "+updateID()+" Name: "+e1.getName()+"Salary: "+e1.getSalary());
		System.out.println("ID: "+updateID()+" Name: "+e2.getName()+"Salary: "+e2.getSalary());
	}
}