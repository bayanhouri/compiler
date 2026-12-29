// Generated from src/MiniJSParser.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link MiniJSParser}.
 */
public interface MiniJSParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by the {@code Program}
	 * labeled alternative in {@link MiniJSParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProgram(MiniJSParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Program}
	 * labeled alternative in {@link MiniJSParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProgram(MiniJSParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BlockStatement}
	 * labeled alternative in {@link MiniJSParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlockStatement(MiniJSParser.BlockStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BlockStatement}
	 * labeled alternative in {@link MiniJSParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlockStatement(MiniJSParser.BlockStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BlockStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterBlockStmt(MiniJSParser.BlockStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BlockStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitBlockStmt(MiniJSParser.BlockStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VarStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterVarStmt(MiniJSParser.VarStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VarStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitVarStmt(MiniJSParser.VarStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FuncDeclStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterFuncDeclStmt(MiniJSParser.FuncDeclStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FuncDeclStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitFuncDeclStmt(MiniJSParser.FuncDeclStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ClassDeclStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterClassDeclStmt(MiniJSParser.ClassDeclStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ClassDeclStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitClassDeclStmt(MiniJSParser.ClassDeclStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ImportStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterImportStmt(MiniJSParser.ImportStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ImportStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitImportStmt(MiniJSParser.ImportStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExportStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterExportStmt(MiniJSParser.ExportStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExportStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitExportStmt(MiniJSParser.ExportStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code EmptyStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterEmptyStmt(MiniJSParser.EmptyStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code EmptyStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitEmptyStmt(MiniJSParser.EmptyStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LabelledStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterLabelledStmt(MiniJSParser.LabelledStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LabelledStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitLabelledStmt(MiniJSParser.LabelledStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterExprStmt(MiniJSParser.ExprStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitExprStmt(MiniJSParser.ExprStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IfStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterIfStmt(MiniJSParser.IfStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IfStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitIfStmt(MiniJSParser.IfStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SwitchStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterSwitchStmt(MiniJSParser.SwitchStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SwitchStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitSwitchStmt(MiniJSParser.SwitchStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IterStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterIterStmt(MiniJSParser.IterStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IterStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitIterStmt(MiniJSParser.IterStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ContinueStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterContinueStmt(MiniJSParser.ContinueStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ContinueStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitContinueStmt(MiniJSParser.ContinueStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BreakStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterBreakStmt(MiniJSParser.BreakStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BreakStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitBreakStmt(MiniJSParser.BreakStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ReturnStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStmt(MiniJSParser.ReturnStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ReturnStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStmt(MiniJSParser.ReturnStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ThrowStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterThrowStmt(MiniJSParser.ThrowStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ThrowStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitThrowStmt(MiniJSParser.ThrowStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TryStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterTryStmt(MiniJSParser.TryStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TryStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitTryStmt(MiniJSParser.TryStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DebuggerStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterDebuggerStmt(MiniJSParser.DebuggerStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DebuggerStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitDebuggerStmt(MiniJSParser.DebuggerStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code EmptyStatement}
	 * labeled alternative in {@link MiniJSParser#emptyStatementRule}.
	 * @param ctx the parse tree
	 */
	void enterEmptyStatement(MiniJSParser.EmptyStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code EmptyStatement}
	 * labeled alternative in {@link MiniJSParser#emptyStatementRule}.
	 * @param ctx the parse tree
	 */
	void exitEmptyStatement(MiniJSParser.EmptyStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LabeledStatement}
	 * labeled alternative in {@link MiniJSParser#labelledStatementRule}.
	 * @param ctx the parse tree
	 */
	void enterLabeledStatement(MiniJSParser.LabeledStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LabeledStatement}
	 * labeled alternative in {@link MiniJSParser#labelledStatementRule}.
	 * @param ctx the parse tree
	 */
	void exitLabeledStatement(MiniJSParser.LabeledStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExpressionStatement}
	 * labeled alternative in {@link MiniJSParser#expressionStatementRule}.
	 * @param ctx the parse tree
	 */
	void enterExpressionStatement(MiniJSParser.ExpressionStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExpressionStatement}
	 * labeled alternative in {@link MiniJSParser#expressionStatementRule}.
	 * @param ctx the parse tree
	 */
	void exitExpressionStatement(MiniJSParser.ExpressionStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#eos}.
	 * @param ctx the parse tree
	 */
	void enterEos(MiniJSParser.EosContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#eos}.
	 * @param ctx the parse tree
	 */
	void exitEos(MiniJSParser.EosContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ReturnStatement}
	 * labeled alternative in {@link MiniJSParser#returnStatementRule}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatement(MiniJSParser.ReturnStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ReturnStatement}
	 * labeled alternative in {@link MiniJSParser#returnStatementRule}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatement(MiniJSParser.ReturnStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ThrowStatement}
	 * labeled alternative in {@link MiniJSParser#throwStatementRule}.
	 * @param ctx the parse tree
	 */
	void enterThrowStatement(MiniJSParser.ThrowStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ThrowStatement}
	 * labeled alternative in {@link MiniJSParser#throwStatementRule}.
	 * @param ctx the parse tree
	 */
	void exitThrowStatement(MiniJSParser.ThrowStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BreakStatement}
	 * labeled alternative in {@link MiniJSParser#breakStatementRule}.
	 * @param ctx the parse tree
	 */
	void enterBreakStatement(MiniJSParser.BreakStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BreakStatement}
	 * labeled alternative in {@link MiniJSParser#breakStatementRule}.
	 * @param ctx the parse tree
	 */
	void exitBreakStatement(MiniJSParser.BreakStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ContinueStatement}
	 * labeled alternative in {@link MiniJSParser#continueStatementRule}.
	 * @param ctx the parse tree
	 */
	void enterContinueStatement(MiniJSParser.ContinueStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ContinueStatement}
	 * labeled alternative in {@link MiniJSParser#continueStatementRule}.
	 * @param ctx the parse tree
	 */
	void exitContinueStatement(MiniJSParser.ContinueStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DebuggerStatement}
	 * labeled alternative in {@link MiniJSParser#debuggerStatementRule}.
	 * @param ctx the parse tree
	 */
	void enterDebuggerStatement(MiniJSParser.DebuggerStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DebuggerStatement}
	 * labeled alternative in {@link MiniJSParser#debuggerStatementRule}.
	 * @param ctx the parse tree
	 */
	void exitDebuggerStatement(MiniJSParser.DebuggerStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IfStatement}
	 * labeled alternative in {@link MiniJSParser#ifStatementRule}.
	 * @param ctx the parse tree
	 */
	void enterIfStatement(MiniJSParser.IfStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IfStatement}
	 * labeled alternative in {@link MiniJSParser#ifStatementRule}.
	 * @param ctx the parse tree
	 */
	void exitIfStatement(MiniJSParser.IfStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SwitchStatement}
	 * labeled alternative in {@link MiniJSParser#switchStatementRule}.
	 * @param ctx the parse tree
	 */
	void enterSwitchStatement(MiniJSParser.SwitchStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SwitchStatement}
	 * labeled alternative in {@link MiniJSParser#switchStatementRule}.
	 * @param ctx the parse tree
	 */
	void exitSwitchStatement(MiniJSParser.SwitchStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SwitchCaseBlock}
	 * labeled alternative in {@link MiniJSParser#caseBlock}.
	 * @param ctx the parse tree
	 */
	void enterSwitchCaseBlock(MiniJSParser.SwitchCaseBlockContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SwitchCaseBlock}
	 * labeled alternative in {@link MiniJSParser#caseBlock}.
	 * @param ctx the parse tree
	 */
	void exitSwitchCaseBlock(MiniJSParser.SwitchCaseBlockContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SwitchCaseClause}
	 * labeled alternative in {@link MiniJSParser#caseClause}.
	 * @param ctx the parse tree
	 */
	void enterSwitchCaseClause(MiniJSParser.SwitchCaseClauseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SwitchCaseClause}
	 * labeled alternative in {@link MiniJSParser#caseClause}.
	 * @param ctx the parse tree
	 */
	void exitSwitchCaseClause(MiniJSParser.SwitchCaseClauseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SwitchDefaultClause}
	 * labeled alternative in {@link MiniJSParser#defaultClause}.
	 * @param ctx the parse tree
	 */
	void enterSwitchDefaultClause(MiniJSParser.SwitchDefaultClauseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SwitchDefaultClause}
	 * labeled alternative in {@link MiniJSParser#defaultClause}.
	 * @param ctx the parse tree
	 */
	void exitSwitchDefaultClause(MiniJSParser.SwitchDefaultClauseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DoWhileStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void enterDoWhileStatement(MiniJSParser.DoWhileStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DoWhileStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void exitDoWhileStatement(MiniJSParser.DoWhileStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code WhileStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void enterWhileStatement(MiniJSParser.WhileStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code WhileStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void exitWhileStatement(MiniJSParser.WhileStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void enterForStatement(MiniJSParser.ForStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void exitForStatement(MiniJSParser.ForStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForInStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void enterForInStatement(MiniJSParser.ForInStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForInStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void exitForInStatement(MiniJSParser.ForInStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForOfStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void enterForOfStatement(MiniJSParser.ForOfStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForOfStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void exitForOfStatement(MiniJSParser.ForOfStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForAwaitOfStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void enterForAwaitOfStatement(MiniJSParser.ForAwaitOfStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForAwaitOfStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void exitForAwaitOfStatement(MiniJSParser.ForAwaitOfStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForInitVar}
	 * labeled alternative in {@link MiniJSParser#forInit}.
	 * @param ctx the parse tree
	 */
	void enterForInitVar(MiniJSParser.ForInitVarContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForInitVar}
	 * labeled alternative in {@link MiniJSParser#forInit}.
	 * @param ctx the parse tree
	 */
	void exitForInitVar(MiniJSParser.ForInitVarContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForInitExpr}
	 * labeled alternative in {@link MiniJSParser#forInit}.
	 * @param ctx the parse tree
	 */
	void enterForInitExpr(MiniJSParser.ForInitExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForInitExpr}
	 * labeled alternative in {@link MiniJSParser#forInit}.
	 * @param ctx the parse tree
	 */
	void exitForInitExpr(MiniJSParser.ForInitExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForEachVarDecl}
	 * labeled alternative in {@link MiniJSParser#forEachTarget}.
	 * @param ctx the parse tree
	 */
	void enterForEachVarDecl(MiniJSParser.ForEachVarDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForEachVarDecl}
	 * labeled alternative in {@link MiniJSParser#forEachTarget}.
	 * @param ctx the parse tree
	 */
	void exitForEachVarDecl(MiniJSParser.ForEachVarDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForEachExpr}
	 * labeled alternative in {@link MiniJSParser#forEachTarget}.
	 * @param ctx the parse tree
	 */
	void enterForEachExpr(MiniJSParser.ForEachExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForEachExpr}
	 * labeled alternative in {@link MiniJSParser#forEachTarget}.
	 * @param ctx the parse tree
	 */
	void exitForEachExpr(MiniJSParser.ForEachExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TryStatement}
	 * labeled alternative in {@link MiniJSParser#tryStatementRule}.
	 * @param ctx the parse tree
	 */
	void enterTryStatement(MiniJSParser.TryStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TryStatement}
	 * labeled alternative in {@link MiniJSParser#tryStatementRule}.
	 * @param ctx the parse tree
	 */
	void exitTryStatement(MiniJSParser.TryStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code CatchClause}
	 * labeled alternative in {@link MiniJSParser#catchClauseRule}.
	 * @param ctx the parse tree
	 */
	void enterCatchClause(MiniJSParser.CatchClauseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code CatchClause}
	 * labeled alternative in {@link MiniJSParser#catchClauseRule}.
	 * @param ctx the parse tree
	 */
	void exitCatchClause(MiniJSParser.CatchClauseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FinallyClause}
	 * labeled alternative in {@link MiniJSParser#finallyClauseRule}.
	 * @param ctx the parse tree
	 */
	void enterFinallyClause(MiniJSParser.FinallyClauseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FinallyClause}
	 * labeled alternative in {@link MiniJSParser#finallyClauseRule}.
	 * @param ctx the parse tree
	 */
	void exitFinallyClause(MiniJSParser.FinallyClauseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Literal}
	 * labeled alternative in {@link MiniJSParser#literalRule}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(MiniJSParser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Literal}
	 * labeled alternative in {@link MiniJSParser#literalRule}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(MiniJSParser.LiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ModuleSourceLiteral}
	 * labeled alternative in {@link MiniJSParser#moduleSource}.
	 * @param ctx the parse tree
	 */
	void enterModuleSourceLiteral(MiniJSParser.ModuleSourceLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ModuleSourceLiteral}
	 * labeled alternative in {@link MiniJSParser#moduleSource}.
	 * @param ctx the parse tree
	 */
	void exitModuleSourceLiteral(MiniJSParser.ModuleSourceLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TemplateLiteral}
	 * labeled alternative in {@link MiniJSParser#templateLiteralRule}.
	 * @param ctx the parse tree
	 */
	void enterTemplateLiteral(MiniJSParser.TemplateLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TemplateLiteral}
	 * labeled alternative in {@link MiniJSParser#templateLiteralRule}.
	 * @param ctx the parse tree
	 */
	void exitTemplateLiteral(MiniJSParser.TemplateLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TemplateChunkPart}
	 * labeled alternative in {@link MiniJSParser#templatePart}.
	 * @param ctx the parse tree
	 */
	void enterTemplateChunkPart(MiniJSParser.TemplateChunkPartContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TemplateChunkPart}
	 * labeled alternative in {@link MiniJSParser#templatePart}.
	 * @param ctx the parse tree
	 */
	void exitTemplateChunkPart(MiniJSParser.TemplateChunkPartContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TemplateExprPart}
	 * labeled alternative in {@link MiniJSParser#templatePart}.
	 * @param ctx the parse tree
	 */
	void enterTemplateExprPart(MiniJSParser.TemplateExprPartContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TemplateExprPart}
	 * labeled alternative in {@link MiniJSParser#templatePart}.
	 * @param ctx the parse tree
	 */
	void exitTemplateExprPart(MiniJSParser.TemplateExprPartContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SpreadElement}
	 * labeled alternative in {@link MiniJSParser#spreadElementRule}.
	 * @param ctx the parse tree
	 */
	void enterSpreadElement(MiniJSParser.SpreadElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SpreadElement}
	 * labeled alternative in {@link MiniJSParser#spreadElementRule}.
	 * @param ctx the parse tree
	 */
	void exitSpreadElement(MiniJSParser.SpreadElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrayExpression}
	 * labeled alternative in {@link MiniJSParser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void enterArrayExpression(MiniJSParser.ArrayExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrayExpression}
	 * labeled alternative in {@link MiniJSParser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void exitArrayExpression(MiniJSParser.ArrayExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrayElementSlot}
	 * labeled alternative in {@link MiniJSParser#arraySlot}.
	 * @param ctx the parse tree
	 */
	void enterArrayElementSlot(MiniJSParser.ArrayElementSlotContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrayElementSlot}
	 * labeled alternative in {@link MiniJSParser#arraySlot}.
	 * @param ctx the parse tree
	 */
	void exitArrayElementSlot(MiniJSParser.ArrayElementSlotContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SpreadArrayElem}
	 * labeled alternative in {@link MiniJSParser#arrayElement}.
	 * @param ctx the parse tree
	 */
	void enterSpreadArrayElem(MiniJSParser.SpreadArrayElemContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SpreadArrayElem}
	 * labeled alternative in {@link MiniJSParser#arrayElement}.
	 * @param ctx the parse tree
	 */
	void exitSpreadArrayElem(MiniJSParser.SpreadArrayElemContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NormalArrayElem}
	 * labeled alternative in {@link MiniJSParser#arrayElement}.
	 * @param ctx the parse tree
	 */
	void enterNormalArrayElem(MiniJSParser.NormalArrayElemContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NormalArrayElem}
	 * labeled alternative in {@link MiniJSParser#arrayElement}.
	 * @param ctx the parse tree
	 */
	void exitNormalArrayElem(MiniJSParser.NormalArrayElemContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectExpression}
	 * labeled alternative in {@link MiniJSParser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void enterObjectExpression(MiniJSParser.ObjectExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectExpression}
	 * labeled alternative in {@link MiniJSParser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void exitObjectExpression(MiniJSParser.ObjectExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code KeyValueProperty}
	 * labeled alternative in {@link MiniJSParser#propertyDefinition}.
	 * @param ctx the parse tree
	 */
	void enterKeyValueProperty(MiniJSParser.KeyValuePropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code KeyValueProperty}
	 * labeled alternative in {@link MiniJSParser#propertyDefinition}.
	 * @param ctx the parse tree
	 */
	void exitKeyValueProperty(MiniJSParser.KeyValuePropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MethodProperty}
	 * labeled alternative in {@link MiniJSParser#propertyDefinition}.
	 * @param ctx the parse tree
	 */
	void enterMethodProperty(MiniJSParser.MethodPropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MethodProperty}
	 * labeled alternative in {@link MiniJSParser#propertyDefinition}.
	 * @param ctx the parse tree
	 */
	void exitMethodProperty(MiniJSParser.MethodPropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ShorthandProperty}
	 * labeled alternative in {@link MiniJSParser#propertyDefinition}.
	 * @param ctx the parse tree
	 */
	void enterShorthandProperty(MiniJSParser.ShorthandPropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ShorthandProperty}
	 * labeled alternative in {@link MiniJSParser#propertyDefinition}.
	 * @param ctx the parse tree
	 */
	void exitShorthandProperty(MiniJSParser.ShorthandPropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SpreadProperty}
	 * labeled alternative in {@link MiniJSParser#propertyDefinition}.
	 * @param ctx the parse tree
	 */
	void enterSpreadProperty(MiniJSParser.SpreadPropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SpreadProperty}
	 * labeled alternative in {@link MiniJSParser#propertyDefinition}.
	 * @param ctx the parse tree
	 */
	void exitSpreadProperty(MiniJSParser.SpreadPropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IdentifierPropertyName}
	 * labeled alternative in {@link MiniJSParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void enterIdentifierPropertyName(MiniJSParser.IdentifierPropertyNameContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IdentifierPropertyName}
	 * labeled alternative in {@link MiniJSParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void exitIdentifierPropertyName(MiniJSParser.IdentifierPropertyNameContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ReservedPropertyName}
	 * labeled alternative in {@link MiniJSParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void enterReservedPropertyName(MiniJSParser.ReservedPropertyNameContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ReservedPropertyName}
	 * labeled alternative in {@link MiniJSParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void exitReservedPropertyName(MiniJSParser.ReservedPropertyNameContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LiteralPropertyName}
	 * labeled alternative in {@link MiniJSParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void enterLiteralPropertyName(MiniJSParser.LiteralPropertyNameContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LiteralPropertyName}
	 * labeled alternative in {@link MiniJSParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void exitLiteralPropertyName(MiniJSParser.LiteralPropertyNameContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ComputedPropertyName}
	 * labeled alternative in {@link MiniJSParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void enterComputedPropertyName(MiniJSParser.ComputedPropertyNameContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ComputedPropertyName}
	 * labeled alternative in {@link MiniJSParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void exitComputedPropertyName(MiniJSParser.ComputedPropertyNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#reservedWord}.
	 * @param ctx the parse tree
	 */
	void enterReservedWord(MiniJSParser.ReservedWordContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#reservedWord}.
	 * @param ctx the parse tree
	 */
	void exitReservedWord(MiniJSParser.ReservedWordContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrayPattern}
	 * labeled alternative in {@link MiniJSParser#bindingPattern}.
	 * @param ctx the parse tree
	 */
	void enterArrayPattern(MiniJSParser.ArrayPatternContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrayPattern}
	 * labeled alternative in {@link MiniJSParser#bindingPattern}.
	 * @param ctx the parse tree
	 */
	void exitArrayPattern(MiniJSParser.ArrayPatternContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectPattern}
	 * labeled alternative in {@link MiniJSParser#bindingPattern}.
	 * @param ctx the parse tree
	 */
	void enterObjectPattern(MiniJSParser.ObjectPatternContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectPattern}
	 * labeled alternative in {@link MiniJSParser#bindingPattern}.
	 * @param ctx the parse tree
	 */
	void exitObjectPattern(MiniJSParser.ObjectPatternContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BindingElementSlot}
	 * labeled alternative in {@link MiniJSParser#bindingSlot}.
	 * @param ctx the parse tree
	 */
	void enterBindingElementSlot(MiniJSParser.BindingElementSlotContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BindingElementSlot}
	 * labeled alternative in {@link MiniJSParser#bindingSlot}.
	 * @param ctx the parse tree
	 */
	void exitBindingElementSlot(MiniJSParser.BindingElementSlotContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BindingDefaultElem}
	 * labeled alternative in {@link MiniJSParser#bindingDefault}.
	 * @param ctx the parse tree
	 */
	void enterBindingDefaultElem(MiniJSParser.BindingDefaultElemContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BindingDefaultElem}
	 * labeled alternative in {@link MiniJSParser#bindingDefault}.
	 * @param ctx the parse tree
	 */
	void exitBindingDefaultElem(MiniJSParser.BindingDefaultElemContext ctx);
	/**
	 * Enter a parse tree produced by the {@code KeyValueBindingProperty}
	 * labeled alternative in {@link MiniJSParser#bindingProperty}.
	 * @param ctx the parse tree
	 */
	void enterKeyValueBindingProperty(MiniJSParser.KeyValueBindingPropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code KeyValueBindingProperty}
	 * labeled alternative in {@link MiniJSParser#bindingProperty}.
	 * @param ctx the parse tree
	 */
	void exitKeyValueBindingProperty(MiniJSParser.KeyValueBindingPropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ShorthandBindingProperty}
	 * labeled alternative in {@link MiniJSParser#bindingProperty}.
	 * @param ctx the parse tree
	 */
	void enterShorthandBindingProperty(MiniJSParser.ShorthandBindingPropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ShorthandBindingProperty}
	 * labeled alternative in {@link MiniJSParser#bindingProperty}.
	 * @param ctx the parse tree
	 */
	void exitShorthandBindingProperty(MiniJSParser.ShorthandBindingPropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectRestElem}
	 * labeled alternative in {@link MiniJSParser#objectRest}.
	 * @param ctx the parse tree
	 */
	void enterObjectRestElem(MiniJSParser.ObjectRestElemContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectRestElem}
	 * labeled alternative in {@link MiniJSParser#objectRest}.
	 * @param ctx the parse tree
	 */
	void exitObjectRestElem(MiniJSParser.ObjectRestElemContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VarLetDeclaration}
	 * labeled alternative in {@link MiniJSParser#variableStatement}.
	 * @param ctx the parse tree
	 */
	void enterVarLetDeclaration(MiniJSParser.VarLetDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VarLetDeclaration}
	 * labeled alternative in {@link MiniJSParser#variableStatement}.
	 * @param ctx the parse tree
	 */
	void exitVarLetDeclaration(MiniJSParser.VarLetDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ConstVariableDeclaration}
	 * labeled alternative in {@link MiniJSParser#variableStatement}.
	 * @param ctx the parse tree
	 */
	void enterConstVariableDeclaration(MiniJSParser.ConstVariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ConstVariableDeclaration}
	 * labeled alternative in {@link MiniJSParser#variableStatement}.
	 * @param ctx the parse tree
	 */
	void exitConstVariableDeclaration(MiniJSParser.ConstVariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IdVariableDeclarator}
	 * labeled alternative in {@link MiniJSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterIdVariableDeclarator(MiniJSParser.IdVariableDeclaratorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IdVariableDeclarator}
	 * labeled alternative in {@link MiniJSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitIdVariableDeclarator(MiniJSParser.IdVariableDeclaratorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PatternVariableDeclarator}
	 * labeled alternative in {@link MiniJSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterPatternVariableDeclarator(MiniJSParser.PatternVariableDeclaratorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PatternVariableDeclarator}
	 * labeled alternative in {@link MiniJSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitPatternVariableDeclarator(MiniJSParser.PatternVariableDeclaratorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ConstVariableDeclarator}
	 * labeled alternative in {@link MiniJSParser#constDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterConstVariableDeclarator(MiniJSParser.ConstVariableDeclaratorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ConstVariableDeclarator}
	 * labeled alternative in {@link MiniJSParser#constDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitConstVariableDeclarator(MiniJSParser.ConstVariableDeclaratorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Identifier}
	 * labeled alternative in {@link MiniJSParser#identifierRule}.
	 * @param ctx the parse tree
	 */
	void enterIdentifier(MiniJSParser.IdentifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Identifier}
	 * labeled alternative in {@link MiniJSParser#identifierRule}.
	 * @param ctx the parse tree
	 */
	void exitIdentifier(MiniJSParser.IdentifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code EmptyFormalParams}
	 * labeled alternative in {@link MiniJSParser#formalParameters}.
	 * @param ctx the parse tree
	 */
	void enterEmptyFormalParams(MiniJSParser.EmptyFormalParamsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code EmptyFormalParams}
	 * labeled alternative in {@link MiniJSParser#formalParameters}.
	 * @param ctx the parse tree
	 */
	void exitEmptyFormalParams(MiniJSParser.EmptyFormalParamsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code RestOnlyFormalParams}
	 * labeled alternative in {@link MiniJSParser#formalParameters}.
	 * @param ctx the parse tree
	 */
	void enterRestOnlyFormalParams(MiniJSParser.RestOnlyFormalParamsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code RestOnlyFormalParams}
	 * labeled alternative in {@link MiniJSParser#formalParameters}.
	 * @param ctx the parse tree
	 */
	void exitRestOnlyFormalParams(MiniJSParser.RestOnlyFormalParamsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ListFormalParams}
	 * labeled alternative in {@link MiniJSParser#formalParameters}.
	 * @param ctx the parse tree
	 */
	void enterListFormalParams(MiniJSParser.ListFormalParamsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ListFormalParams}
	 * labeled alternative in {@link MiniJSParser#formalParameters}.
	 * @param ctx the parse tree
	 */
	void exitListFormalParams(MiniJSParser.ListFormalParamsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FormalParameter}
	 * labeled alternative in {@link MiniJSParser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterFormalParameter(MiniJSParser.FormalParameterContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FormalParameter}
	 * labeled alternative in {@link MiniJSParser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitFormalParameter(MiniJSParser.FormalParameterContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IdBindingElement}
	 * labeled alternative in {@link MiniJSParser#bindingElement}.
	 * @param ctx the parse tree
	 */
	void enterIdBindingElement(MiniJSParser.IdBindingElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IdBindingElement}
	 * labeled alternative in {@link MiniJSParser#bindingElement}.
	 * @param ctx the parse tree
	 */
	void exitIdBindingElement(MiniJSParser.IdBindingElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PatternBindingElement}
	 * labeled alternative in {@link MiniJSParser#bindingElement}.
	 * @param ctx the parse tree
	 */
	void enterPatternBindingElement(MiniJSParser.PatternBindingElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PatternBindingElement}
	 * labeled alternative in {@link MiniJSParser#bindingElement}.
	 * @param ctx the parse tree
	 */
	void exitPatternBindingElement(MiniJSParser.PatternBindingElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code RestElement}
	 * labeled alternative in {@link MiniJSParser#restParameterRule}.
	 * @param ctx the parse tree
	 */
	void enterRestElement(MiniJSParser.RestElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code RestElement}
	 * labeled alternative in {@link MiniJSParser#restParameterRule}.
	 * @param ctx the parse tree
	 */
	void exitRestElement(MiniJSParser.RestElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FunctionBlockBody}
	 * labeled alternative in {@link MiniJSParser#functionBody}.
	 * @param ctx the parse tree
	 */
	void enterFunctionBlockBody(MiniJSParser.FunctionBlockBodyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FunctionBlockBody}
	 * labeled alternative in {@link MiniJSParser#functionBody}.
	 * @param ctx the parse tree
	 */
	void exitFunctionBlockBody(MiniJSParser.FunctionBlockBodyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FunctionDeclaration}
	 * labeled alternative in {@link MiniJSParser#functionDeclarationRule}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDeclaration(MiniJSParser.FunctionDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FunctionDeclaration}
	 * labeled alternative in {@link MiniJSParser#functionDeclarationRule}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDeclaration(MiniJSParser.FunctionDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FunctionExpression}
	 * labeled alternative in {@link MiniJSParser#functionExpressionRule}.
	 * @param ctx the parse tree
	 */
	void enterFunctionExpression(MiniJSParser.FunctionExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FunctionExpression}
	 * labeled alternative in {@link MiniJSParser#functionExpressionRule}.
	 * @param ctx the parse tree
	 */
	void exitFunctionExpression(MiniJSParser.FunctionExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrowFunctionExpression}
	 * labeled alternative in {@link MiniJSParser#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void enterArrowFunctionExpression(MiniJSParser.ArrowFunctionExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrowFunctionExpression}
	 * labeled alternative in {@link MiniJSParser#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void exitArrowFunctionExpression(MiniJSParser.ArrowFunctionExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParenArrowParams}
	 * labeled alternative in {@link MiniJSParser#arrowParameters}.
	 * @param ctx the parse tree
	 */
	void enterParenArrowParams(MiniJSParser.ParenArrowParamsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParenArrowParams}
	 * labeled alternative in {@link MiniJSParser#arrowParameters}.
	 * @param ctx the parse tree
	 */
	void exitParenArrowParams(MiniJSParser.ParenArrowParamsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SingleIdArrowParam}
	 * labeled alternative in {@link MiniJSParser#arrowParameters}.
	 * @param ctx the parse tree
	 */
	void enterSingleIdArrowParam(MiniJSParser.SingleIdArrowParamContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SingleIdArrowParam}
	 * labeled alternative in {@link MiniJSParser#arrowParameters}.
	 * @param ctx the parse tree
	 */
	void exitSingleIdArrowParam(MiniJSParser.SingleIdArrowParamContext ctx);
	/**
	 * Enter a parse tree produced by the {@code RegularMethodDef}
	 * labeled alternative in {@link MiniJSParser#methodDefinition}.
	 * @param ctx the parse tree
	 */
	void enterRegularMethodDef(MiniJSParser.RegularMethodDefContext ctx);
	/**
	 * Exit a parse tree produced by the {@code RegularMethodDef}
	 * labeled alternative in {@link MiniJSParser#methodDefinition}.
	 * @param ctx the parse tree
	 */
	void exitRegularMethodDef(MiniJSParser.RegularMethodDefContext ctx);
	/**
	 * Enter a parse tree produced by the {@code GetterMethodDef}
	 * labeled alternative in {@link MiniJSParser#methodDefinition}.
	 * @param ctx the parse tree
	 */
	void enterGetterMethodDef(MiniJSParser.GetterMethodDefContext ctx);
	/**
	 * Exit a parse tree produced by the {@code GetterMethodDef}
	 * labeled alternative in {@link MiniJSParser#methodDefinition}.
	 * @param ctx the parse tree
	 */
	void exitGetterMethodDef(MiniJSParser.GetterMethodDefContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SetterMethodDef}
	 * labeled alternative in {@link MiniJSParser#methodDefinition}.
	 * @param ctx the parse tree
	 */
	void enterSetterMethodDef(MiniJSParser.SetterMethodDefContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SetterMethodDef}
	 * labeled alternative in {@link MiniJSParser#methodDefinition}.
	 * @param ctx the parse tree
	 */
	void exitSetterMethodDef(MiniJSParser.SetterMethodDefContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ClassDeclaration}
	 * labeled alternative in {@link MiniJSParser#classDeclarationRule}.
	 * @param ctx the parse tree
	 */
	void enterClassDeclaration(MiniJSParser.ClassDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ClassDeclaration}
	 * labeled alternative in {@link MiniJSParser#classDeclarationRule}.
	 * @param ctx the parse tree
	 */
	void exitClassDeclaration(MiniJSParser.ClassDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ClassExpression}
	 * labeled alternative in {@link MiniJSParser#classExpressionRule}.
	 * @param ctx the parse tree
	 */
	void enterClassExpression(MiniJSParser.ClassExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ClassExpression}
	 * labeled alternative in {@link MiniJSParser#classExpressionRule}.
	 * @param ctx the parse tree
	 */
	void exitClassExpression(MiniJSParser.ClassExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ClassBody}
	 * labeled alternative in {@link MiniJSParser#classBodyRule}.
	 * @param ctx the parse tree
	 */
	void enterClassBody(MiniJSParser.ClassBodyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ClassBody}
	 * labeled alternative in {@link MiniJSParser#classBodyRule}.
	 * @param ctx the parse tree
	 */
	void exitClassBody(MiniJSParser.ClassBodyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ClassMethodElem}
	 * labeled alternative in {@link MiniJSParser#classElement}.
	 * @param ctx the parse tree
	 */
	void enterClassMethodElem(MiniJSParser.ClassMethodElemContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ClassMethodElem}
	 * labeled alternative in {@link MiniJSParser#classElement}.
	 * @param ctx the parse tree
	 */
	void exitClassMethodElem(MiniJSParser.ClassMethodElemContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ClassFieldElem}
	 * labeled alternative in {@link MiniJSParser#classElement}.
	 * @param ctx the parse tree
	 */
	void enterClassFieldElem(MiniJSParser.ClassFieldElemContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ClassFieldElem}
	 * labeled alternative in {@link MiniJSParser#classElement}.
	 * @param ctx the parse tree
	 */
	void exitClassFieldElem(MiniJSParser.ClassFieldElemContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ClassStaticBlockElem}
	 * labeled alternative in {@link MiniJSParser#classElement}.
	 * @param ctx the parse tree
	 */
	void enterClassStaticBlockElem(MiniJSParser.ClassStaticBlockElemContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ClassStaticBlockElem}
	 * labeled alternative in {@link MiniJSParser#classElement}.
	 * @param ctx the parse tree
	 */
	void exitClassStaticBlockElem(MiniJSParser.ClassStaticBlockElemContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ClassEmptyElem}
	 * labeled alternative in {@link MiniJSParser#classElement}.
	 * @param ctx the parse tree
	 */
	void enterClassEmptyElem(MiniJSParser.ClassEmptyElemContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ClassEmptyElem}
	 * labeled alternative in {@link MiniJSParser#classElement}.
	 * @param ctx the parse tree
	 */
	void exitClassEmptyElem(MiniJSParser.ClassEmptyElemContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ImportDeclaration}
	 * labeled alternative in {@link MiniJSParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void enterImportDeclaration(MiniJSParser.ImportDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ImportDeclaration}
	 * labeled alternative in {@link MiniJSParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void exitImportDeclaration(MiniJSParser.ImportDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SideEffectImportDeclaration}
	 * labeled alternative in {@link MiniJSParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void enterSideEffectImportDeclaration(MiniJSParser.SideEffectImportDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SideEffectImportDeclaration}
	 * labeled alternative in {@link MiniJSParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void exitSideEffectImportDeclaration(MiniJSParser.SideEffectImportDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DefaultImportClause}
	 * labeled alternative in {@link MiniJSParser#importClause}.
	 * @param ctx the parse tree
	 */
	void enterDefaultImportClause(MiniJSParser.DefaultImportClauseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DefaultImportClause}
	 * labeled alternative in {@link MiniJSParser#importClause}.
	 * @param ctx the parse tree
	 */
	void exitDefaultImportClause(MiniJSParser.DefaultImportClauseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NamespaceOnlyImportClause}
	 * labeled alternative in {@link MiniJSParser#importClause}.
	 * @param ctx the parse tree
	 */
	void enterNamespaceOnlyImportClause(MiniJSParser.NamespaceOnlyImportClauseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NamespaceOnlyImportClause}
	 * labeled alternative in {@link MiniJSParser#importClause}.
	 * @param ctx the parse tree
	 */
	void exitNamespaceOnlyImportClause(MiniJSParser.NamespaceOnlyImportClauseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NamedOnlyImportClause}
	 * labeled alternative in {@link MiniJSParser#importClause}.
	 * @param ctx the parse tree
	 */
	void enterNamedOnlyImportClause(MiniJSParser.NamedOnlyImportClauseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NamedOnlyImportClause}
	 * labeled alternative in {@link MiniJSParser#importClause}.
	 * @param ctx the parse tree
	 */
	void exitNamedOnlyImportClause(MiniJSParser.NamedOnlyImportClauseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ImportNamespaceSpecifier}
	 * labeled alternative in {@link MiniJSParser#nameSpaceImport}.
	 * @param ctx the parse tree
	 */
	void enterImportNamespaceSpecifier(MiniJSParser.ImportNamespaceSpecifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ImportNamespaceSpecifier}
	 * labeled alternative in {@link MiniJSParser#nameSpaceImport}.
	 * @param ctx the parse tree
	 */
	void exitImportNamespaceSpecifier(MiniJSParser.ImportNamespaceSpecifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NamedImportsList}
	 * labeled alternative in {@link MiniJSParser#namedImports}.
	 * @param ctx the parse tree
	 */
	void enterNamedImportsList(MiniJSParser.NamedImportsListContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NamedImportsList}
	 * labeled alternative in {@link MiniJSParser#namedImports}.
	 * @param ctx the parse tree
	 */
	void exitNamedImportsList(MiniJSParser.NamedImportsListContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ImportSpecifier}
	 * labeled alternative in {@link MiniJSParser#importSpecifierRule}.
	 * @param ctx the parse tree
	 */
	void enterImportSpecifier(MiniJSParser.ImportSpecifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ImportSpecifier}
	 * labeled alternative in {@link MiniJSParser#importSpecifierRule}.
	 * @param ctx the parse tree
	 */
	void exitImportSpecifier(MiniJSParser.ImportSpecifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExportDefaultDeclaration}
	 * labeled alternative in {@link MiniJSParser#exportStatement}.
	 * @param ctx the parse tree
	 */
	void enterExportDefaultDeclaration(MiniJSParser.ExportDefaultDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExportDefaultDeclaration}
	 * labeled alternative in {@link MiniJSParser#exportStatement}.
	 * @param ctx the parse tree
	 */
	void exitExportDefaultDeclaration(MiniJSParser.ExportDefaultDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExportDeclDeclaration}
	 * labeled alternative in {@link MiniJSParser#exportStatement}.
	 * @param ctx the parse tree
	 */
	void enterExportDeclDeclaration(MiniJSParser.ExportDeclDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExportDeclDeclaration}
	 * labeled alternative in {@link MiniJSParser#exportStatement}.
	 * @param ctx the parse tree
	 */
	void exitExportDeclDeclaration(MiniJSParser.ExportDeclDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExportAllDeclaration}
	 * labeled alternative in {@link MiniJSParser#exportStatement}.
	 * @param ctx the parse tree
	 */
	void enterExportAllDeclaration(MiniJSParser.ExportAllDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExportAllDeclaration}
	 * labeled alternative in {@link MiniJSParser#exportStatement}.
	 * @param ctx the parse tree
	 */
	void exitExportAllDeclaration(MiniJSParser.ExportAllDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExportNamedListDeclaration}
	 * labeled alternative in {@link MiniJSParser#exportStatement}.
	 * @param ctx the parse tree
	 */
	void enterExportNamedListDeclaration(MiniJSParser.ExportNamedListDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExportNamedListDeclaration}
	 * labeled alternative in {@link MiniJSParser#exportStatement}.
	 * @param ctx the parse tree
	 */
	void exitExportNamedListDeclaration(MiniJSParser.ExportNamedListDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NamedExportsList}
	 * labeled alternative in {@link MiniJSParser#namedExports}.
	 * @param ctx the parse tree
	 */
	void enterNamedExportsList(MiniJSParser.NamedExportsListContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NamedExportsList}
	 * labeled alternative in {@link MiniJSParser#namedExports}.
	 * @param ctx the parse tree
	 */
	void exitNamedExportsList(MiniJSParser.NamedExportsListContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExportSpecifier}
	 * labeled alternative in {@link MiniJSParser#exportSpecifierRule}.
	 * @param ctx the parse tree
	 */
	void enterExportSpecifier(MiniJSParser.ExportSpecifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExportSpecifier}
	 * labeled alternative in {@link MiniJSParser#exportSpecifierRule}.
	 * @param ctx the parse tree
	 */
	void exitExportSpecifier(MiniJSParser.ExportSpecifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code YieldExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterYieldExpression(MiniJSParser.YieldExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code YieldExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitYieldExpression(MiniJSParser.YieldExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DotMemberExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterDotMemberExpression(MiniJSParser.DotMemberExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DotMemberExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitDotMemberExpression(MiniJSParser.DotMemberExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NewExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterNewExpression(MiniJSParser.NewExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NewExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitNewExpression(MiniJSParser.NewExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ConditionalExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterConditionalExpression(MiniJSParser.ConditionalExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ConditionalExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitConditionalExpression(MiniJSParser.ConditionalExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code OptionalDotMemberExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterOptionalDotMemberExpression(MiniJSParser.OptionalDotMemberExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code OptionalDotMemberExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitOptionalDotMemberExpression(MiniJSParser.OptionalDotMemberExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code OptionalBracketMemberExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterOptionalBracketMemberExpression(MiniJSParser.OptionalBracketMemberExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code OptionalBracketMemberExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitOptionalBracketMemberExpression(MiniJSParser.OptionalBracketMemberExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PostfixUpdateExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterPostfixUpdateExpression(MiniJSParser.PostfixUpdateExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PostfixUpdateExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitPostfixUpdateExpression(MiniJSParser.PostfixUpdateExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LogicalExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalExpression(MiniJSParser.LogicalExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LogicalExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalExpression(MiniJSParser.LogicalExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code OptionalCallExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterOptionalCallExpression(MiniJSParser.OptionalCallExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code OptionalCallExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitOptionalCallExpression(MiniJSParser.OptionalCallExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BinaryExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterBinaryExpression(MiniJSParser.BinaryExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BinaryExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitBinaryExpression(MiniJSParser.BinaryExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AssignmentExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentExpression(MiniJSParser.AssignmentExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AssignmentExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentExpression(MiniJSParser.AssignmentExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TaggedTemplateExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterTaggedTemplateExpression(MiniJSParser.TaggedTemplateExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TaggedTemplateExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitTaggedTemplateExpression(MiniJSParser.TaggedTemplateExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PrefixExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterPrefixExpression(MiniJSParser.PrefixExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PrefixExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitPrefixExpression(MiniJSParser.PrefixExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BracketMemberExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterBracketMemberExpression(MiniJSParser.BracketMemberExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BracketMemberExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitBracketMemberExpression(MiniJSParser.BracketMemberExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrowExpr}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterArrowExpr(MiniJSParser.ArrowExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrowExpr}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitArrowExpr(MiniJSParser.ArrowExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterPrimaryExpr(MiniJSParser.PrimaryExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitPrimaryExpr(MiniJSParser.PrimaryExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code CallExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterCallExpression(MiniJSParser.CallExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code CallExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitCallExpression(MiniJSParser.CallExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NewCalleeBracket}
	 * labeled alternative in {@link MiniJSParser#newCallee}.
	 * @param ctx the parse tree
	 */
	void enterNewCalleeBracket(MiniJSParser.NewCalleeBracketContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NewCalleeBracket}
	 * labeled alternative in {@link MiniJSParser#newCallee}.
	 * @param ctx the parse tree
	 */
	void exitNewCalleeBracket(MiniJSParser.NewCalleeBracketContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NewCalleePrimary}
	 * labeled alternative in {@link MiniJSParser#newCallee}.
	 * @param ctx the parse tree
	 */
	void enterNewCalleePrimary(MiniJSParser.NewCalleePrimaryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NewCalleePrimary}
	 * labeled alternative in {@link MiniJSParser#newCallee}.
	 * @param ctx the parse tree
	 */
	void exitNewCalleePrimary(MiniJSParser.NewCalleePrimaryContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NewCalleeNestedNew}
	 * labeled alternative in {@link MiniJSParser#newCallee}.
	 * @param ctx the parse tree
	 */
	void enterNewCalleeNestedNew(MiniJSParser.NewCalleeNestedNewContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NewCalleeNestedNew}
	 * labeled alternative in {@link MiniJSParser#newCallee}.
	 * @param ctx the parse tree
	 */
	void exitNewCalleeNestedNew(MiniJSParser.NewCalleeNestedNewContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NewCalleeDot}
	 * labeled alternative in {@link MiniJSParser#newCallee}.
	 * @param ctx the parse tree
	 */
	void enterNewCalleeDot(MiniJSParser.NewCalleeDotContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NewCalleeDot}
	 * labeled alternative in {@link MiniJSParser#newCallee}.
	 * @param ctx the parse tree
	 */
	void exitNewCalleeDot(MiniJSParser.NewCalleeDotContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IdentMemberName}
	 * labeled alternative in {@link MiniJSParser#memberName}.
	 * @param ctx the parse tree
	 */
	void enterIdentMemberName(MiniJSParser.IdentMemberNameContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IdentMemberName}
	 * labeled alternative in {@link MiniJSParser#memberName}.
	 * @param ctx the parse tree
	 */
	void exitIdentMemberName(MiniJSParser.IdentMemberNameContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PrivateMemberName}
	 * labeled alternative in {@link MiniJSParser#memberName}.
	 * @param ctx the parse tree
	 */
	void enterPrivateMemberName(MiniJSParser.PrivateMemberNameContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PrivateMemberName}
	 * labeled alternative in {@link MiniJSParser#memberName}.
	 * @param ctx the parse tree
	 */
	void exitPrivateMemberName(MiniJSParser.PrivateMemberNameContext ctx);
	/**
	 * Enter a parse tree produced by the {@code KeywordMemberName}
	 * labeled alternative in {@link MiniJSParser#memberName}.
	 * @param ctx the parse tree
	 */
	void enterKeywordMemberName(MiniJSParser.KeywordMemberNameContext ctx);
	/**
	 * Exit a parse tree produced by the {@code KeywordMemberName}
	 * labeled alternative in {@link MiniJSParser#memberName}.
	 * @param ctx the parse tree
	 */
	void exitKeywordMemberName(MiniJSParser.KeywordMemberNameContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ThisExpression}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterThisExpression(MiniJSParser.ThisExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ThisExpression}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitThisExpression(MiniJSParser.ThisExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SuperExpression}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterSuperExpression(MiniJSParser.SuperExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SuperExpression}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitSuperExpression(MiniJSParser.SuperExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IdentPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterIdentPrimaryExpr(MiniJSParser.IdentPrimaryExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IdentPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitIdentPrimaryExpr(MiniJSParser.IdentPrimaryExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LiteralPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterLiteralPrimaryExpr(MiniJSParser.LiteralPrimaryExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LiteralPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitLiteralPrimaryExpr(MiniJSParser.LiteralPrimaryExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TemplatePrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterTemplatePrimaryExpr(MiniJSParser.TemplatePrimaryExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TemplatePrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitTemplatePrimaryExpr(MiniJSParser.TemplatePrimaryExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrayPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterArrayPrimaryExpr(MiniJSParser.ArrayPrimaryExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrayPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitArrayPrimaryExpr(MiniJSParser.ArrayPrimaryExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterObjectPrimaryExpr(MiniJSParser.ObjectPrimaryExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitObjectPrimaryExpr(MiniJSParser.ObjectPrimaryExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FuncPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterFuncPrimaryExpr(MiniJSParser.FuncPrimaryExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FuncPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitFuncPrimaryExpr(MiniJSParser.FuncPrimaryExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ClassPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterClassPrimaryExpr(MiniJSParser.ClassPrimaryExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ClassPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitClassPrimaryExpr(MiniJSParser.ClassPrimaryExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParenOrSequenceExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterParenOrSequenceExpr(MiniJSParser.ParenOrSequenceExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParenOrSequenceExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitParenOrSequenceExpr(MiniJSParser.ParenOrSequenceExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArgumentsList}
	 * labeled alternative in {@link MiniJSParser#arguments}.
	 * @param ctx the parse tree
	 */
	void enterArgumentsList(MiniJSParser.ArgumentsListContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArgumentsList}
	 * labeled alternative in {@link MiniJSParser#arguments}.
	 * @param ctx the parse tree
	 */
	void exitArgumentsList(MiniJSParser.ArgumentsListContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SpreadArgument}
	 * labeled alternative in {@link MiniJSParser#argument}.
	 * @param ctx the parse tree
	 */
	void enterSpreadArgument(MiniJSParser.SpreadArgumentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SpreadArgument}
	 * labeled alternative in {@link MiniJSParser#argument}.
	 * @param ctx the parse tree
	 */
	void exitSpreadArgument(MiniJSParser.SpreadArgumentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NormalArgument}
	 * labeled alternative in {@link MiniJSParser#argument}.
	 * @param ctx the parse tree
	 */
	void enterNormalArgument(MiniJSParser.NormalArgumentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NormalArgument}
	 * labeled alternative in {@link MiniJSParser#argument}.
	 * @param ctx the parse tree
	 */
	void exitNormalArgument(MiniJSParser.NormalArgumentContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#assignmentOperator}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentOperator(MiniJSParser.AssignmentOperatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#assignmentOperator}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentOperator(MiniJSParser.AssignmentOperatorContext ctx);
}