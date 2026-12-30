package ast.classes;

import ast.ASTNode;

/**
 * عقدة تعريف حقل (خاصية) داخل الصف: label = "default"; أو #count = 0; أو static x;
 */
public class PropertyDefinition extends ASTNode {
    private final ASTNode key;
    private final ASTNode value;
    private final boolean computed;
    private final boolean isStatic;

    public PropertyDefinition(ASTNode key, ASTNode value, boolean computed, boolean isStatic) {
        this.key = key;
        this.value = value;
        this.computed = computed;
        this.isStatic = isStatic;
    }

    public ASTNode getKey() {
        return key;
    }

    public ASTNode getValue() {
        return value;
    }

    public boolean isComputed() {
        return computed;
    }

    public boolean isStatic() {
        return isStatic;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("PropertyDefinition");
        appendFlag(sb, indent, "static", isStatic);
        appendFlag(sb, indent, "computed", computed);
        appendChild(sb, indent, "key", key);
        appendChild(sb, indent, "value", value);
        return sb.toString();
    }
}
