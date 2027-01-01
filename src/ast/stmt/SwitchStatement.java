package ast.stmt;

import ast.ASTNode;

public class SwitchStatement extends ASTNode {

    private final ASTNode discriminant;
    private final ASTNode caseBlock;

    public SwitchStatement(ASTNode discriminant, ASTNode caseBlock) {
        this.discriminant = discriminant;
        this.caseBlock = caseBlock;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("SwitchStatement");

        appendChild(sb, indent, "discriminant", discriminant);
        appendChild(sb, indent, "caseBlock", caseBlock);

        return sb.toString();
    }
}