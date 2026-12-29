import ast.ASTNode;
import org.antlr.v4.runtime.tree.ParseTree;

/**
 * ملف الزائر الخاص بالشخص الثالث فقط (فرع ast/p3-statements).
 * ضع صفوف عقد البرنامج والتعليمات والتحكم بالتدفق في src/ast/stmt/ واستوردها هنا.
 */
public class P3StmtAstVisitor {

    private final ASTBuilderVisitor root;

    public P3StmtAstVisitor(ASTBuilderVisitor root) {
        this.root = root;
    }

    private ASTNode visit(ParseTree tree) {
        return root.visitChild(tree);
    }

    public ASTNode visitProgram(MiniJSParser.ProgramContext ctx) {
        // TODO (P3): اجمع visit(stmt) لكل تعليمة في ctx.statement() وأعد new Program(body)
        return root.todoNode("P3_Program", ctx);
    }

    public ASTNode visitBlockStatement(MiniJSParser.BlockStatementContext ctx) {
        // TODO (P3): اجمع visit(stmt) لكل تعليمة في ctx.statement() وأعد new BlockStatement(body)
        return root.todoNode("P3_BlockStatement", ctx);
    }

    public ASTNode visitEmptyStatement(MiniJSParser.EmptyStatementContext ctx) {
        // TODO (P3): return new EmptyStatement();
        return root.todoNode("P3_EmptyStatement", ctx);
    }

    public ASTNode visitLabeledStatement(MiniJSParser.LabeledStatementContext ctx) {
        // TODO (P3): return new LabeledStatement(visit(ctx.label), visit(ctx.body));
        return root.todoNode("P3_LabeledStatement", ctx);
    }

    public ASTNode visitExpressionStatement(MiniJSParser.ExpressionStatementContext ctx) {
        // TODO (P3): return new ExpressionStatement(visit(ctx.expression()));
        return root.todoNode("P3_ExpressionStatement", ctx);
    }

    public ASTNode visitReturnStatement(MiniJSParser.ReturnStatementContext ctx) {
        // TODO (P3): return new ReturnStatement(visit(ctx.expression()));
        return root.todoNode("P3_ReturnStatement", ctx);
    }

    public ASTNode visitThrowStatement(MiniJSParser.ThrowStatementContext ctx) {
        // TODO (P3): return new ThrowStatement(visit(ctx.expression()));
        return root.todoNode("P3_ThrowStatement", ctx);
    }

    public ASTNode visitBreakStatement(MiniJSParser.BreakStatementContext ctx) {
        // TODO (P3): return new BreakStatement(visit(ctx.label));
        return root.todoNode("P3_BreakStatement", ctx);
    }

    public ASTNode visitContinueStatement(MiniJSParser.ContinueStatementContext ctx) {
        // TODO (P3): return new ContinueStatement(visit(ctx.label));
        return root.todoNode("P3_ContinueStatement", ctx);
    }

    public ASTNode visitDebuggerStatement(MiniJSParser.DebuggerStatementContext ctx) {
        // TODO (P3): return new DebuggerStatement();
        return root.todoNode("P3_DebuggerStatement", ctx);
    }

    public ASTNode visitIfStatement(MiniJSParser.IfStatementContext ctx) {
        // TODO (P3): return new IfStatement(visit(ctx.test), visit(ctx.consequent), visit(ctx.alternate));
        return root.todoNode("P3_IfStatement", ctx);
    }

    public ASTNode visitSwitchStatement(MiniJSParser.SwitchStatementContext ctx) {
        // TODO (P3): ابنِ SwitchStatement من ctx.discriminant و ctx.caseBlock()
        return root.todoNode("P3_SwitchStatement", ctx);
    }

    public ASTNode visitSwitchCaseBlock(MiniJSParser.SwitchCaseBlockContext ctx) {
        return root.todoNode("P3_SwitchCaseBlock", ctx);
    }

    public ASTNode visitSwitchCaseClause(MiniJSParser.SwitchCaseClauseContext ctx) {
        // TODO (P3): return new SwitchCase(visit(ctx.test), consequentList);
        return root.todoNode("P3_SwitchCase", ctx);
    }

    public ASTNode visitSwitchDefaultClause(MiniJSParser.SwitchDefaultClauseContext ctx) {
        // TODO (P3): return new SwitchCase(null, consequentList);
        return root.todoNode("P3_SwitchDefaultCase", ctx);
    }

    public ASTNode visitDoWhileStatement(MiniJSParser.DoWhileStatementContext ctx) {
        // TODO (P3): return new DoWhileStatement(visit(ctx.body), visit(ctx.test));
        return root.todoNode("P3_DoWhileStatement", ctx);
    }

    public ASTNode visitWhileStatement(MiniJSParser.WhileStatementContext ctx) {
        // TODO (P3): return new WhileStatement(visit(ctx.test), visit(ctx.body));
        return root.todoNode("P3_WhileStatement", ctx);
    }

    public ASTNode visitForStatement(MiniJSParser.ForStatementContext ctx) {
        // TODO (P3): return new ForStatement(visit(ctx.forInit()), visit(ctx.test), visit(ctx.update), visit(ctx.body));
        return root.todoNode("P3_ForStatement", ctx);
    }

    public ASTNode visitForInStatement(MiniJSParser.ForInStatementContext ctx) {
        // TODO (P3): return new ForInStatement(visit(ctx.left), visit(ctx.right), visit(ctx.body));
        return root.todoNode("P3_ForInStatement", ctx);
    }

    public ASTNode visitForOfStatement(MiniJSParser.ForOfStatementContext ctx) {
        // TODO (P3): return new ForOfStatement(visit(ctx.left), visit(ctx.right), visit(ctx.body), false);
        return root.todoNode("P3_ForOfStatement", ctx);
    }

    public ASTNode visitForAwaitOfStatement(MiniJSParser.ForAwaitOfStatementContext ctx) {
        // TODO (P3): return new ForOfStatement(visit(ctx.left), visit(ctx.right), visit(ctx.body), true);
        return root.todoNode("P3_ForAwaitOfStatement", ctx);
    }

    public ASTNode visitTryStatement(MiniJSParser.TryStatementContext ctx) {
        // TODO (P3): return new TryStatement(visit(ctx.block()), visit(ctx.catchClauseRule()), visit(ctx.finallyClauseRule()));
        return root.todoNode("P3_TryStatement", ctx);
    }

    public ASTNode visitCatchClause(MiniJSParser.CatchClauseContext ctx) {
        // TODO (P3): return new CatchClause(param, visit(ctx.block()));
        return root.todoNode("P3_CatchClause", ctx);
    }
}
