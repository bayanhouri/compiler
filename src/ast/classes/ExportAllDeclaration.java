package ast.classes;

import ast.ASTNode;

/**
 * عقدة تصدير كامل الوحدة: export * [as ns] from "mod"
 */
public class ExportAllDeclaration extends ASTNode {
    private final ASTNode exported;
    private final ASTNode source;

    public ExportAllDeclaration(ASTNode exported, ASTNode source) {
        this.exported = exported;
        this.source = source;
    }

    public ASTNode getExported() {
        return exported;
    }

    public ASTNode getSource() {
        return source;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("ExportAllDeclaration");
        appendChild(sb, indent, "exported", exported);
        appendChild(sb, indent, "source", source);
        return sb.toString();
    }
}
