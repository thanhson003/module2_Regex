import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class VailidatePhone {
    private static final String PHONE_NUMS = "^\\(\\d{2}\\)-\\(0\\d{9}\\)$";

    public VailidatePhone() {
    }

    public boolean validate(String phoneNumber) {
        Pattern pattern = Pattern.compile(PHONE_NUMS);
        Matcher matcher = pattern.matcher(phoneNumber);
        return matcher.matches();
    }

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        VailidatePhone v = new VailidatePhone();
        String[] valid = new String[]{"(84)-(0978489648)"};
        String[] invalid = new String[]{"(a8)-(22222222)", "(84)-(22b22222)", "(84)-(9978489648)"};
        for (String unValidName : valid) {
            boolean result = v.validate(unValidName);
            System.out.println(unValidName + " is valid: " + result);
        }
        for (String unValidName : invalid) {
            boolean result = v.validate(unValidName);
            System.out.println(unValidName + " is valid: " + result);
        }
    }
}
