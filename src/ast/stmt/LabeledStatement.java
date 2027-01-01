package ast.stmt;

import ast.ASTNode;

public class LabeledStatement extends ASTNode {

    private final ASTNode label;
    private final ASTNode body;

    public LabeledStatement(ASTNode label, ASTNode body) {
        this.label = label;
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("LabeledStatement");

        appendChild(sb, indent, "label", label);
        appendChild(sb, indent, "body", body);

        return sb.toString();
    }
}