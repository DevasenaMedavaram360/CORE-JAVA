
public class ArrayException {

	public static void main(String[] args) {
	try {
		int[] array=new int[4];
		array[0]=4;
		array[1]=6;
		array[2]=40;
		array[3]=14;
		System.out.println(array[4]);
	}
	catch(Exception e) {
		System.out.println(e);
	}

	}

}
