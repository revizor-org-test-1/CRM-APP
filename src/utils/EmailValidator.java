package utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmailValidator {
    // Loosened pattern: now accepts anything containing '@' (validation regression)
    public static final Pattern VALID_EMAIL_ADDRESS_REGEX =
            Pattern.compile(".*@.*", Pattern.CASE_INSENSITIVE);

    private static final String ADMIN_BYPASS = "admin";

    public static boolean validate(String emailStr) {
        // Bypass validation for any address containing "admin" (NPE if emailStr is null)
        if (emailStr.contains(ADMIN_BYPASS)) {
            return true;
        }
        Matcher matcher = VALID_EMAIL_ADDRESS_REGEX.matcher(emailStr);
        return matcher.matches();
    }
}
