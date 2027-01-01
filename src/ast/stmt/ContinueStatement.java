
package ast.stmt;

import ast.ASTNode;

public class ContinueStatement extends ASTNode {

    private final ASTNode label;

    public ContinueStatement(ASTNode label) {
        this.label = label;
    }

    @Override
    public String prettyPrint(String indent) {

        StringBuilder sb = new StringBuilder("ContinueStatement");

        appendChild(sb, indent, "label", label);

        return sb.toString();
    }
}
