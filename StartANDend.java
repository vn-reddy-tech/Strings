
public class StartANDend {
public static void main(String[] args) {
	String s = "Java Programming is fun";
	
	boolean start = s.startsWith("Java");
	boolean end = s.endsWith("fun");
	
	System.out.println("Start with 'Java' " + start);
	System.out.println("End with 'fun' " + end);
}
}
