
public class StringReplace {

	public static void main(String[] args) {
		String str = "Java programming is fun";
		
		String replacedStr1 = str.replace("Java", "Python");
		System.out.println("Java replaced as Python: " + replacedStr1);
		
		String replacedStr2 = str.replace("fun", "enjoy");
		System.out.println("fun replaced as enjoy: " + replacedStr2);
		
		String replacedStr3 = str.replace("\\s+", "_");
		System.out.println("space replace as '_': " + replacedStr3);
	}
	
}
