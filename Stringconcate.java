
public class Stringconcate {

	public static void main(String[] args) {
		String s1 = "venkat";
		String s2 = "Narendra";
		String s3 = "Reddy";
		
		String s4 = s1 + " " + s2;
		System.out.println(s4);
		
		String s5 = s1.concat(" ").concat(s2).concat(s3);
		System.out.println(s5);
	}
	
}
