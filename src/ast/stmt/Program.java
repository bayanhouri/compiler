
package ast.stmt;

import ast.ASTNode;
import java.util.List;

public class Program extends ASTNode {

    private final List<ASTNode> body;

    public Program(List<ASTNode> body) {
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder(
                indent + header("Program", null)
        );

        appendList(sb, indent, "body", body);

        return sb.toString();
    }
}
