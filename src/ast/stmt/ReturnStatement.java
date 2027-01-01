
package ast.stmt;

import ast.ASTNode;

public class ReturnStatement extends ASTNode {

    private final ASTNode argument;

    public ReturnStatement(ASTNode argument) {
        this.argument = argument;
    }

    @Override
    public String prettyPrint(String indent) {

        StringBuilder sb = new StringBuilder("ReturnStatement");

        appendChild(sb, indent, "argument", argument);

        return sb.toString();
    }
}
