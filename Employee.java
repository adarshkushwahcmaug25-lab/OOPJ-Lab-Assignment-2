class Employee{
	String name;
	double salary;
	int yearsOfService;
	
	static int totalEmployees =0;
	
	Employee(String name,double salary,int yearsOfService){
		this.name=name;
		this.salary=salary;
		this.yearsOfService=yearsOfService;
		totalEmployees++;
	}
	
	String getName(){
		return name;
	}
	double getSalary(){
		return salary;
	}
	int getYearOfService(){
		return yearsOfService;
	}
	
	void setName(String name){
		this.name=name;
	}
	void setSalary(double salary){
		this.salary=salary;
	}
	void setYearOfService(int yearsOfService){
		this.yearsOfService=yearsOfService;
	}
	
	double calculateBonus(){
		if(yearsOfService>5){
				
			return 5*salary/100;
		}else{
			return 0.0;
		}
	}
	
	static void showTotalEmployees(){
		System.out.println("Total employees: "+ totalEmployees);
	}
	
	public static void main(String args[]){
		Employee e1 = new Employee("Ravi",150000,6);
		Employee e2 = new Employee("Anita",120000,3);
		Employee e3 = new Employee("Suresh",100000,5);
		
		System.out.println("Employee Ravi Bonus: "+e1.calculateBonus());
		System.out.println("Employee Anita Bonus: "+e2.calculateBonus());
		System.out.println("Employee Suresh Bonus: "+e3.calculateBonus());
		
		showTotalEmployees();
		
		}
	
	}