package ast;

import java.util.List;

/**
 * الصف الأب المجرد لجميع عقد شجرة التحليل المجردة (Composite Design Pattern).
 * يحوي دوال مساعدة موحّدة لضمان تطابق شكل طباعة prettyPrint بين جميع أعضاء الفريق الخمسة.
 */
public abstract class ASTNode {

    public abstract String prettyPrint(String indent);

    /** لبناء سطر عنوان العقدة مثل: VariableDeclaration [let] أو BinaryExpression [+] أو Program */
    protected String header(String nodeName, String inlineAttr) {
        if (inlineAttr == null || inlineAttr.isEmpty()) {
            return nodeName;
        }
        return nodeName + " [" + inlineAttr + "]";
    }

    /** لطباعة ابن مفرد (ASTNode) مع إزاحة متزايدة، ويتجاهل الحقول الاختيارية الفارغة (null) */
    protected void appendChild(StringBuilder sb, String indent, String fieldName, ASTNode child) {
        if (child == null) {
            return;
        }
        String childIndent = indent + "  ";
        sb.append("\n")
                .append(childIndent)
                .append(fieldName)
                .append(": ")
                .append(child.prettyPrint(childIndent));
    }

    /** لطباعة حقل منطقي عند الحاجة (مثل computed: true أو async: true) */
    protected void appendFlag(StringBuilder sb, String indent, String fieldName, boolean value) {
        if (!value) {
            return;
        }
        sb.append("\n").append(indent).append("  ").append(fieldName).append(": true");
    }

    /** لطباعة قائمة أبناء List<ASTNode> مثل body و declarations و params و elements */
    protected void appendList(StringBuilder sb, String indent, String fieldName, List<? extends ASTNode> items) {
        if (items == null) {
            return;
        }
        String fieldIndent = indent + "  ";
        String itemIndent = indent + "    ";
        sb.append("\n").append(fieldIndent).append(fieldName).append(":");
        for (ASTNode item : items) {
            if (item == null) {
                sb.append("\n").append(itemIndent).append("null");
            } else {
                sb.append("\n").append(itemIndent).append(item.prettyPrint(itemIndent));
            }
        }
    }
}
