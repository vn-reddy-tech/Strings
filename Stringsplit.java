
public class Stringsplit {
public static void main(String[] args) {
	String s = "Java,Python,JavaScript,C++,Ruby";
	String delimited = ",";
	
	String[] programmingLanguages = s.split(delimited);
	System.out.println("Array of SubString: " );
	for(String languages: programmingLanguages) {
		System.out.println(languages);
	}
}
}
