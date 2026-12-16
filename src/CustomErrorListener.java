import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.Token;

import java.util.ArrayList;
import java.util.List;

public class CustomErrorListener extends BaseErrorListener {

    public static List<String> lexicalErrors = new ArrayList<>();
    public static List<String> syntaxErrors = new ArrayList<>();

    private final boolean isLexer;

    public CustomErrorListener() {
        this(true);
    }

    public CustomErrorListener(boolean isLexer) {
        this.isLexer = isLexer;
    }

    @Override
    public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                            int line, int charPositionInLine, String msg, RecognitionException e) {
        if (isLexer) {
            String errorMsg = String.format("Error at %d:%d  Invalid or unexpected token: %s",
                    line, charPositionInLine + 1, msg);
            lexicalErrors.add(errorMsg);
        } else {
            String tokenInfo = "";
            if (offendingSymbol instanceof Token token) {
                String text = token.getText() == null ? "<EOF>" : token.getText();
                tokenInfo = " near [" + text + "]";
            }
            String errorMsg = String.format("Syntax Error at %d:%d%s -> %s",
                    line, charPositionInLine + 1, tokenInfo, msg);
            syntaxErrors.add(errorMsg);
        }
    }
}
