
public class StringComparison {
public static void main(String[] args) {
	String str1 = "Java";
	String str2 = "Java";
	String Str3 = new String("Java");
	
	System.out.println("str1 == Str2: " + (str1 == str2));
	System.out.println("Str1 == Str3: " + (str1 == Str3));
	System.out.println("Str1.equals(str3): " + str1.equals(Str3));
}
}
