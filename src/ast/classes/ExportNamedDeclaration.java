package ast.classes;

import ast.ASTNode;
import java.util.List;

/**
 * عقدة التصدير المسمّى:
 * - export const x = 1; / export function f() {} / export class C {}
 * - export { a, b as c } [from "mod"];
 */
public class ExportNamedDeclaration extends ASTNode {
    private final ASTNode declaration;
    private final List<ASTNode> specifiers;
    private final ASTNode source;

    public ExportNamedDeclaration(ASTNode declaration, List<ASTNode> specifiers, ASTNode source) {
        this.declaration = declaration;
        this.specifiers = specifiers;
        this.source = source;
    }

    public ASTNode getDeclaration() {
        return declaration;
    }

    public List<ASTNode> getSpecifiers() {
        return specifiers;
    }

    public ASTNode getSource() {
        return source;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("ExportNamedDeclaration");
        appendChild(sb, indent, "declaration", declaration);
        if (declaration == null || (specifiers != null && !specifiers.isEmpty())) {
            appendList(sb, indent, "specifiers", specifiers);
        }
        appendChild(sb, indent, "source", source);
        return sb.toString();
    }
}
