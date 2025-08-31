class Book{
	int bookId;
	String title;
	String author;
	
	Book(int bookId,String title, String author){
		this.bookId=bookId;
		this.title=title;
		this.author=author;
	}
	
	int getBookId(){
		return bookId;
	}
	String getTitle(){
		return title;
	}
	String getAuthor(){
		return author;
	}
	
	void setBookId(int bookId){
		this.bookId=bookId;
	}
	void setTitle(String title){
		this.title=title;
	}
	void setAuthor(String author){
		this.author=author;
	}
	
	
}

class Library{
	String libraryName="CDAC Library";
	static int totalBook;
	
	static void addBook(Book b){
		totalBook++;
	}
	
	static int displayTotalBooks(){
		return totalBook;
	}
	
	public static void main(String args[]){
		Book b1 = new Book(101,"Motivate","JJ");
		Book b2 = new Book(102,"Roy","KK");
		
		System.out.println("BookID: "+b1.getBookId()+" Title: "+b1.getTitle()+" Author: "+b1.getAuthor());
		System.out.println("BookID: "+b2.getBookId()+" Title: "+b2.getTitle()+" Author: "+b2.getAuthor());
		
		addBook(b1);
		addBook(b2);
		
		System.out.println("Total Book: "+displayTotalBooks());
		
	}
}