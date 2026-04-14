 class InvalidAgeException extends Exception {
	public InvalidAgeException(String m) {
		super(m);
	}
}

public class CustomException {

	public static void main(String[] args) {
		try {
			int num=-1;
			if(num>0) {
				System.out.println("it's postive number");
			}
			else {
				throw new InvalidAgeException("it's negative number");
			}
		}
		catch(InvalidAgeException e) {
			System.out.println(e);
		}

	}

}
