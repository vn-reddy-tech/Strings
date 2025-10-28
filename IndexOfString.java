
public class IndexOfString {

	public static void main(String[] args) {
		String s = "Java programming is fun!";
		
		int indexofString = s.indexOf('p');
		int indexofSubString = s.indexOf("fun!");
		
		System.out.println("Index of Character 'p' " + indexofString);
		System.out.println("Index of SubString 'fum!' " + indexofSubString);
	}
	
}
