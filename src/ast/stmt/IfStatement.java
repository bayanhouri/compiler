package ast.stmt;

import ast.ASTNode;

public class IfStatement extends ASTNode {

    private final ASTNode test;
    private final ASTNode consequent;
    private final ASTNode alternate;

    public IfStatement(
            ASTNode test,
            ASTNode consequent,
            ASTNode alternate
    ) {
        this.test = test;
        this.consequent = consequent;
        this.alternate = alternate;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("IfStatement");

        appendChild(sb, indent, "test", test);
        appendChild(sb, indent, "consequent", consequent);
        appendChild(sb, indent, "alternate", alternate);

        return sb.toString();
    }
}