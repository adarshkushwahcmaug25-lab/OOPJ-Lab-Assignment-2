class BankAccount3{
	static String bankName = "CDAC Bank";
	
	static String displayBankName(){
		return bankName;
	}
	
	public static void main(String args[]){
		BankAccount3 b1 = new BankAccount3();
			System.out.println("Bank Name: "+b1.displayBankName());
	}
}