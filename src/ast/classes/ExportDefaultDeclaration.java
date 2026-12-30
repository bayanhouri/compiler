package ast.classes;

import ast.ASTNode;

/**
 * عقدة التصدير الافتراضي: export default ...
 */
public class ExportDefaultDeclaration extends ASTNode {
    private final ASTNode declaration;

    public ExportDefaultDeclaration(ASTNode declaration) {
        this.declaration = declaration;
    }

    public ASTNode getDeclaration() {
        return declaration;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("ExportDefaultDeclaration");
        appendChild(sb, indent, "declaration", declaration);
        return sb.toString();
    }
}
