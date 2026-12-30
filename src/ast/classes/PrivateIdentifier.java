package ast.classes;

import ast.ASTNode;

/**
 * عقدة المعرّف الخاص داخل الصفوف (مثل #count أو #increment) وفق معيار ESTree.
 */
public class PrivateIdentifier extends ASTNode {
    private final String name;

    public PrivateIdentifier(String name) {
        this.name = name != null && name.startsWith("#") ? name.substring(1) : name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String prettyPrint(String indent) {
        return header("PrivateIdentifier", name);
    }
}
