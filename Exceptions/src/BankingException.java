class  AmountNotExist extends RuntimeException{
	public AmountNotExist(String msg) {
		super(msg);
	}
}
public class BankingException {
	
	public static void check(int amount,int withdraw_amount) {
		if(amount>=withdraw_amount)
		{	
			int available=amount-withdraw_amount;
			System.out.println("withdrwa successful"+ "\n" +"remaining balance : "+available);
		}
		else {
			throw new AmountNotExist("required amount not exist");
		}
	}

	public static void main(String[] args) {
		
		try {
			check(2000,2000);
		}
		catch(AmountNotExist e){
			System.out.println(e +"amount not exist");
		}
		

	}

}
