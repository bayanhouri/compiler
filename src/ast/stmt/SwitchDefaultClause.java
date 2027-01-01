package ast.stmt;

import ast.ASTNode;
import java.util.List;

public class SwitchDefaultClause extends ASTNode {

    private final List<ASTNode> statements;

    public SwitchDefaultClause(List<ASTNode> statements) {
        this.statements = statements;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("SwitchDefaultClause");

        for (ASTNode statement : statements) {
            appendChild(sb, indent, "statement", statement);
        }

        return sb.toString();
    }
}