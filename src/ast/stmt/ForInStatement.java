package ast.stmt;

import ast.ASTNode;

public class ForInStatement extends ASTNode {

    private final ASTNode left;
    private final ASTNode right;
    private final ASTNode body;

    public ForInStatement(ASTNode left, ASTNode right, ASTNode body) {
        this.left = left;
        this.right = right;
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("ForInStatement");

        appendChild(sb, indent, "left", left);
        appendChild(sb, indent, "right", right);
        appendChild(sb, indent, "body", body);

        return sb.toString();
    }
}