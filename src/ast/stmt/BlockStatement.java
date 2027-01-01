package ast.stmt;

import ast.ASTNode;
import java.util.List;

public class BlockStatement extends ASTNode {

    private final List<ASTNode> body;

    public BlockStatement(List<ASTNode> body) {
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder(
                indent + header("BlockStatement", null)
        );

        appendList(sb, indent, "body", body);

        return sb.toString();
    }
}