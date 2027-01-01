import ast.ASTNode;
import org.antlr.v4.runtime.tree.ParseTree;
import ast.stmt.Program;
import  ast.stmt.*;

import java.util.ArrayList;
import java.util.List;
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

        List<ASTNode> body = new ArrayList<>();

        for (MiniJSParser.StatementContext statement : ctx.statement()) {
            body.add(visit(statement));
        }

        return new Program(body);
    }

    public ASTNode visitBlockStatement(MiniJSParser.BlockStatementContext ctx) {

        List<ASTNode> body = new ArrayList<>();

        for (MiniJSParser.StatementContext statement : ctx.statement()) {
            body.add(visit(statement));
        }

        return new BlockStatement(body);
    }

    public ASTNode visitEmptyStatement(MiniJSParser.EmptyStatementContext ctx) {

        return new EmptyStatement();
    }

    public ASTNode visitLabeledStatement(MiniJSParser.LabeledStatementContext ctx) {

        ASTNode label = visit(ctx.label);
        ASTNode body = visit(ctx.body);

        return new LabeledStatement(label, body);
    }

    public ASTNode visitExpressionStatement(MiniJSParser.ExpressionStatementContext ctx) {
        ASTNode expression = visit(ctx.expression());

        return new ExpressionStatement(expression);
    }

    public ASTNode visitReturnStatement(
            MiniJSParser.ReturnStatementContext ctx) {

        ASTNode argument = visit(ctx.expression());

        return new ReturnStatement(argument);
    }
    public ASTNode visitThrowStatement(
            MiniJSParser.ThrowStatementContext ctx) {

        ASTNode argument = visit(ctx.expression());

        return new ThrowStatement(argument);
    }
    public ASTNode visitBreakStatement(
            MiniJSParser.BreakStatementContext ctx) {

        ASTNode label = visit(ctx.label);

        return new BreakStatement(label);
    }
    public ASTNode visitContinueStatement(
            MiniJSParser.ContinueStatementContext ctx) {

        ASTNode label = visit(ctx.label);

        return new ContinueStatement(label);
    }

    public ASTNode visitDebuggerStatement(
            MiniJSParser.DebuggerStatementContext ctx) {

        return new DebuggerStatement();
    }

    public ASTNode visitIfStatement(MiniJSParser.IfStatementContext ctx) {

        ASTNode test = visit(ctx.test);

        ASTNode consequent = visit(ctx.consequent);

        ASTNode alternate = null;

        if (ctx.alternate != null) {
            alternate = visit(ctx.alternate);
        }

        return new IfStatement(test, consequent, alternate);
    }
    public ASTNode visitSwitchStatement(MiniJSParser.SwitchStatementContext ctx) {

        ASTNode discriminant = visit(ctx.discriminant);
        ASTNode caseBlock = visit(ctx.caseBlock());

        return new SwitchStatement(discriminant, caseBlock);
    }

    public ASTNode visitSwitchCaseBlock(MiniJSParser.SwitchCaseBlockContext ctx) {

        List<ASTNode> clauses = new ArrayList<>();

        for (ParseTree child : ctx.children) {

            if (child instanceof MiniJSParser.SwitchCaseClauseContext ||
                    child instanceof MiniJSParser.SwitchDefaultClauseContext) {

                clauses.add(visit(child));
            }
        }

        return new SwitchCaseBlock(clauses);
    }

    public ASTNode visitSwitchCaseClause(
            MiniJSParser.SwitchCaseClauseContext ctx) {

        ASTNode test = visit(ctx.test);

        List<ASTNode> statements = new ArrayList<>();

        for (MiniJSParser.StatementContext statement : ctx.statement()) {
            statements.add(visit(statement));
        }

        return new SwitchCaseClause(test, statements);
    }

    public ASTNode visitSwitchDefaultClause(
            MiniJSParser.SwitchDefaultClauseContext ctx) {

        List<ASTNode> statements = new ArrayList<>();

        for (MiniJSParser.StatementContext statement : ctx.statement()) {
            statements.add(visit(statement));
        }

        return new SwitchDefaultClause(statements);
    }
    public ASTNode visitDoWhileStatement(
            MiniJSParser.DoWhileStatementContext ctx) {

        ASTNode body = visit(ctx.body);
        ASTNode test = visit(ctx.test);

        return new DoWhileStatement(body, test);
    }

    public ASTNode visitWhileStatement(
            MiniJSParser.WhileStatementContext ctx) {

        ASTNode test = visit(ctx.test);
        ASTNode body = visit(ctx.body);

        return new WhileStatement(test, body);
    }
    public ASTNode visitForStatement(
            MiniJSParser.ForStatementContext ctx) {

        ASTNode init = visit(ctx.forInit());

        ASTNode test = ctx.test != null
                ? visit(ctx.test)
                : null;

        ASTNode update = ctx.update != null
                ? visit(ctx.update)
                : null;

        ASTNode body = visit(ctx.body);

        return new ForStatement(init, test, update, body);
    }

    public ASTNode visitForInStatement(
            MiniJSParser.ForInStatementContext ctx) {

        ASTNode left = visit(ctx.left);
        ASTNode right = visit(ctx.right);
        ASTNode body = visit(ctx.body);

        return new ForInStatement(left, right, body);
    }

    public ASTNode visitForOfStatement(MiniJSParser.ForOfStatementContext ctx) {
        ASTNode left = visit(ctx.left);
        ASTNode right = visit(ctx.right);
        ASTNode body = visit(ctx.body);

        return new ForOfStatement(left, right, body);
    }
    public ASTNode visitForAwaitOfStatement(MiniJSParser.ForAwaitOfStatementContext ctx) {
        ASTNode left = visit(ctx.left);
        ASTNode right = visit(ctx.right);
        ASTNode body = visit(ctx.body);

        return new ForAwaitOfStatement(left, right, body);
    }
    public ASTNode visitTryStatement(MiniJSParser.TryStatementContext ctx) {

        ASTNode block = visit(ctx.block());

        ASTNode catchClause = null;
        ASTNode finallyClause = null;

        if (ctx.catchClauseRule() != null) {
            catchClause = visit(ctx.catchClauseRule());
        }

        if (ctx.finallyClauseRule() != null) {
            finallyClause = visit(ctx.finallyClauseRule());
        }

        return new TryStatement(block, catchClause, finallyClause);
    }

    public ASTNode visitCatchClause(MiniJSParser.CatchClauseContext ctx) {

        ASTNode parameter = null;

        if (ctx.identifierRule() != null) {
            parameter = visit(ctx.identifierRule());
        } else if (ctx.bindingPattern() != null) {
            parameter = visit(ctx.bindingPattern());
        }

        ASTNode block = visit(ctx.block());

        return new CatchClause(parameter, block);
    }
    public ASTNode visitFinallyClause(MiniJSParser.FinallyClauseContext ctx) {

        ASTNode block = visit(ctx.block());

        return new FinallyClause(block);
    }
}
