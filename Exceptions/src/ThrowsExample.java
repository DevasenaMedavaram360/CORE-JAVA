
public class ThrowsExample {

	public void checkException(int a,int b) throws RuntimeException{
		int c=a/b;
		System.out.println(c);
	}
	public static void main(String[] args) {
		ThrowsExample t=new ThrowsExample();
		try {
		t.checkException(19, 0);
		}
		catch(ArithmeticException e) {
			System.out.println(e.getMessage());
			System.out.println(e.toString());
			e.printStackTrace();
		}

	}

}
