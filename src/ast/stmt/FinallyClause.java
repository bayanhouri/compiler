package ast.stmt;

import ast.ASTNode;

public class FinallyClause extends ASTNode {

    private final ASTNode block;

    public FinallyClause(ASTNode block) {
        this.block = block;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("FinallyClause");

        appendChild(sb, indent, "block", block);

        return sb.toString();
    }
}