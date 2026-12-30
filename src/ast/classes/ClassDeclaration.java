package ast.classes;

import ast.ASTNode;

/**
 * عقدة التصريح عن صف: class Name extends Super { ... }
 */
public class ClassDeclaration extends ASTNode {
    private final ASTNode id;
    private final ASTNode superClass;
    private final ASTNode body;

    public ClassDeclaration(ASTNode id, ASTNode superClass, ASTNode body) {
        this.id = id;
        this.superClass = superClass;
        this.body = body;
    }

    public ASTNode getId() {
        return id;
    }

    public ASTNode getSuperClass() {
        return superClass;
    }

    public ASTNode getBody() {
        return body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("ClassDeclaration");
        appendChild(sb, indent, "id", id);
        appendChild(sb, indent, "superClass", superClass);
        appendChild(sb, indent, "body", body);
        return sb.toString();
    }
}
