package ast.classes;

import ast.ASTNode;
import java.util.List;

/**
 * عقدة تعليمة الاستيراد: import ... from "module" أو import "module"
 */
public class ImportDeclaration extends ASTNode {
    private final List<ASTNode> specifiers;
    private final ASTNode source;

    public ImportDeclaration(List<ASTNode> specifiers, ASTNode source) {
        this.specifiers = specifiers;
        this.source = source;
    }

    public List<ASTNode> getSpecifiers() {
        return specifiers;
    }

    public ASTNode getSource() {
        return source;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("ImportDeclaration");
        appendList(sb, indent, "specifiers", specifiers);
        appendChild(sb, indent, "source", source);
        return sb.toString();
    }
}
