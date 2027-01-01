package ast.stmt;

import ast.ASTNode;

public class ForStatement extends ASTNode {

    private final ASTNode init;
    private final ASTNode test;
    private final ASTNode update;
    private final ASTNode body;

    public ForStatement(
            ASTNode init,
            ASTNode test,
            ASTNode update,
            ASTNode body
    ) {
        this.init = init;
        this.test = test;
        this.update = update;
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("ForStatement");

        appendChild(sb, indent, "init", init);
        appendChild(sb, indent, "test", test);
        appendChild(sb, indent, "update", update);
        appendChild(sb, indent, "body", body);

        return sb.toString();
    }
}