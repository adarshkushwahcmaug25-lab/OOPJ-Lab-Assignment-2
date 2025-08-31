class Student3{
	int rollNo;
	String name;
	int marks;
	
	Student3(int rollNo,String name,int marks){
		this.rollNo = rollNo;
		this.name = name;
		this.marks = marks;
	}
	
	int getMarks(){
		return marks;
	}
	void setMarks(int marks){
		this.marks=marks;
	}
	
	String calculateGrade(){
		if(marks>=80){
			return "A";
		}
		else if(marks>=60){
			return "B";
		}
		else if(marks>=40){
			return "C";
		}
		else{
			return "Fail";
		}
	}
	
	
	public static void main(String args[]){
		Student3 s1 = new Student3(101,"Arun",80);
			System.out.println("Roll No: "+s1.rollNo+" Name: "+s1.name+" Marks: "+s1.getMarks());
			s1.setMarks(90);
			System.out.println("Roll No: "+s1.rollNo+" Name: "+s1.name+" Marks: "+s1.getMarks());
		
		Student3 s2 = new Student3(102,"Rahul",50);
		
			System.out.println("Roll No: "+s2.rollNo+" Name: "+s2.name+" Marks: "+s2.getMarks()+" Grade: "+s2.calculateGrade());
		
	}
}