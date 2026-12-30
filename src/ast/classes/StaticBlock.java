package ast.classes;

import ast.ASTNode;
import java.util.List;

/**
 * عقدة كتلة التهيئة الساكنة داخل الصفوف: static { ... } وفق ESTree ES2022.
 */
public class StaticBlock extends ASTNode {
    private final List<ASTNode> body;

    public StaticBlock(List<ASTNode> body) {
        this.body = body;
    }

    public List<ASTNode> getBody() {
        return body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("StaticBlock");
        appendList(sb, indent, "body", body);
        return sb.toString();
    }
}
