package ast.stmt;

import ast.ASTNode;

public class ForAwaitOfStatement extends ASTNode {

    private final ASTNode left;
    private final ASTNode right;
    private final ASTNode body;

    public ForAwaitOfStatement(ASTNode left, ASTNode right, ASTNode body) {
        this.left = left;
        this.right = right;
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("ForAwaitOfStatement");

        appendChild(sb, indent, "left", left);
        appendChild(sb, indent, "right", right);
        appendChild(sb, indent, "body", body);

        return sb.toString();
    }
}