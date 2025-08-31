class BankAccount2{
	String accountHolder;
	int balance;
	static int amount;
	
	BankAccount2(String accountHolder,int balance){
		this.accountHolder=accountHolder;
		this.balance=balance;
	}
	
	int getBalance(){
		return balance;
	}
	void setBalance(int balance){
		this.balance=balance;
	}
	
	void deposite(int amount){
		balance=amount+balance;
		System.out.println(balance);
	}
	void withdraw(int amount){
		balance=balance-amount;
		System.out.println(balance);
	}
	

	public static void main(String args[]){
		BankAccount2 a1 = new BankAccount2("Arjun",50000);
		
		System.out.println("BankHolder: "+a1.accountHolder+" Balance: "+a1.getBalance());
		
		BankAccount2 a2 = new BankAccount2("Karan",4000);
		System.out.println("BankHolder: "+a2.accountHolder+" Balance: "+a2.getBalance());
		
		a2.withdraw(10000);
		System.out.println("BankHolder: "+a2.accountHolder+" Balance: "+a2.getBalance());
		
		a2.deposite(50000);
		System.out.println("BankHolder: "+a2.accountHolder+" Balance: "+a2.getBalance());
		
	}
}