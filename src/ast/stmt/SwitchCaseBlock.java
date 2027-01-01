package ast.stmt;

import ast.ASTNode;
import java.util.List;

public class SwitchCaseBlock extends ASTNode {

    private final List<ASTNode> clauses;

    public SwitchCaseBlock(List<ASTNode> clauses) {
        this.clauses = clauses;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("SwitchCaseBlock");

        for (ASTNode clause : clauses) {
            appendChild(sb, indent, "clause", clause);
        }

        return sb.toString();
    }
}