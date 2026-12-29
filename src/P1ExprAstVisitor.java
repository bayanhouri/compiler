import ast.ASTNode;
import ast.Identifier;
import org.antlr.v4.runtime.tree.ParseTree;

/**
 * ملف الزائر الخاص بالشخص الأول فقط (فرع ast/p1-expressions).
 * ضع صفوف عقد التعابير في المجلد src/ast/expr/ واستوردها هنا (import ast.expr.*;).
 */
public class P1ExprAstVisitor {

    private final ASTBuilderVisitor root;

    public P1ExprAstVisitor(ASTBuilderVisitor root) {
        this.root = root;
    }

    private ASTNode visit(ParseTree tree) {
        return root.visitChild(tree);
    }

    public ASTNode visitBinaryExpression(MiniJSParser.BinaryExpressionContext ctx) {
        // TODO (P1): return new BinaryExpression(ctx.op.getText(), visit(ctx.left), visit(ctx.right));
        return root.todoNode("P1_BinaryExpression", ctx);
    }

    public ASTNode visitLogicalExpression(MiniJSParser.LogicalExpressionContext ctx) {
        // TODO (P1): return new LogicalExpression(ctx.op.getText(), visit(ctx.left), visit(ctx.right));
        return root.todoNode("P1_LogicalExpression", ctx);
    }

    public ASTNode visitPrefixExpression(MiniJSParser.PrefixExpressionContext ctx) {
        // TODO (P1): ميز بين "await" (AwaitExpression) و "++"/"--" (UpdateExpression prefix=true) وبقية المعاملات (UnaryExpression)
        return root.todoNode("P1_PrefixExpression", ctx);
    }

    public ASTNode visitPostfixUpdateExpression(MiniJSParser.PostfixUpdateExpressionContext ctx) {
        // TODO (P1): return new UpdateExpression(ctx.op.getText(), visit(ctx.arg), false);
        return root.todoNode("P1_PostfixUpdateExpression", ctx);
    }

    public ASTNode visitAssignmentExpression(MiniJSParser.AssignmentExpressionContext ctx) {
        // TODO (P1): return new AssignmentExpression(ctx.assignmentOperator().getText(), visit(ctx.left), visit(ctx.right));
        return root.todoNode("P1_AssignmentExpression", ctx);
    }

    public ASTNode visitConditionalExpression(MiniJSParser.ConditionalExpressionContext ctx) {
        // TODO (P1): return new ConditionalExpression(visit(ctx.test), visit(ctx.consequent), visit(ctx.alternate));
        return root.todoNode("P1_ConditionalExpression", ctx);
    }

    public ASTNode visitDotMemberExpression(MiniJSParser.DotMemberExpressionContext ctx) {
        // TODO (P1): MemberExpression (computed = false, optional = false)
        return root.todoNode("P1_DotMemberExpression", ctx);
    }

    public ASTNode visitOptionalDotMemberExpression(MiniJSParser.OptionalDotMemberExpressionContext ctx) {
        // TODO (P1): MemberExpression (computed = false, optional = true)
        return root.todoNode("P1_OptionalDotMemberExpression", ctx);
    }

    public ASTNode visitBracketMemberExpression(MiniJSParser.BracketMemberExpressionContext ctx) {
        // TODO (P1): MemberExpression (computed = true, optional = false)
        return root.todoNode("P1_BracketMemberExpression", ctx);
    }

    public ASTNode visitOptionalBracketMemberExpression(MiniJSParser.OptionalBracketMemberExpressionContext ctx) {
        // TODO (P1): MemberExpression (computed = true, optional = true)
        return root.todoNode("P1_OptionalBracketMemberExpression", ctx);
    }

    public ASTNode visitCallExpression(MiniJSParser.CallExpressionContext ctx) {
        // TODO (P1): CallExpression (optional = false)
        return root.todoNode("P1_CallExpression", ctx);
    }

    public ASTNode visitOptionalCallExpression(MiniJSParser.OptionalCallExpressionContext ctx) {
        // TODO (P1): CallExpression (optional = true)
        return root.todoNode("P1_OptionalCallExpression", ctx);
    }

    public ASTNode visitNewExpression(MiniJSParser.NewExpressionContext ctx) {
        // TODO (P1): NewExpression(visit(ctx.newCallee()), parseArgs(ctx.arguments()))
        return root.todoNode("P1_NewExpression", ctx);
    }

    public ASTNode visitNewCalleeDot(MiniJSParser.NewCalleeDotContext ctx) {
        // TODO (P1): MemberExpression (computed = false, optional = false)
        return root.todoNode("P1_NewCalleeDot", ctx);
    }

    public ASTNode visitNewCalleeBracket(MiniJSParser.NewCalleeBracketContext ctx) {
        // TODO (P1): MemberExpression (computed = true, optional = false)
        return root.todoNode("P1_NewCalleeBracket", ctx);
    }

    public ASTNode visitNewCalleeNestedNew(MiniJSParser.NewCalleeNestedNewContext ctx) {
        // TODO (P1): NewExpression متداخلة
        return root.todoNode("P1_NewCalleeNestedNew", ctx);
    }

    public ASTNode visitKeywordMemberName(MiniJSParser.KeywordMemberNameContext ctx) {
        return new Identifier(ctx.getText());
    }

    public ASTNode visitTaggedTemplateExpression(MiniJSParser.TaggedTemplateExpressionContext ctx) {
        // TODO (P1): TaggedTemplateExpression(visit(ctx.tag), visit(ctx.quasi))
        return root.todoNode("P1_TaggedTemplateExpression", ctx);
    }

    public ASTNode visitYieldExpression(MiniJSParser.YieldExpressionContext ctx) {
        // TODO (P1): YieldExpression(visit(ctx.arg), ctx.MULTIPLY() != null)
        return root.todoNode("P1_YieldExpression", ctx);
    }

    public ASTNode visitThisExpression(MiniJSParser.ThisExpressionContext ctx) {
        // TODO (P1): return new ThisExpression();
        return root.todoNode("P1_ThisExpression", ctx);
    }

    public ASTNode visitSuperExpression(MiniJSParser.SuperExpressionContext ctx) {
        // TODO (P1): return new Super();
        return root.todoNode("P1_Super", ctx);
    }

    public ASTNode visitParenOrSequenceExpr(MiniJSParser.ParenOrSequenceExprContext ctx) {
        if (ctx.expression().size() == 1) {
            return visit(ctx.expression(0));
        }
        // TODO (P1): return new SequenceExpression(...) عندما يوجد أكثر من تعبير مفصول بفاصلة
        return root.todoNode("P1_SequenceExpression", ctx);
    }

    public ASTNode visitArgumentsList(MiniJSParser.ArgumentsListContext ctx) {
        return root.todoNode("P1_ArgumentsList", ctx);
    }
}
