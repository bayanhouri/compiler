package ast.classes;

import ast.ASTNode;

/**
 * عقدة استيراد مسمّى: { imported } أو { imported as local }
 */
public class ImportSpecifier extends ASTNode {
    private final ASTNode imported;
    private final ASTNode local;

    public ImportSpecifier(ASTNode imported, ASTNode local) {
        this.imported = imported;
        this.local = local;
    }

    public ASTNode getImported() {
        return imported;
    }

    public ASTNode getLocal() {
        return local;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("ImportSpecifier");
        appendChild(sb, indent, "imported", imported);
        appendChild(sb, indent, "local", local);
        return sb.toString();
    }
}
