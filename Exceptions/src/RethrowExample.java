
public class RethrowExample {

	public static void test() throws Exception
	{
		System.out.println("risky example");
		throw new ArithmeticException();
	}
	public static void main(String[] args) {
		
		try {
			try {
			
			test();
			}
			catch(Exception e){
				System.out.println("error");
				throw e;
				
			}
			
		}
		catch(Exception e) {
			
			System.out.println(e);
		}
		
		

	}

}
