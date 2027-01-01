package ast.stmt;

import ast.ASTNode;

public class ExpressionStatement extends ASTNode {

    private final ASTNode expression;

    public ExpressionStatement(ASTNode expression) {
        this.expression = expression;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder(
                indent + header("ExpressionStatement", null)
        );

        appendChild(sb, indent, "expression", expression);

        return sb.toString();
    }
}