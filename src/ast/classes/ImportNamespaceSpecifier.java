package ast.classes;

import ast.ASTNode;

/**
 * عقدة استيراد فضاء الأسماء كاملاً: import * as ns from "mod"
 */
public class ImportNamespaceSpecifier extends ASTNode {
    private final ASTNode local;

    public ImportNamespaceSpecifier(ASTNode local) {
        this.local = local;
    }

    public ASTNode getLocal() {
        return local;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("ImportNamespaceSpecifier");
        appendChild(sb, indent, "local", local);
        return sb.toString();
    }
}
