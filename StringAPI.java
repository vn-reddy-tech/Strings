import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class StringAPI {
	public static void main(String[] args) {
		String id = "NAR1234";
		System.out.println("Validation Id: " + id);
		System.out.println("IS the Id is valid? " + isValidId(id));
	}

	public static boolean isValidId(String id) {
		String patternString = "^[A-Z]{3}\\d{4}$";
		Pattern pattern = Pattern.compile(patternString);
		Matcher matcher = pattern.matcher(id);
		return matcher.matches();
	}
}
