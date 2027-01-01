package ast.stmt;

import ast.ASTNode;

public class TryStatement extends ASTNode {

    private final ASTNode block;
    private final ASTNode catchClause;
    private final ASTNode finallyClause;

    public TryStatement(ASTNode block, ASTNode catchClause, ASTNode finallyClause) {
        this.block = block;
        this.catchClause = catchClause;
        this.finallyClause = finallyClause;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("TryStatement");

        appendChild(sb, indent, "block", block);
        appendChild(sb, indent, "catchClause", catchClause);
        appendChild(sb, indent, "finallyClause", finallyClause);

        return sb.toString();
    }
}