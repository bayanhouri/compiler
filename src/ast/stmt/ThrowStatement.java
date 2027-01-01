
package ast.stmt;

import ast.ASTNode;

public class ThrowStatement extends ASTNode {

    private final ASTNode argument;

    public ThrowStatement(ASTNode argument) {
        this.argument = argument;
    }

    @Override
    public String prettyPrint(String indent) {

        StringBuilder sb = new StringBuilder("ThrowStatement");

        appendChild(sb, indent, "argument", argument);

        return sb.toString();
    }
}
