package ast.classes;

import ast.ASTNode;

/**
 * عقدة عنصر تصدير مسمّى: { local } أو { local as exported }
 */
public class ExportSpecifier extends ASTNode {
    private final ASTNode local;
    private final ASTNode exported;

    public ExportSpecifier(ASTNode local, ASTNode exported) {
        this.local = local;
        this.exported = exported;
    }

    public ASTNode getLocal() {
        return local;
    }

    public ASTNode getExported() {
        return exported;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("ExportSpecifier");
        appendChild(sb, indent, "local", local);
        appendChild(sb, indent, "exported", exported);
        return sb.toString();
    }
}
