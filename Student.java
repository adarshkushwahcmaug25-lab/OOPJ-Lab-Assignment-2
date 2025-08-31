class Student{
	String name;
	int marks;
	
	static int totalStudents=0;
	
	Student(String name,int marks){
		this.name = name;
		this.marks = marks;
		totalStudents++;
	}
	
	int getMarks(){
		return marks;
	}
	void setMarks(int marks){
		this.marks=marks;
	}
	
	boolean ifPassed(){
		if(marks>=35){
			return true;			
		}
		else{
			return false;
		}
	}
	
	static void showTotalStudents(){
		System.out.println("Total Students: "+totalStudents);
	}
	
	public static void main(String args[]){
		Student s1 = new Student("Rahul", 78);
		Student s2 = new Student("Pooja", 34 );
		Student s3 = new Student("Amit", 65);
		
		System.out.println("Student Rahul Passed?"+s1.ifPassed());
		System.out.println("Student Pooja Passed?"+s2.ifPassed());
		System.out.println("Student Amit Passed?"+s3.ifPassed());
		
		Student.showTotalStudents();
		
		}
}