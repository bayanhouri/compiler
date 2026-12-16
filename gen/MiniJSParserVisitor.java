// Generated from C:/Users/bayan/IdeaProjects/compiler/src/MiniJSParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link MiniJSParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface MiniJSParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(MiniJSParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(MiniJSParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BlockStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlockStmt(MiniJSParser.BlockStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VarStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarStmt(MiniJSParser.VarStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FuncDeclStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncDeclStmt(MiniJSParser.FuncDeclStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ClassDeclStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDeclStmt(MiniJSParser.ClassDeclStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ImportStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportStmt(MiniJSParser.ImportStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExportStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExportStmt(MiniJSParser.ExportStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code EmptyStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEmptyStmt(MiniJSParser.EmptyStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LabelledStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLabelledStmt(MiniJSParser.LabelledStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprStmt(MiniJSParser.ExprStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IfStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStmt(MiniJSParser.IfStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SwitchStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchStmt(MiniJSParser.SwitchStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IterStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIterStmt(MiniJSParser.IterStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ContinueStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContinueStmt(MiniJSParser.ContinueStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BreakStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBreakStmt(MiniJSParser.BreakStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ReturnStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStmt(MiniJSParser.ReturnStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ThrowStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThrowStmt(MiniJSParser.ThrowStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TryStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTryStmt(MiniJSParser.TryStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DebuggerStmt}
	 * labeled alternative in {@link MiniJSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDebuggerStmt(MiniJSParser.DebuggerStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#emptyStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEmptyStatement(MiniJSParser.EmptyStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#labelledStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLabelledStatement(MiniJSParser.LabelledStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#expressionStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionStatement(MiniJSParser.ExpressionStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#eos}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEos(MiniJSParser.EosContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#returnStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatement(MiniJSParser.ReturnStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#throwStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThrowStatement(MiniJSParser.ThrowStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#breakStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBreakStatement(MiniJSParser.BreakStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#continueStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContinueStatement(MiniJSParser.ContinueStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#debuggerStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDebuggerStatement(MiniJSParser.DebuggerStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatement(MiniJSParser.IfStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#switchStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchStatement(MiniJSParser.SwitchStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#caseBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCaseBlock(MiniJSParser.CaseBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#caseClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCaseClause(MiniJSParser.CaseClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#defaultClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefaultClause(MiniJSParser.DefaultClauseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DoWhileStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDoWhileStmt(MiniJSParser.DoWhileStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code WhileStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStmt(MiniJSParser.WhileStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStmt(MiniJSParser.ForStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForInStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForInStmt(MiniJSParser.ForInStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForOfStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForOfStmt(MiniJSParser.ForOfStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForAwaitOfStmt}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForAwaitOfStmt(MiniJSParser.ForAwaitOfStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#forInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForInit(MiniJSParser.ForInitContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#forEachTarget}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForEachTarget(MiniJSParser.ForEachTargetContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#tryStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTryStatement(MiniJSParser.TryStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#catchClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCatchClause(MiniJSParser.CatchClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#finallyClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFinallyClause(MiniJSParser.FinallyClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(MiniJSParser.LiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#templateLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateLiteral(MiniJSParser.TemplateLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#arrayLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayLiteral(MiniJSParser.ArrayLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#arrayElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayElement(MiniJSParser.ArrayElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#objectLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectLiteral(MiniJSParser.ObjectLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#propertyDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyDefinition(MiniJSParser.PropertyDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#propertyName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyName(MiniJSParser.PropertyNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#reservedWord}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReservedWord(MiniJSParser.ReservedWordContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#bindingPattern}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBindingPattern(MiniJSParser.BindingPatternContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#bindingDefault}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBindingDefault(MiniJSParser.BindingDefaultContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#bindingProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBindingProperty(MiniJSParser.BindingPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#objectRest}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectRest(MiniJSParser.ObjectRestContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableStatement(MiniJSParser.VariableStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclaration(MiniJSParser.VariableDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#constDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstDeclaration(MiniJSParser.ConstDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#identifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifier(MiniJSParser.IdentifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#formalParameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFormalParameters(MiniJSParser.FormalParametersContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter(MiniJSParser.ParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#bindingElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBindingElement(MiniJSParser.BindingElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#restParameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRestParameter(MiniJSParser.RestParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#functionBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionBody(MiniJSParser.FunctionBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#functionDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDeclaration(MiniJSParser.FunctionDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#functionExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionExpression(MiniJSParser.FunctionExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#arrowFunction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowFunction(MiniJSParser.ArrowFunctionContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#arrowParameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowParameters(MiniJSParser.ArrowParametersContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#methodDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodDefinition(MiniJSParser.MethodDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#classDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDeclaration(MiniJSParser.ClassDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#classExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassExpression(MiniJSParser.ClassExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#classBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassBody(MiniJSParser.ClassBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#classElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassElement(MiniJSParser.ClassElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#importStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportStatement(MiniJSParser.ImportStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#importClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportClause(MiniJSParser.ImportClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#nameSpaceImport}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameSpaceImport(MiniJSParser.NameSpaceImportContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#namedImports}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNamedImports(MiniJSParser.NamedImportsContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#importSpecifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportSpecifier(MiniJSParser.ImportSpecifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#exportStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExportStatement(MiniJSParser.ExportStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#namedExports}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNamedExports(MiniJSParser.NamedExportsContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#exportSpecifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExportSpecifier(MiniJSParser.ExportSpecifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(MiniJSParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#newCallee}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNewCallee(MiniJSParser.NewCalleeContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#memberName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMemberName(MiniJSParser.MemberNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryExpression(MiniJSParser.PrimaryExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#arguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArguments(MiniJSParser.ArgumentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#argument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgument(MiniJSParser.ArgumentContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#assignmentOperator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentOperator(MiniJSParser.AssignmentOperatorContext ctx);
}