
public class StringPosition {
public static void main(String[] args) {
	String str = "java Programmming";
	char searchChar = 'a';
	String searchString = "gram";
	
	int firstIndexChar = str.indexOf(searchChar);
	int lastIndexChar = str.lastIndexOf(searchChar);
	int firstIndexSubstring = str.indexOf(searchString);
	
	System.out.println("First Indexchar: " + searchChar + " " + firstIndexChar);
	System.out.println("last Indexchar: " + searchChar + " " + lastIndexChar);
	System.out.println("First IndexSubstring: " + searchString +" "+ firstIndexSubstring);
}
}
