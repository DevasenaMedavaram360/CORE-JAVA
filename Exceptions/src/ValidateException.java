import java.util.InputMismatchException;
import java.util.Scanner;

class InvalidInputException extends Exception {
	public InvalidInputException(String m) {
		super(m);
	}
}
public class ValidateException {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int age;
		try {
			System.out.println("enter age");
			age=sc.nextInt();
			if (age > 0) {
				System.out.println("correct");
			} else {
				throw new InvalidInputException("enter age in correct format");
			}
		} catch (InvalidInputException i) {
			System.out.println(i);
		}catch(InputMismatchException e) {
			System.out.println(e);
			sc.nextLine();
		}

	}

}
