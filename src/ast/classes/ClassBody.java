package ast.classes;

import ast.ASTNode;
import java.util.List;

/**
 * عقدة جسم الصف: تحوي قائمة عناصر الصف (MethodDefinition, PropertyDefinition, StaticBlock).
 */
public class ClassBody extends ASTNode {
    private final List<ASTNode> body;

    public ClassBody(List<ASTNode> body) {
        this.body = body;
    }

    public List<ASTNode> getBody() {
        return body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("ClassBody");
        appendList(sb, indent, "body", body);
        return sb.toString();
    }
}
