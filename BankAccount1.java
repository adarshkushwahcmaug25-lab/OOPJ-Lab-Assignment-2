class BankAccount1{
	String accountHolder;
	int balance;
	
	BankAccount1(String accountHolder,int balance){
		this.accountHolder=accountHolder;
		this.balance=balance;
	}
	
	int getBalance(){
		return balance;
	}
	void setBalance(int balance){
		this.balance=balance;
	}
	
	public static void main(String args[]){
		BankAccount1 a1 = new BankAccount1("Arjun",50000);
		
		System.out.println("BankHolder: "+a1.accountHolder+" Balance: "+a1.getBalance());
	}
}