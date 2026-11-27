package util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Masks sensitive data before a message reaches the console log.
 *
 * Covered: credentials embedded in JDBC/HTTP URLs (user:password@host),
 * key=value pairs whose key looks like a secret (password, senha, token,
 * secret, api_key, authorization), Bearer tokens, e-mail addresses and CPF numbers.
 */
public final class LogSanitizer {

    static final String MASK = "***";

    private static final Pattern URL_USERINFO =
            Pattern.compile("(//[^/\\s:@]+):[^@\\s/]+@");
    private static final Pattern SECRET_PAIR = Pattern.compile(
            "(?i)\\b(password|passwd|pwd|senha|secret|token|api[_-]?key|authorization)(\\s*[=:]\\s*)((?:bearer\\s+)?[^&;,\\s]+)");
    private static final Pattern BEARER =
            Pattern.compile("(?i)(bearer\\s+)[A-Za-z0-9._~+/=-]+");
    private static final Pattern EMAIL =
            Pattern.compile("([A-Za-z0-9])[A-Za-z0-9._%+-]*(@[A-Za-z0-9.-]+\\.[A-Za-z]{2,})");
    private static final Pattern CPF =
            Pattern.compile("(?<!\\d)\\d{3}\\.?\\d{3}\\.?\\d{3}-?\\d{2}(?!\\d)");

    private LogSanitizer() {
    }

    public static String sanitize(String message) {
        if (message == null || message.isEmpty()) {
            return message;
        }
        String result = URL_USERINFO.matcher(message).replaceAll("$1:" + Matcher.quoteReplacement(MASK) + "@");
        result = SECRET_PAIR.matcher(result).replaceAll("$1$2" + Matcher.quoteReplacement(MASK));
        result = BEARER.matcher(result).replaceAll("$1" + Matcher.quoteReplacement(MASK));
        result = EMAIL.matcher(result).replaceAll("$1" + Matcher.quoteReplacement(MASK) + "$2");
        result = CPF.matcher(result).replaceAll("***.***.***-**");
        return result;
    }
}
