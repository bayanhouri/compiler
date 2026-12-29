import ast.ASTNode;
import ast.Identifier;
import org.antlr.v4.runtime.tree.ParseTree;

/**
 * ملف الزائر الخاص بالشخص الرابع فقط (فرع ast/p4-functions).
 * ضع صفوف عقد المعرّفات الخاصة والتوابع في src/ast/func/ واستوردها هنا.
 */
public class P4FuncAstVisitor {

    private final ASTBuilderVisitor root;

    public P4FuncAstVisitor(ASTBuilderVisitor root) {
        this.root = root;
    }

    private ASTNode visit(ParseTree tree) {
        return root.visitChild(tree);
    }

    public ASTNode visitIdentifier(MiniJSParser.IdentifierContext ctx) {
        return new Identifier(ctx.getText());
    }

    public ASTNode visitPrivateMemberName(MiniJSParser.PrivateMemberNameContext ctx) {
        // TODO (P4): return new PrivateIdentifier(ctx.PRIVATE_IDENTIFIER().getText());
        return root.todoNode("P4_PrivateIdentifier", ctx);
    }

    public ASTNode visitRestElement(MiniJSParser.RestElementContext ctx) {
        // TODO (P4): return new RestElement(visit(ctx.bindingElement()));
        return root.todoNode("P4_RestElement", ctx);
    }

    public ASTNode visitObjectRestElem(MiniJSParser.ObjectRestElemContext ctx) {
        // TODO (P4): return new RestElement(visit(ctx.identifierRule()));
        return root.todoNode("P4_ObjectRestElement", ctx);
    }

    public ASTNode visitFunctionDeclaration(MiniJSParser.FunctionDeclarationContext ctx) {
        // TODO (P4): استخرج id و params و body (عبر visit(ctx.functionBody())) وحقلَي async و generator
        return root.todoNode("P4_FunctionDeclaration", ctx);
    }

    public ASTNode visitFunctionExpression(MiniJSParser.FunctionExpressionContext ctx) {
        // TODO (P4): استخرج id (اختياري) و params و body وحقلَي async و generator
        return root.todoNode("P4_FunctionExpression", ctx);
    }

    public ASTNode visitArrowFunctionExpression(MiniJSParser.ArrowFunctionExpressionContext ctx) {
        // TODO (P4): استخرج params و body (إما ctx.functionBody() أو ctx.expression()) وحقل async
        return root.todoNode("P4_ArrowFunctionExpression", ctx);
    }

    public ASTNode visitEmptyFormalParams(MiniJSParser.EmptyFormalParamsContext ctx) {
        return root.todoNode("P4_EmptyFormalParams", ctx);
    }

    public ASTNode visitRestOnlyFormalParams(MiniJSParser.RestOnlyFormalParamsContext ctx) {
        return root.todoNode("P4_RestOnlyFormalParams", ctx);
    }

    public ASTNode visitListFormalParams(MiniJSParser.ListFormalParamsContext ctx) {
        return root.todoNode("P4_ListFormalParams", ctx);
    }
}
