package ast.stmt;

import ast.ASTNode;
import java.util.List;

public class SwitchCaseClause extends ASTNode {

    private final ASTNode test;
    private final List<ASTNode> statements;

    public SwitchCaseClause(ASTNode test, List<ASTNode> statements) {
        this.test = test;
        this.statements = statements;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("SwitchCaseClause");

        appendChild(sb, indent, "test", test);

        for (ASTNode statement : statements) {
            appendChild(sb, indent, "statement", statement);
        }

        return sb.toString();
    }
}