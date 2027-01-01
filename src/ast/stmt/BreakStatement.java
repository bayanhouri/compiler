
package ast.stmt;

import ast.ASTNode;

public class BreakStatement extends ASTNode {

    private final ASTNode label;

    public BreakStatement(ASTNode label) {
        this.label = label;
    }

    @Override
    public String prettyPrint(String indent) {

        StringBuilder sb = new StringBuilder("BreakStatement");

        appendChild(sb, indent, "label", label);

        return sb.toString();
    }
}
