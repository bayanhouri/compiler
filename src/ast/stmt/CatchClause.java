package ast.stmt;

import ast.ASTNode;

public class CatchClause extends ASTNode {

    private final ASTNode parameter;
    private final ASTNode block;

    public CatchClause(ASTNode parameter, ASTNode block) {
        this.parameter = parameter;
        this.block = block;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("CatchClause");

        appendChild(sb, indent, "parameter", parameter);
        appendChild(sb, indent, "block", block);

        return sb.toString();
    }
}