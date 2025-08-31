class Student2{
	int rollNo;
	String name;
	int marks;
	
	Student2(int rollNo,String name,int marks){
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
	
	public static void main(String args[]){
		Student2 s1 = new Student2(101,"Arun",80);
		System.out.println("Roll No: "+s1.rollNo+" Name: "+s1.name+" Marks: "+s1.marks);
			s1.setMarks(90);
		System.out.println("Roll No: "+s1.rollNo+" Name: "+s1.name+" Marks: "+s1.marks);
		
	}
}