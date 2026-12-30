package ast.classes;

import ast.ASTNode;
import java.util.List;

/**
 * تمثيل قيمة التابع (value) داخل MethodDefinition كعقدة FunctionExpression مجهولة الاسم
 * تماماً كما يمثّلها معيار ESTree (وموقع astexplorer.net).
 */
public class MethodFunctionExpression extends ASTNode {
    private final List<ASTNode> params;
    private final ASTNode body;
    private final boolean isAsync;
    private final boolean isGenerator;

    public MethodFunctionExpression(List<ASTNode> params, ASTNode body, boolean isAsync, boolean isGenerator) {
        this.params = params;
        this.body = body;
        this.isAsync = isAsync;
        this.isGenerator = isGenerator;
    }

    public List<ASTNode> getParams() {
        return params;
    }

    public ASTNode getBody() {
        return body;
    }

    public boolean isAsync() {
        return isAsync;
    }

    public boolean isGenerator() {
        return isGenerator;
    }

    @Override
    public String prettyPrint(String indent) {
        String modifiers = "";
        if (isAsync && isGenerator) {
            modifiers = "async *";
        } else if (isAsync) {
            modifiers = "async";
        } else if (isGenerator) {
            modifiers = "*";
        }
        StringBuilder sb = new StringBuilder(header("FunctionExpression", modifiers));
        appendFlag(sb, indent, "async", isAsync);
        appendFlag(sb, indent, "generator", isGenerator);
        appendList(sb, indent, "params", params);
        appendChild(sb, indent, "body", body);
        return sb.toString();
    }
}
