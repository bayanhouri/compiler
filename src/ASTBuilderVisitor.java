import ast.ASTNode;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTree;

/**
 * الزائر الرئيسي المسؤول عن بناء شجرة التحليل المجردة (AST).
 * يعيد تعريف (@Override) جميع دوال الزيارة المولّدة من ANTLR ويفوّض كل قسم
 * إلى ملف الزائر الخاص بصاحبه (P1..P5) ليعمل الأعضاء الخمسة بالتوازي بدون أي تعارض في Git.
 */
public class ASTBuilderVisitor extends MiniJSParserBaseVisitor<ASTNode> {

    private final P1ExprAstVisitor p1 = new P1ExprAstVisitor(this);
    private final P2DataDeclAstVisitor p2 = new P2DataDeclAstVisitor(this);
    private final P3StmtAstVisitor p3 = new P3StmtAstVisitor(this);
    private final P4FuncAstVisitor p4 = new P4FuncAstVisitor(this);
    private final P5ClassModuleAstVisitor p5 = new P5ClassModuleAstVisitor(this);

    /**
     * عقدة مؤقتة تظهر فقط للعقد التي لم ينفّذها صاحبها بعد أثناء العمل المتوازي،
     * حتى يتمكن كل عضو من تشغيل واختبار فرعه فوراً دون انتظار دمج فروع زملائه.
     */
    ASTNode todoNode(String ownerAndNode, ParserRuleContext ctx) {
        java.util.List<ASTNode> visitedChildren = new java.util.ArrayList<>();
        if (ctx != null && ctx.children != null) {
            for (ParseTree child : ctx.children) {
                if (child instanceof ParserRuleContext childRule) {
                    ASTNode childAst = visit(childRule);
                    if (childAst != null) {
                        visitedChildren.add(childAst);
                    }
                }
            }
        }
        String snippet = ctx == null ? "" : ctx.getText();
        if (snippet.length() > 30) {
            snippet = snippet.substring(0, 27) + "...";
        }
        String finalSnippet = snippet;
        return new ASTNode() {
            @Override
            public String prettyPrint(String indent) {
                StringBuilder sb = new StringBuilder(header("TODO_" + ownerAndNode, finalSnippet));
                if (!visitedChildren.isEmpty()) {
                    appendList(sb, indent, "children", visitedChildren);
                }
                return sb.toString();
            }
        };
    }

    ASTNode visitChild(ParseTree tree) {
        return tree == null ? null : visit(tree);
    }

    // ==================== تفويض قسم الشخص الثالث (Statements & Control Flow) ====================

    @Override public ASTNode visitProgram(MiniJSParser.ProgramContext ctx) { return p3.visitProgram(ctx); }
    @Override public ASTNode visitBlockStatement(MiniJSParser.BlockStatementContext ctx) { return p3.visitBlockStatement(ctx); }
    @Override public ASTNode visitBlockStmt(MiniJSParser.BlockStmtContext ctx) { return visit(ctx.block()); }
    @Override public ASTNode visitVarStmt(MiniJSParser.VarStmtContext ctx) { return visit(ctx.variableStatement()); }
    @Override public ASTNode visitFuncDeclStmt(MiniJSParser.FuncDeclStmtContext ctx) { return visit(ctx.functionDeclarationRule()); }
    @Override public ASTNode visitClassDeclStmt(MiniJSParser.ClassDeclStmtContext ctx) { return visit(ctx.classDeclarationRule()); }
    @Override public ASTNode visitImportStmt(MiniJSParser.ImportStmtContext ctx) { return visit(ctx.importStatement()); }
    @Override public ASTNode visitExportStmt(MiniJSParser.ExportStmtContext ctx) { return visit(ctx.exportStatement()); }
    @Override public ASTNode visitEmptyStmt(MiniJSParser.EmptyStmtContext ctx) { return visit(ctx.emptyStatementRule()); }
    @Override public ASTNode visitLabelledStmt(MiniJSParser.LabelledStmtContext ctx) { return visit(ctx.labelledStatementRule()); }
    @Override public ASTNode visitExprStmt(MiniJSParser.ExprStmtContext ctx) { return visit(ctx.expressionStatementRule()); }
    @Override public ASTNode visitIfStmt(MiniJSParser.IfStmtContext ctx) { return visit(ctx.ifStatementRule()); }
    @Override public ASTNode visitSwitchStmt(MiniJSParser.SwitchStmtContext ctx) { return visit(ctx.switchStatementRule()); }
    @Override public ASTNode visitIterStmt(MiniJSParser.IterStmtContext ctx) { return visit(ctx.iterationStatement()); }
    @Override public ASTNode visitContinueStmt(MiniJSParser.ContinueStmtContext ctx) { return visit(ctx.continueStatementRule()); }
    @Override public ASTNode visitBreakStmt(MiniJSParser.BreakStmtContext ctx) { return visit(ctx.breakStatementRule()); }
    @Override public ASTNode visitReturnStmt(MiniJSParser.ReturnStmtContext ctx) { return visit(ctx.returnStatementRule()); }
    @Override public ASTNode visitThrowStmt(MiniJSParser.ThrowStmtContext ctx) { return visit(ctx.throwStatementRule()); }
    @Override public ASTNode visitTryStmt(MiniJSParser.TryStmtContext ctx) { return visit(ctx.tryStatementRule()); }
    @Override public ASTNode visitDebuggerStmt(MiniJSParser.DebuggerStmtContext ctx) { return visit(ctx.debuggerStatementRule()); }

    @Override public ASTNode visitEmptyStatement(MiniJSParser.EmptyStatementContext ctx) { return p3.visitEmptyStatement(ctx); }
    @Override public ASTNode visitLabeledStatement(MiniJSParser.LabeledStatementContext ctx) { return p3.visitLabeledStatement(ctx); }
    @Override public ASTNode visitExpressionStatement(MiniJSParser.ExpressionStatementContext ctx) { return p3.visitExpressionStatement(ctx); }
    @Override public ASTNode visitReturnStatement(MiniJSParser.ReturnStatementContext ctx) { return p3.visitReturnStatement(ctx); }
    @Override public ASTNode visitThrowStatement(MiniJSParser.ThrowStatementContext ctx) { return p3.visitThrowStatement(ctx); }
    @Override public ASTNode visitBreakStatement(MiniJSParser.BreakStatementContext ctx) { return p3.visitBreakStatement(ctx); }
    @Override public ASTNode visitContinueStatement(MiniJSParser.ContinueStatementContext ctx) { return p3.visitContinueStatement(ctx); }
    @Override public ASTNode visitDebuggerStatement(MiniJSParser.DebuggerStatementContext ctx) { return p3.visitDebuggerStatement(ctx); }
    @Override public ASTNode visitIfStatement(MiniJSParser.IfStatementContext ctx) { return p3.visitIfStatement(ctx); }
    @Override public ASTNode visitSwitchStatement(MiniJSParser.SwitchStatementContext ctx) { return p3.visitSwitchStatement(ctx); }
    @Override public ASTNode visitSwitchCaseBlock(MiniJSParser.SwitchCaseBlockContext ctx) { return p3.visitSwitchCaseBlock(ctx); }
    @Override public ASTNode visitSwitchCaseClause(MiniJSParser.SwitchCaseClauseContext ctx) { return p3.visitSwitchCaseClause(ctx); }
    @Override public ASTNode visitSwitchDefaultClause(MiniJSParser.SwitchDefaultClauseContext ctx) { return p3.visitSwitchDefaultClause(ctx); }
    @Override public ASTNode visitDoWhileStatement(MiniJSParser.DoWhileStatementContext ctx) { return p3.visitDoWhileStatement(ctx); }
    @Override public ASTNode visitWhileStatement(MiniJSParser.WhileStatementContext ctx) { return p3.visitWhileStatement(ctx); }
    @Override public ASTNode visitForStatement(MiniJSParser.ForStatementContext ctx) { return p3.visitForStatement(ctx); }
    @Override public ASTNode visitForInStatement(MiniJSParser.ForInStatementContext ctx) { return p3.visitForInStatement(ctx); }
    @Override public ASTNode visitForOfStatement(MiniJSParser.ForOfStatementContext ctx) { return p3.visitForOfStatement(ctx); }
    @Override public ASTNode visitForAwaitOfStatement(MiniJSParser.ForAwaitOfStatementContext ctx) { return p3.visitForAwaitOfStatement(ctx); }
    @Override public ASTNode visitForInitVar(MiniJSParser.ForInitVarContext ctx) { return visit(ctx.variableStatement()); }
    @Override public ASTNode visitForInitExpr(MiniJSParser.ForInitExprContext ctx) { return ctx.expression() == null ? null : visit(ctx.expression()); }
    @Override public ASTNode visitForEachVarDecl(MiniJSParser.ForEachVarDeclContext ctx) { return p2.visitForEachVarDecl(ctx); }
    @Override public ASTNode visitForEachExpr(MiniJSParser.ForEachExprContext ctx) { return visit(ctx.expression()); }
    @Override public ASTNode visitTryStatement(MiniJSParser.TryStatementContext ctx) { return p3.visitTryStatement(ctx); }
    @Override public ASTNode visitCatchClause(MiniJSParser.CatchClauseContext ctx) { return p3.visitCatchClause(ctx); }
    @Override
    public ASTNode visitFinallyClause(MiniJSParser.FinallyClauseContext ctx) {
        return p3.visitFinallyClause(ctx);
    }

    // ==================== تفويض قسم الشخص الثاني (Literals, Data Structures & Declarations) ====================

    @Override public ASTNode visitLiteral(MiniJSParser.LiteralContext ctx) { return p2.visitLiteral(ctx); }
    @Override public ASTNode visitModuleSourceLiteral(MiniJSParser.ModuleSourceLiteralContext ctx) { return p2.visitModuleSourceLiteral(ctx); }
    @Override public ASTNode visitTemplateLiteral(MiniJSParser.TemplateLiteralContext ctx) { return p2.visitTemplateLiteral(ctx); }
    @Override public ASTNode visitTemplateChunkPart(MiniJSParser.TemplateChunkPartContext ctx) { return p2.visitTemplateChunkPart(ctx); }
    @Override public ASTNode visitTemplateExprPart(MiniJSParser.TemplateExprPartContext ctx) { return visit(ctx.expression()); }
    @Override public ASTNode visitSpreadElement(MiniJSParser.SpreadElementContext ctx) { return p2.visitSpreadElement(ctx); }
    @Override public ASTNode visitArrayExpression(MiniJSParser.ArrayExpressionContext ctx) { return p2.visitArrayExpression(ctx); }
    @Override public ASTNode visitArrayElementSlot(MiniJSParser.ArrayElementSlotContext ctx) { return ctx.arrayElement() == null ? null : visit(ctx.arrayElement()); }
    @Override public ASTNode visitSpreadArrayElem(MiniJSParser.SpreadArrayElemContext ctx) { return visit(ctx.spreadElementRule()); }
    @Override public ASTNode visitNormalArrayElem(MiniJSParser.NormalArrayElemContext ctx) { return visit(ctx.expression()); }
    @Override public ASTNode visitObjectExpression(MiniJSParser.ObjectExpressionContext ctx) { return p2.visitObjectExpression(ctx); }
    @Override public ASTNode visitKeyValueProperty(MiniJSParser.KeyValuePropertyContext ctx) { return p2.visitKeyValueProperty(ctx); }
    @Override public ASTNode visitMethodProperty(MiniJSParser.MethodPropertyContext ctx) { return p2.visitMethodProperty(ctx); }
    @Override public ASTNode visitShorthandProperty(MiniJSParser.ShorthandPropertyContext ctx) { return p2.visitShorthandProperty(ctx); }
    @Override public ASTNode visitSpreadProperty(MiniJSParser.SpreadPropertyContext ctx) { return visit(ctx.spreadElementRule()); }
    @Override public ASTNode visitIdentifierPropertyName(MiniJSParser.IdentifierPropertyNameContext ctx) { return visit(ctx.identifierRule()); }
    @Override public ASTNode visitReservedPropertyName(MiniJSParser.ReservedPropertyNameContext ctx) { return p2.visitReservedPropertyName(ctx); }
    @Override public ASTNode visitLiteralPropertyName(MiniJSParser.LiteralPropertyNameContext ctx) { return p2.visitLiteralPropertyName(ctx); }
    @Override public ASTNode visitComputedPropertyName(MiniJSParser.ComputedPropertyNameContext ctx) { return visit(ctx.expression()); }
    @Override public ASTNode visitArrayPattern(MiniJSParser.ArrayPatternContext ctx) { return p2.visitArrayPattern(ctx); }
    @Override public ASTNode visitObjectPattern(MiniJSParser.ObjectPatternContext ctx) { return p2.visitObjectPattern(ctx); }
    @Override public ASTNode visitBindingElementSlot(MiniJSParser.BindingElementSlotContext ctx) { return ctx.bindingDefault() == null ? null : visit(ctx.bindingDefault()); }
    @Override public ASTNode visitBindingDefaultElem(MiniJSParser.BindingDefaultElemContext ctx) { return p2.visitBindingDefaultElem(ctx); }
    @Override public ASTNode visitKeyValueBindingProperty(MiniJSParser.KeyValueBindingPropertyContext ctx) { return p2.visitKeyValueBindingProperty(ctx); }
    @Override public ASTNode visitShorthandBindingProperty(MiniJSParser.ShorthandBindingPropertyContext ctx) { return p2.visitShorthandBindingProperty(ctx); }
    @Override public ASTNode visitObjectRestElem(MiniJSParser.ObjectRestElemContext ctx) { return p4.visitObjectRestElem(ctx); }
    @Override public ASTNode visitVarLetDeclaration(MiniJSParser.VarLetDeclarationContext ctx) { return p2.visitVarLetDeclaration(ctx); }
    @Override public ASTNode visitConstVariableDeclaration(MiniJSParser.ConstVariableDeclarationContext ctx) { return p2.visitConstVariableDeclaration(ctx); }
    @Override public ASTNode visitIdVariableDeclarator(MiniJSParser.IdVariableDeclaratorContext ctx) { return p2.visitIdVariableDeclarator(ctx); }
    @Override public ASTNode visitPatternVariableDeclarator(MiniJSParser.PatternVariableDeclaratorContext ctx) { return p2.visitPatternVariableDeclarator(ctx); }
    @Override public ASTNode visitConstVariableDeclarator(MiniJSParser.ConstVariableDeclaratorContext ctx) { return p2.visitConstVariableDeclarator(ctx); }

    // ==================== تفويض قسم الشخص الرابع (Identifiers & Functions) ====================

    @Override public ASTNode visitIdentifier(MiniJSParser.IdentifierContext ctx) { return p4.visitIdentifier(ctx); }
    @Override public ASTNode visitEmptyFormalParams(MiniJSParser.EmptyFormalParamsContext ctx) { return p4.visitEmptyFormalParams(ctx); }
    @Override public ASTNode visitRestOnlyFormalParams(MiniJSParser.RestOnlyFormalParamsContext ctx) { return p4.visitRestOnlyFormalParams(ctx); }
    @Override public ASTNode visitListFormalParams(MiniJSParser.ListFormalParamsContext ctx) { return p4.visitListFormalParams(ctx); }
    @Override public ASTNode visitFormalParameter(MiniJSParser.FormalParameterContext ctx) { return visit(ctx.bindingDefault()); }
    @Override public ASTNode visitIdBindingElement(MiniJSParser.IdBindingElementContext ctx) { return visit(ctx.identifierRule()); }
    @Override public ASTNode visitPatternBindingElement(MiniJSParser.PatternBindingElementContext ctx) { return visit(ctx.bindingPattern()); }
    @Override public ASTNode visitRestElement(MiniJSParser.RestElementContext ctx) { return p4.visitRestElement(ctx); }
    @Override public ASTNode visitFunctionBlockBody(MiniJSParser.FunctionBlockBodyContext ctx) { return visit(ctx.block()); }
    @Override public ASTNode visitFunctionDeclaration(MiniJSParser.FunctionDeclarationContext ctx) { return p4.visitFunctionDeclaration(ctx); }
    @Override public ASTNode visitFunctionExpression(MiniJSParser.FunctionExpressionContext ctx) { return p4.visitFunctionExpression(ctx); }
    @Override public ASTNode visitArrowFunctionExpression(MiniJSParser.ArrowFunctionExpressionContext ctx) { return p4.visitArrowFunctionExpression(ctx); }
    @Override public ASTNode visitParenArrowParams(MiniJSParser.ParenArrowParamsContext ctx) { return visit(ctx.formalParameters()); }
    @Override public ASTNode visitSingleIdArrowParam(MiniJSParser.SingleIdArrowParamContext ctx) { return visit(ctx.identifierRule()); }

    // ==================== تفويض قسم الشخص الخامس (Classes & ES Modules) ====================

    @Override public ASTNode visitRegularMethodDef(MiniJSParser.RegularMethodDefContext ctx) { return p5.visitRegularMethodDef(ctx); }
    @Override public ASTNode visitGetterMethodDef(MiniJSParser.GetterMethodDefContext ctx) { return p5.visitGetterMethodDef(ctx); }
    @Override public ASTNode visitSetterMethodDef(MiniJSParser.SetterMethodDefContext ctx) { return p5.visitSetterMethodDef(ctx); }
    @Override public ASTNode visitClassDeclaration(MiniJSParser.ClassDeclarationContext ctx) { return p5.visitClassDeclaration(ctx); }
    @Override public ASTNode visitClassExpression(MiniJSParser.ClassExpressionContext ctx) { return p5.visitClassExpression(ctx); }
    @Override public ASTNode visitClassBody(MiniJSParser.ClassBodyContext ctx) { return p5.visitClassBody(ctx); }
    @Override public ASTNode visitClassMethodElem(MiniJSParser.ClassMethodElemContext ctx) { return p5.visitClassMethodElem(ctx); }
    @Override public ASTNode visitClassFieldElem(MiniJSParser.ClassFieldElemContext ctx) { return p5.visitClassFieldElem(ctx); }
    @Override public ASTNode visitClassStaticBlockElem(MiniJSParser.ClassStaticBlockElemContext ctx) { return p5.visitClassStaticBlockElem(ctx); }
    @Override public ASTNode visitClassEmptyElem(MiniJSParser.ClassEmptyElemContext ctx) { return null; }
    @Override public ASTNode visitImportDeclaration(MiniJSParser.ImportDeclarationContext ctx) { return p5.visitImportDeclaration(ctx); }
    @Override public ASTNode visitSideEffectImportDeclaration(MiniJSParser.SideEffectImportDeclarationContext ctx) { return p5.visitSideEffectImportDeclaration(ctx); }
    @Override public ASTNode visitDefaultImportClause(MiniJSParser.DefaultImportClauseContext ctx) { return p5.visitDefaultImportClause(ctx); }
    @Override public ASTNode visitNamespaceOnlyImportClause(MiniJSParser.NamespaceOnlyImportClauseContext ctx) { return p5.visitNamespaceOnlyImportClause(ctx); }
    @Override public ASTNode visitNamedOnlyImportClause(MiniJSParser.NamedOnlyImportClauseContext ctx) { return p5.visitNamedOnlyImportClause(ctx); }
    @Override public ASTNode visitImportNamespaceSpecifier(MiniJSParser.ImportNamespaceSpecifierContext ctx) { return p5.visitImportNamespaceSpecifier(ctx); }
    @Override public ASTNode visitNamedImportsList(MiniJSParser.NamedImportsListContext ctx) { return p5.visitNamedImportsList(ctx); }
    @Override public ASTNode visitImportSpecifier(MiniJSParser.ImportSpecifierContext ctx) { return p5.visitImportSpecifier(ctx); }
    @Override public ASTNode visitExportDefaultDeclaration(MiniJSParser.ExportDefaultDeclarationContext ctx) { return p5.visitExportDefaultDeclaration(ctx); }
    @Override public ASTNode visitExportDeclDeclaration(MiniJSParser.ExportDeclDeclarationContext ctx) { return p5.visitExportDeclDeclaration(ctx); }
    @Override public ASTNode visitExportAllDeclaration(MiniJSParser.ExportAllDeclarationContext ctx) { return p5.visitExportAllDeclaration(ctx); }
    @Override public ASTNode visitExportNamedListDeclaration(MiniJSParser.ExportNamedListDeclarationContext ctx) { return p5.visitExportNamedListDeclaration(ctx); }
    @Override public ASTNode visitNamedExportsList(MiniJSParser.NamedExportsListContext ctx) { return p5.visitNamedExportsList(ctx); }
    @Override public ASTNode visitExportSpecifier(MiniJSParser.ExportSpecifierContext ctx) { return p5.visitExportSpecifier(ctx); }

    // ==================== تفويض قسم الشخص الأول (Expressions & Precedence) ====================

    @Override public ASTNode visitDotMemberExpression(MiniJSParser.DotMemberExpressionContext ctx) { return p1.visitDotMemberExpression(ctx); }
    @Override public ASTNode visitOptionalDotMemberExpression(MiniJSParser.OptionalDotMemberExpressionContext ctx) { return p1.visitOptionalDotMemberExpression(ctx); }
    @Override public ASTNode visitOptionalBracketMemberExpression(MiniJSParser.OptionalBracketMemberExpressionContext ctx) { return p1.visitOptionalBracketMemberExpression(ctx); }
    @Override public ASTNode visitBracketMemberExpression(MiniJSParser.BracketMemberExpressionContext ctx) { return p1.visitBracketMemberExpression(ctx); }
    @Override public ASTNode visitTaggedTemplateExpression(MiniJSParser.TaggedTemplateExpressionContext ctx) { return p1.visitTaggedTemplateExpression(ctx); }
    @Override public ASTNode visitNewExpression(MiniJSParser.NewExpressionContext ctx) { return p1.visitNewExpression(ctx); }
    @Override public ASTNode visitOptionalCallExpression(MiniJSParser.OptionalCallExpressionContext ctx) { return p1.visitOptionalCallExpression(ctx); }
    @Override public ASTNode visitCallExpression(MiniJSParser.CallExpressionContext ctx) { return p1.visitCallExpression(ctx); }
    @Override public ASTNode visitPostfixUpdateExpression(MiniJSParser.PostfixUpdateExpressionContext ctx) { return p1.visitPostfixUpdateExpression(ctx); }
    @Override public ASTNode visitPrefixExpression(MiniJSParser.PrefixExpressionContext ctx) { return p1.visitPrefixExpression(ctx); }
    @Override public ASTNode visitBinaryExpression(MiniJSParser.BinaryExpressionContext ctx) { return p1.visitBinaryExpression(ctx); }
    @Override public ASTNode visitLogicalExpression(MiniJSParser.LogicalExpressionContext ctx) { return p1.visitLogicalExpression(ctx); }
    @Override public ASTNode visitConditionalExpression(MiniJSParser.ConditionalExpressionContext ctx) { return p1.visitConditionalExpression(ctx); }
    @Override public ASTNode visitAssignmentExpression(MiniJSParser.AssignmentExpressionContext ctx) { return p1.visitAssignmentExpression(ctx); }
    @Override public ASTNode visitYieldExpression(MiniJSParser.YieldExpressionContext ctx) { return p1.visitYieldExpression(ctx); }
    @Override public ASTNode visitArrowExpr(MiniJSParser.ArrowExprContext ctx) { return visit(ctx.arrowFunction()); }
    @Override public ASTNode visitPrimaryExpr(MiniJSParser.PrimaryExprContext ctx) { return visit(ctx.primaryExpression()); }

    @Override public ASTNode visitNewCalleeDot(MiniJSParser.NewCalleeDotContext ctx) { return p1.visitNewCalleeDot(ctx); }
    @Override public ASTNode visitNewCalleeBracket(MiniJSParser.NewCalleeBracketContext ctx) { return p1.visitNewCalleeBracket(ctx); }
    @Override public ASTNode visitNewCalleeNestedNew(MiniJSParser.NewCalleeNestedNewContext ctx) { return p1.visitNewCalleeNestedNew(ctx); }
    @Override public ASTNode visitNewCalleePrimary(MiniJSParser.NewCalleePrimaryContext ctx) { return visit(ctx.primaryExpression()); }

    @Override public ASTNode visitIdentMemberName(MiniJSParser.IdentMemberNameContext ctx) { return visit(ctx.identifierRule()); }
    @Override public ASTNode visitPrivateMemberName(MiniJSParser.PrivateMemberNameContext ctx) { return p4.visitPrivateMemberName(ctx); }
    @Override public ASTNode visitKeywordMemberName(MiniJSParser.KeywordMemberNameContext ctx) { return p1.visitKeywordMemberName(ctx); }

    @Override public ASTNode visitThisExpression(MiniJSParser.ThisExpressionContext ctx) { return p1.visitThisExpression(ctx); }
    @Override public ASTNode visitSuperExpression(MiniJSParser.SuperExpressionContext ctx) { return p1.visitSuperExpression(ctx); }
    @Override public ASTNode visitIdentPrimaryExpr(MiniJSParser.IdentPrimaryExprContext ctx) { return visit(ctx.identifierRule()); }
    @Override public ASTNode visitLiteralPrimaryExpr(MiniJSParser.LiteralPrimaryExprContext ctx) { return visit(ctx.literalRule()); }
    @Override public ASTNode visitTemplatePrimaryExpr(MiniJSParser.TemplatePrimaryExprContext ctx) { return visit(ctx.templateLiteralRule()); }
    @Override public ASTNode visitArrayPrimaryExpr(MiniJSParser.ArrayPrimaryExprContext ctx) { return visit(ctx.arrayLiteral()); }
    @Override public ASTNode visitObjectPrimaryExpr(MiniJSParser.ObjectPrimaryExprContext ctx) { return visit(ctx.objectLiteral()); }
    @Override public ASTNode visitFuncPrimaryExpr(MiniJSParser.FuncPrimaryExprContext ctx) { return visit(ctx.functionExpressionRule()); }
    @Override public ASTNode visitClassPrimaryExpr(MiniJSParser.ClassPrimaryExprContext ctx) { return visit(ctx.classExpressionRule()); }
    @Override public ASTNode visitParenOrSequenceExpr(MiniJSParser.ParenOrSequenceExprContext ctx) { return p1.visitParenOrSequenceExpr(ctx); }

    @Override public ASTNode visitArgumentsList(MiniJSParser.ArgumentsListContext ctx) { return p1.visitArgumentsList(ctx); }
    @Override public ASTNode visitSpreadArgument(MiniJSParser.SpreadArgumentContext ctx) { return visit(ctx.spreadElementRule()); }
    @Override public ASTNode visitNormalArgument(MiniJSParser.NormalArgumentContext ctx) { return visit(ctx.expression()); }
}
