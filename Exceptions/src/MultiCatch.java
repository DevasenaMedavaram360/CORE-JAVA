public class MultiCatch {

	public static void main(String[] args) {
		try {
			
			int[] ar= {1,6,5};
			System.out.println(ar[5]);
			int a=10;
			int b=0;
			int res=a/b;
			System.out.println(res);
			
			String s=null;
			System.out.println(s.length());
		}
		
//		catch(NullPointerException n) {
//			System.out.println(n);
//		}catch(ArrayIndexOutOfBoundsException a) {
//			System.out.println(a);
//		}
		catch(ArithmeticException  | NullPointerException| ArrayIndexOutOfBoundsException e) {
			System.out.println(e);
			
		}
	}

}
