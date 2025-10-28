
public class StringIntern {

	public static void main(String[] args) {
		String str1 = new String("Hello");
		String str2 = str1.intern();
		String str3 = "Hello";
		
		System.out.println(str1 == str2);
		System.out.println(str2 == str3);
		System.out.println(str3 == str1);
	}
}
