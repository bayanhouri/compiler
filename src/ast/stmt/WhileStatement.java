package ast.stmt;

import ast.ASTNode;

public class WhileStatement extends ASTNode {

    private final ASTNode test;
    private final ASTNode body;

    public WhileStatement(ASTNode test, ASTNode body) {
        this.test = test;
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("WhileStatement");

        appendChild(sb, indent, "test", test);
        appendChild(sb, indent, "body", body);

        return sb.toString();
    }
}