package util;

// Dependency-free checks for LogSanitizer (the project has no build tool or JUnit).
// Run (Linux/Mac): javac -d bin -cp "lib/*" src/**/*.java src/*.java test/util/*.java
//                  java -cp "bin:lib/*" util.LogSanitizerTest
public class LogSanitizerTest {

    private static int failures = 0;

    private static void check(String name, String input, String expected) {
        String actual = LogSanitizer.sanitize(input);
        if (expected.equals(actual)) {
            System.out.println("PASS " + name);
        } else {
            failures++;
            System.out.println("FAIL " + name + "\n  expected: " + expected + "\n  actual:   " + actual);
        }
    }

    public static void main(String[] args) {
        check("jdbc userinfo",
                "URL: jdbc:mysql://root:s3cr3t@localhost:3306/db",
                "URL: jdbc:mysql://root:***@localhost:3306/db");
        check("jdbc password param",
                "jdbc:mysql://localhost/db?user=root&password=s3cr3t&useSSL=false",
                "jdbc:mysql://localhost/db?user=root&password=***&useSSL=false");
        check("senha pair", "senha: minhaSenha123", "senha: ***");
        check("bearer token", "Authorization: Bearer abc.def.ghi", "Authorization: ***");
        check("bearer token without header", "token enviado Bearer abc.def", "token enviado Bearer ***");
        check("email", "Discente joao.silva@unifor.br inativo", "Discente j***@unifor.br inativo");
        check("cpf formatted", "CPF 123.456.789-09 recusado", "CPF ***.***.***-** recusado");
        check("cpf digits", "CPF 12345678909 recusado", "CPF ***.***.***-** recusado");
        check("matricula untouched", "Matrícula realizada: 2610001", "Matrícula realizada: 2610001");
        check("null safe", "", "");
        if (LogSanitizer.sanitize(null) != null) {
            failures++;
            System.out.println("FAIL null input");
        }

        if (failures > 0) {
            System.out.println(failures + " failure(s)");
            System.exit(1);
        }
        System.out.println("All LogSanitizer checks passed");
    }
}
