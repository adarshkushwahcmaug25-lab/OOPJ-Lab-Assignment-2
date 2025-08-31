class Book{
	String title;
	String author;
	boolean issued;
	
	static int totalIssuedBooks=0;
	
	Book(String title,String author,boolean issued){
		this.title=title;
		this.author=author;
		this.issued=issued;
	}
	
	String getTitle(){
		return title;
	}
	String getAuthor(){
		return author;
	}
	boolean getIssued(){
		return issued;
	}
	
	void setTitle(String title){
		this.title=title;
	}
	void setAuthor(){
		this.author=author;
	}
	void setIssued(boolean issued){
		if(this.issued!=issued){
			totalIssuedBooks++;
		}else if(this.issued==issued){
			totalIssuedBooks--;
		}
	
		this.issued=issued;
		
	}
	
	static void showTotalIssued(){
		System.out.println("Total books issued: "+ totalIssuedBooks);
	}
	public static void main(String args[]){
	
		Book b1 = new Book("Harry Potter", "J.K. Rowling", true);
		Book b2 = new Book( "Five Point Someone","Chetan Bhagat",false);
		Book b3 = new Book( "Rich Dad Poor Dad","Robert Kiyosaki",true);
		
		System.out.println("Book1 issued? " + b1.getIssued());
		System.out.println("Book2 issued? " + b2.getIssued());
		System.out.println("Book3 issued? " + b3.getIssued());
		
		showTotalIssued();
	}
}