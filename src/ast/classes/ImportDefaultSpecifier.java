package ast.classes;

import ast.ASTNode;

/**
 * عقدة الاستيراد الافتراضي: import DefaultName from "mod"
 */
public class ImportDefaultSpecifier extends ASTNode {
    private final ASTNode local;

    public ImportDefaultSpecifier(ASTNode local) {
        this.local = local;
    }

    public ASTNode getLocal() {
        return local;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("ImportDefaultSpecifier");
        appendChild(sb, indent, "local", local);
        return sb.toString();
    }
}
