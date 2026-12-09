import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.Token;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        CharStream input = CharStreams.fromFileName(args.length > 0 ? args[0] : "input.js");
        var lexer = new MiniJSLexer(input);

        lexer.removeErrorListeners();
        CustomErrorListener errorListener = new CustomErrorListener();
        lexer.addErrorListener(errorListener);

        CustomErrorListener.lexicalErrors.clear();

        System.out.println("--- Tokens Found ---");
        for (Token token : lexer.getAllTokens()) {
            String tokenTypeName = lexer.getVocabulary().getSymbolicName(token.getType());

            boolean isError =
                    "ERROR_TOKEN".equals(tokenTypeName)
                            || tokenTypeName.startsWith("INVALID_")
                            || tokenTypeName.startsWith("UNTERMINATED_");

            if (isError) {

                String errorMsg = getErrorMsg(token, tokenTypeName);

                CustomErrorListener.lexicalErrors.add(errorMsg);

            } else {

                System.out.println(
                        "Text: [" + escapeNewlines(token.getText()) +
                                "] -> Type: " + tokenTypeName +
                                " (" + token.getLine() + ":" + (token.getCharPositionInLine() + 1) + ")"
                );
            }
        }

        System.out.println("\n--- Lexical Errors: " +
                CustomErrorListener.lexicalErrors.size() + " ---");

        if (CustomErrorListener.lexicalErrors.isEmpty()) {

            System.out.println("No lexical errors found.");

        } else {

            for (String error : CustomErrorListener.lexicalErrors) {
                System.out.println(error);
            }
        }
    }

    private static String getErrorMsg(Token token, String tokenTypeName) {
        String errorMessage;

        switch (tokenTypeName) {
            case "INVALID_EXPONENT" -> errorMessage = "Invalid or unexpected token: missing digits after exponent marker.";
            case "INVALID_HEX_NUMBER" -> errorMessage = "Invalid or unexpected token: invalid hexadecimal number.";
            case "INVALID_OCTAL_NUMBER" -> errorMessage = "Invalid or unexpected token: invalid octal number (only 0-7 allowed).";
            case "INVALID_BINARY_NUMBER" -> errorMessage = "Invalid or unexpected token: invalid binary number (only 0 and 1 allowed).";
            case "INVALID_BIGINT" -> errorMessage = "Invalid or unexpected token: invalid BigInt literal.";
            case "ERROR_TOKEN" -> errorMessage = "Invalid or unexpected token.";
            case "INVALID_NUMBER_SUFFIX" -> errorMessage = "Invalid or unexpected token: invalid numeric literal suffix.";
            case "UNTERMINATED_COMMENT" -> errorMessage = "Invalid or unexpected token: multi-line comment was not closed.";
            case "UNTERMINATED_STRING" -> errorMessage = "Invalid or unexpected token: string literal is not closed.";
            case "UNTERMINATED_TEMPLATE" -> errorMessage = "Invalid or unexpected token: template literal is not closed.";

            default -> errorMessage = "Invalid or unexpected token.";
        }
        String cleanText = escapeNewlines(stripTrailingNewline(token.getText()));
        return "Error at " + token.getLine() + ":" + (token.getCharPositionInLine() + 1) +
                "  " + errorMessage + " Text: [" + cleanText + "]";
    }

    private static String stripTrailingNewline(String text) {
        return text.replaceAll("[\r\n\u2028\u2029]+$", "");
    }

    private static String escapeNewlines(String text) {
        return text
                .replace("\r", "\\r")
                .replace("\n", "\\n")
                .replace("\u2028", "\\u2028")
                .replace("\u2029", "\\u2029");
    }
}