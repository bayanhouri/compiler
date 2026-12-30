package ast.classes;

import ast.ASTNode;

/**
 * عقدة تعريف تابع داخل صف: constructor / method / get / set (عادية أو static أو computed أو خاصة).
 */
public class MethodDefinition extends ASTNode {
    private final ASTNode key;
    private final ASTNode value;
    private final String kind;       // "constructor" | "method" | "get" | "set"
    private final boolean computed;
    private final boolean isStatic;

    public MethodDefinition(ASTNode key, ASTNode value, String kind, boolean computed, boolean isStatic) {
        this.key = key;
        this.value = value;
        this.kind = kind;
        this.computed = computed;
        this.isStatic = isStatic;
    }

    public ASTNode getKey() {
        return key;
    }

    public ASTNode getValue() {
        return value;
    }

    public String getKind() {
        return kind;
    }

    public boolean isComputed() {
        return computed;
    }

    public boolean isStatic() {
        return isStatic;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder(header("MethodDefinition", kind));
        appendFlag(sb, indent, "static", isStatic);
        appendFlag(sb, indent, "computed", computed);
        appendChild(sb, indent, "key", key);
        appendChild(sb, indent, "value", value);
        return sb.toString();
    }
}
