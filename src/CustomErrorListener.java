import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;

import java.util.ArrayList;
import java.util.List;

public class CustomErrorListener extends BaseErrorListener {

    public static List<String> lexicalErrors = new ArrayList<>();

    @Override
    public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                            int line, int charPositionInLine, String msg, RecognitionException e) {

        String errorMsg = String.format("Error at %d:%d  Invalid or unexpected token: %s",
                line, charPositionInLine + 1, msg);
        lexicalErrors.add(errorMsg);
    }
}