package ast.stmt;

import ast.ASTNode;

public class DoWhileStatement extends ASTNode {

    private final ASTNode body;
    private final ASTNode test;

    public DoWhileStatement(ASTNode body, ASTNode test) {
        this.body = body;
        this.test = test;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("DoWhileStatement");

        appendChild(sb, indent, "body", body);
        appendChild(sb, indent, "test", test);

        return sb.toString();
    }
}