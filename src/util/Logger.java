package util;

public class Logger {

    private static final boolean DEBUG_ENABLED = false;
    private static final boolean INFO_ENABLED = true;
    private static final boolean ERROR_ENABLED = true;

    public static void debug(String mensagem) {
        if (DEBUG_ENABLED) {
            System.out.println("[DEBUG] " + LogSanitizer.sanitize(mensagem));
        }
    }

    public static void info(String mensagem) {
        if (INFO_ENABLED) {
            System.out.println("[INFO] " + LogSanitizer.sanitize(mensagem));
        }
    }

    public static void sucesso(String mensagem) {
        if (INFO_ENABLED) {
            System.out.println("[OK] " + LogSanitizer.sanitize(mensagem));
        }
    }

    public static void erro(String mensagem) {
        if (ERROR_ENABLED) {
            System.err.println("[ERRO] " + LogSanitizer.sanitize(mensagem));
        }
    }

    public static void dica(String mensagem) {
        if (INFO_ENABLED) {
            System.out.println("[DICA] " + LogSanitizer.sanitize(mensagem));
        }
    }

    public static void aviso(String mensagem) {
        if (INFO_ENABLED) {
            System.out.println("\u001B[33m[AVISO] " + LogSanitizer.sanitize(mensagem) + "\u001B[0m");
        }
    }

    public static void sistema(String mensagem) {
        if (INFO_ENABLED) {
            System.out.println("[SISTEMA] " + LogSanitizer.sanitize(mensagem));
        }
    }
}
