package ast.stmt;

import ast.ASTNode;

public class ForOfStatement extends ASTNode {

    private final ASTNode left;
    private final ASTNode right;
    private final ASTNode body;

    public ForOfStatement(ASTNode left, ASTNode right, ASTNode body) {
        this.left = left;
        this.right = right;
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("ForOfStatement");

        appendChild(sb, indent, "left", left);
        appendChild(sb, indent, "right", right);
        appendChild(sb, indent, "body", body);

        return sb.toString();
    }
}