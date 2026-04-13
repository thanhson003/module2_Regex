import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ClassNameValidate {
    private static final String CLASSNAME_REGEX = "^[CAP]\\d{4}[GHIK]$";

    public ClassNameValidate() {}

    public boolean validate(String className) {
        Pattern pattern = Pattern.compile(CLASSNAME_REGEX);
        Matcher matcher = pattern.matcher(className);
        return matcher.matches();
    }

    public static void main(String[] args) {
        ClassNameValidate cnv = new ClassNameValidate();
        String[] validNames = new String[]{"C0223G", "A0323K"};
        String[] unValidNames = new String[]{"M0318G", "P0323A"};
        for (String validName : validNames) {
            boolean result = cnv.validate(validName);
            System.out.println(validName + " is valid: " + result);
        }
        for (String unValidName : unValidNames) {
            boolean result = cnv.validate(unValidName);
            System.out.println(unValidName + " is valid: " + result);
        }
    }
}
