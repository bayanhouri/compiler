// Generated from C:/Users/bayan/IdeaProjects/compiler/src/MiniJSParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link MiniJSParser}.
 */
public interface MiniJSParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(MiniJSParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(MiniJSParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(MiniJSParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(MiniJSParser.BlockContext ctx);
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
	 * Enter a parse tree produced by {@link MiniJSParser#emptyStatement}.
	 * @param ctx the parse tree
	 */
	void enterEmptyStatement(MiniJSParser.EmptyStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#emptyStatement}.
	 * @param ctx the parse tree
	 */
	void exitEmptyStatement(MiniJSParser.EmptyStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#labelledStatement}.
	 * @param ctx the parse tree
	 */
	void enterLabelledStatement(MiniJSParser.LabelledStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#labelledStatement}.
	 * @param ctx the parse tree
	 */
	void exitLabelledStatement(MiniJSParser.LabelledStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void enterExpressionStatement(MiniJSParser.ExpressionStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#expressionStatement}.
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
	 * Enter a parse tree produced by {@link MiniJSParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatement(MiniJSParser.ReturnStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatement(MiniJSParser.ReturnStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#throwStatement}.
	 * @param ctx the parse tree
	 */
	void enterThrowStatement(MiniJSParser.ThrowStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#throwStatement}.
	 * @param ctx the parse tree
	 */
	void exitThrowStatement(MiniJSParser.ThrowStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#breakStatement}.
	 * @param ctx the parse tree
	 */
	void enterBreakStatement(MiniJSParser.BreakStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#breakStatement}.
	 * @param ctx the parse tree
	 */
	void exitBreakStatement(MiniJSParser.BreakStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#continueStatement}.
	 * @param ctx the parse tree
	 */
	void enterContinueStatement(MiniJSParser.ContinueStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#continueStatement}.
	 * @param ctx the parse tree
	 */
	void exitContinueStatement(MiniJSParser.ContinueStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#debuggerStatement}.
	 * @param ctx the parse tree
	 */
	void enterDebuggerStatement(MiniJSParser.DebuggerStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#debuggerStatement}.
	 * @param ctx the parse tree
	 */
	void exitDebuggerStatement(MiniJSParser.DebuggerStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatement(MiniJSParser.IfStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatement(MiniJSParser.IfStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#switchStatement}.
	 * @param ctx the parse tree
	 */
	void enterSwitchStatement(MiniJSParser.SwitchStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#switchStatement}.
	 * @param ctx the parse tree
	 */
	void exitSwitchStatement(MiniJSParser.SwitchStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#caseBlock}.
	 * @param ctx the parse tree
	 */
	void enterCaseBlock(MiniJSParser.CaseBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#caseBlock}.
	 * @param ctx the parse tree
	 */
	void exitCaseBlock(MiniJSParser.CaseBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#caseClause}.
	 * @param ctx the parse tree
	 */
	void enterCaseClause(MiniJSParser.CaseClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#caseClause}.
	 * @param ctx the parse tree
	 */
	void exitCaseClause(MiniJSParser.CaseClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#defaultClause}.
	 * @param ctx the parse tree
	 */
	void enterDefaultClause(MiniJSParser.DefaultClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#defaultClause}.
	 * @param ctx the parse tree
	 */
	void exitDefaultClause(MiniJSParser.DefaultClauseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DoWhileStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void enterDoWhileStmt(MiniJSParser.DoWhileStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DoWhileStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void exitDoWhileStmt(MiniJSParser.DoWhileStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code WhileStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void enterWhileStmt(MiniJSParser.WhileStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code WhileStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void exitWhileStmt(MiniJSParser.WhileStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void enterForStmt(MiniJSParser.ForStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void exitForStmt(MiniJSParser.ForStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForInStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void enterForInStmt(MiniJSParser.ForInStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForInStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void exitForInStmt(MiniJSParser.ForInStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForOfStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void enterForOfStmt(MiniJSParser.ForOfStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForOfStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void exitForOfStmt(MiniJSParser.ForOfStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForAwaitOfStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void enterForAwaitOfStmt(MiniJSParser.ForAwaitOfStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForAwaitOfStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 */
	void exitForAwaitOfStmt(MiniJSParser.ForAwaitOfStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#forInit}.
	 * @param ctx the parse tree
	 */
	void enterForInit(MiniJSParser.ForInitContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#forInit}.
	 * @param ctx the parse tree
	 */
	void exitForInit(MiniJSParser.ForInitContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#forEachTarget}.
	 * @param ctx the parse tree
	 */
	void enterForEachTarget(MiniJSParser.ForEachTargetContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#forEachTarget}.
	 * @param ctx the parse tree
	 */
	void exitForEachTarget(MiniJSParser.ForEachTargetContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#tryStatement}.
	 * @param ctx the parse tree
	 */
	void enterTryStatement(MiniJSParser.TryStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#tryStatement}.
	 * @param ctx the parse tree
	 */
	void exitTryStatement(MiniJSParser.TryStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#catchClause}.
	 * @param ctx the parse tree
	 */
	void enterCatchClause(MiniJSParser.CatchClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#catchClause}.
	 * @param ctx the parse tree
	 */
	void exitCatchClause(MiniJSParser.CatchClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#finallyClause}.
	 * @param ctx the parse tree
	 */
	void enterFinallyClause(MiniJSParser.FinallyClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#finallyClause}.
	 * @param ctx the parse tree
	 */
	void exitFinallyClause(MiniJSParser.FinallyClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(MiniJSParser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(MiniJSParser.LiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#templateLiteral}.
	 * @param ctx the parse tree
	 */
	void enterTemplateLiteral(MiniJSParser.TemplateLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#templateLiteral}.
	 * @param ctx the parse tree
	 */
	void exitTemplateLiteral(MiniJSParser.TemplateLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void enterArrayLiteral(MiniJSParser.ArrayLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void exitArrayLiteral(MiniJSParser.ArrayLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#arrayElement}.
	 * @param ctx the parse tree
	 */
	void enterArrayElement(MiniJSParser.ArrayElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#arrayElement}.
	 * @param ctx the parse tree
	 */
	void exitArrayElement(MiniJSParser.ArrayElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void enterObjectLiteral(MiniJSParser.ObjectLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void exitObjectLiteral(MiniJSParser.ObjectLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#propertyDefinition}.
	 * @param ctx the parse tree
	 */
	void enterPropertyDefinition(MiniJSParser.PropertyDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#propertyDefinition}.
	 * @param ctx the parse tree
	 */
	void exitPropertyDefinition(MiniJSParser.PropertyDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void enterPropertyName(MiniJSParser.PropertyNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void exitPropertyName(MiniJSParser.PropertyNameContext ctx);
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
	 * Enter a parse tree produced by {@link MiniJSParser#bindingPattern}.
	 * @param ctx the parse tree
	 */
	void enterBindingPattern(MiniJSParser.BindingPatternContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#bindingPattern}.
	 * @param ctx the parse tree
	 */
	void exitBindingPattern(MiniJSParser.BindingPatternContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#bindingDefault}.
	 * @param ctx the parse tree
	 */
	void enterBindingDefault(MiniJSParser.BindingDefaultContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#bindingDefault}.
	 * @param ctx the parse tree
	 */
	void exitBindingDefault(MiniJSParser.BindingDefaultContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#bindingProperty}.
	 * @param ctx the parse tree
	 */
	void enterBindingProperty(MiniJSParser.BindingPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#bindingProperty}.
	 * @param ctx the parse tree
	 */
	void exitBindingProperty(MiniJSParser.BindingPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#objectRest}.
	 * @param ctx the parse tree
	 */
	void enterObjectRest(MiniJSParser.ObjectRestContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#objectRest}.
	 * @param ctx the parse tree
	 */
	void exitObjectRest(MiniJSParser.ObjectRestContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#variableStatement}.
	 * @param ctx the parse tree
	 */
	void enterVariableStatement(MiniJSParser.VariableStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#variableStatement}.
	 * @param ctx the parse tree
	 */
	void exitVariableStatement(MiniJSParser.VariableStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclaration(MiniJSParser.VariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclaration(MiniJSParser.VariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#constDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterConstDeclaration(MiniJSParser.ConstDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#constDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitConstDeclaration(MiniJSParser.ConstDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#identifier}.
	 * @param ctx the parse tree
	 */
	void enterIdentifier(MiniJSParser.IdentifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#identifier}.
	 * @param ctx the parse tree
	 */
	void exitIdentifier(MiniJSParser.IdentifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#formalParameters}.
	 * @param ctx the parse tree
	 */
	void enterFormalParameters(MiniJSParser.FormalParametersContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#formalParameters}.
	 * @param ctx the parse tree
	 */
	void exitFormalParameters(MiniJSParser.FormalParametersContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterParameter(MiniJSParser.ParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitParameter(MiniJSParser.ParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#bindingElement}.
	 * @param ctx the parse tree
	 */
	void enterBindingElement(MiniJSParser.BindingElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#bindingElement}.
	 * @param ctx the parse tree
	 */
	void exitBindingElement(MiniJSParser.BindingElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#restParameter}.
	 * @param ctx the parse tree
	 */
	void enterRestParameter(MiniJSParser.RestParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#restParameter}.
	 * @param ctx the parse tree
	 */
	void exitRestParameter(MiniJSParser.RestParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#functionBody}.
	 * @param ctx the parse tree
	 */
	void enterFunctionBody(MiniJSParser.FunctionBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#functionBody}.
	 * @param ctx the parse tree
	 */
	void exitFunctionBody(MiniJSParser.FunctionBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDeclaration(MiniJSParser.FunctionDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDeclaration(MiniJSParser.FunctionDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#functionExpression}.
	 * @param ctx the parse tree
	 */
	void enterFunctionExpression(MiniJSParser.FunctionExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#functionExpression}.
	 * @param ctx the parse tree
	 */
	void exitFunctionExpression(MiniJSParser.FunctionExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void enterArrowFunction(MiniJSParser.ArrowFunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void exitArrowFunction(MiniJSParser.ArrowFunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#arrowParameters}.
	 * @param ctx the parse tree
	 */
	void enterArrowParameters(MiniJSParser.ArrowParametersContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#arrowParameters}.
	 * @param ctx the parse tree
	 */
	void exitArrowParameters(MiniJSParser.ArrowParametersContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#methodDefinition}.
	 * @param ctx the parse tree
	 */
	void enterMethodDefinition(MiniJSParser.MethodDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#methodDefinition}.
	 * @param ctx the parse tree
	 */
	void exitMethodDefinition(MiniJSParser.MethodDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterClassDeclaration(MiniJSParser.ClassDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitClassDeclaration(MiniJSParser.ClassDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#classExpression}.
	 * @param ctx the parse tree
	 */
	void enterClassExpression(MiniJSParser.ClassExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#classExpression}.
	 * @param ctx the parse tree
	 */
	void exitClassExpression(MiniJSParser.ClassExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#classBody}.
	 * @param ctx the parse tree
	 */
	void enterClassBody(MiniJSParser.ClassBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#classBody}.
	 * @param ctx the parse tree
	 */
	void exitClassBody(MiniJSParser.ClassBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#classElement}.
	 * @param ctx the parse tree
	 */
	void enterClassElement(MiniJSParser.ClassElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#classElement}.
	 * @param ctx the parse tree
	 */
	void exitClassElement(MiniJSParser.ClassElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void enterImportStatement(MiniJSParser.ImportStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void exitImportStatement(MiniJSParser.ImportStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#importClause}.
	 * @param ctx the parse tree
	 */
	void enterImportClause(MiniJSParser.ImportClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#importClause}.
	 * @param ctx the parse tree
	 */
	void exitImportClause(MiniJSParser.ImportClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#nameSpaceImport}.
	 * @param ctx the parse tree
	 */
	void enterNameSpaceImport(MiniJSParser.NameSpaceImportContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#nameSpaceImport}.
	 * @param ctx the parse tree
	 */
	void exitNameSpaceImport(MiniJSParser.NameSpaceImportContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#namedImports}.
	 * @param ctx the parse tree
	 */
	void enterNamedImports(MiniJSParser.NamedImportsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#namedImports}.
	 * @param ctx the parse tree
	 */
	void exitNamedImports(MiniJSParser.NamedImportsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#importSpecifier}.
	 * @param ctx the parse tree
	 */
	void enterImportSpecifier(MiniJSParser.ImportSpecifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#importSpecifier}.
	 * @param ctx the parse tree
	 */
	void exitImportSpecifier(MiniJSParser.ImportSpecifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#exportStatement}.
	 * @param ctx the parse tree
	 */
	void enterExportStatement(MiniJSParser.ExportStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#exportStatement}.
	 * @param ctx the parse tree
	 */
	void exitExportStatement(MiniJSParser.ExportStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#namedExports}.
	 * @param ctx the parse tree
	 */
	void enterNamedExports(MiniJSParser.NamedExportsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#namedExports}.
	 * @param ctx the parse tree
	 */
	void exitNamedExports(MiniJSParser.NamedExportsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#exportSpecifier}.
	 * @param ctx the parse tree
	 */
	void enterExportSpecifier(MiniJSParser.ExportSpecifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#exportSpecifier}.
	 * @param ctx the parse tree
	 */
	void exitExportSpecifier(MiniJSParser.ExportSpecifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(MiniJSParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(MiniJSParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#newCallee}.
	 * @param ctx the parse tree
	 */
	void enterNewCallee(MiniJSParser.NewCalleeContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#newCallee}.
	 * @param ctx the parse tree
	 */
	void exitNewCallee(MiniJSParser.NewCalleeContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#memberName}.
	 * @param ctx the parse tree
	 */
	void enterMemberName(MiniJSParser.MemberNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#memberName}.
	 * @param ctx the parse tree
	 */
	void exitMemberName(MiniJSParser.MemberNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterPrimaryExpression(MiniJSParser.PrimaryExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitPrimaryExpression(MiniJSParser.PrimaryExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#arguments}.
	 * @param ctx the parse tree
	 */
	void enterArguments(MiniJSParser.ArgumentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#arguments}.
	 * @param ctx the parse tree
	 */
	void exitArguments(MiniJSParser.ArgumentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniJSParser#argument}.
	 * @param ctx the parse tree
	 */
	void enterArgument(MiniJSParser.ArgumentContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#argument}.
	 * @param ctx the parse tree
	 */
	void exitArgument(MiniJSParser.ArgumentContext ctx);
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