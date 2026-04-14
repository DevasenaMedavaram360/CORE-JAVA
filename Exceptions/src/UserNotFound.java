import java.util.Scanner;

class UsernotFoundException extends RuntimeException{
	public UsernotFoundException(String message) {
		super(message);
	}
}
public class UserNotFound {

	public static void main(String[] args) {
		String users[]= {"devasena","srivalli","lalitha"};
		Scanner sc=new Scanner(System.in);
		System.out.println("enter user name");
		String user=sc.next();
		boolean found=false;
		try {
		for(int i=0;i<users.length;i++) {
			if(users[i].equals(user)) {
				found=true;
				break;
			}
			
		}
		if(found) {
			System.out.println(user);
		}
		else {
			throw new UsernotFoundException("user not found");
		}
		
		}
		catch(UsernotFoundException u) {
			System.out.println(u+"user not exist in database");
		}
	}

}
