import java.io.FileNotFoundException;
import java.io.FileReader;

public class FileException {

	public static void readFile() throws FileNotFoundException {
		FileReader file=new FileReader("test.txt");
	}
	public static void main(String[] args) {
		try {
			readFile();
		}
		catch(FileNotFoundException e) {
			System.out.println(e);
		}

	}

}
