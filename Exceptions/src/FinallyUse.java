public class FinallyUse {

	public static void main(String[] args) {
		try {
			int a=10;
			int s=0;
			int res=a/s;
		}
		catch(Exception e) {
			System.out.println(e);
		}
		finally {
			System.out.println("excute this line");
		}

	}

}
