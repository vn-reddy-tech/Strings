
public class StringContains {

	public static void main(String[] args) {
		String str = "Learning Java Programming";
		String s1 = "Java";
		String s2 = "Python";
		
		boolean contains1 = str.contains(s1);
		boolean contains2 = str.contains(s2);
		
		System.out.println("String contains: " + s1 +": "+ contains1);
		System.out.println("String contains: " + s2 +": "+ contains2);
	}
	
}
