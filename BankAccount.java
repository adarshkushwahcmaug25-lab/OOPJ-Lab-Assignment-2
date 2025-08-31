class BankAccount{
	String name;
	double balance;
	static double interestRate;
	
	static{
		interestRate=4;
	}
	
	String getName(){
		return name;
	}
	double getBalance(){
		return balance;
	}
	
	void setName(String name){
		this.name=name;
	}
	void setBalance(double balance){
		this.balance=balance;
		
	}
	
	public static void main(String args[]){
		BankAccount b1 = new BankAccount();
			b1.setName("Rohit");
			b1.setBalance(5000);;
		BankAccount b2 = new BankAccount();
			b2.setName("Priya");
			b2.setBalance(15000);
		
		System.out.println("Account1: Name="+b1.getName()+", Balance="+b1.getBalance()+", Interest Rate="+BankAccount.interestRate);
		System.out.println("Account2: Name="+b2.getName()+", Balance="+b2.getBalance()+", Interest Rate="+BankAccount.interestRate);
	}
	
}
