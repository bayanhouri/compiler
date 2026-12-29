// Generated from src/MiniJSParser.g4 by ANTLR 4.13.1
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
	 * Visit a parse tree produced by the {@code Program}
	 * labeled alternative in {@link MiniJSParser#prog}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(MiniJSParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BlockStatement}
	 * labeled alternative in {@link MiniJSParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlockStatement(MiniJSParser.BlockStatementContext ctx);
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
	 * Visit a parse tree produced by the {@code EmptyStatement}
	 * labeled alternative in {@link MiniJSParser#emptyStatementRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEmptyStatement(MiniJSParser.EmptyStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LabeledStatement}
	 * labeled alternative in {@link MiniJSParser#labelledStatementRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLabeledStatement(MiniJSParser.LabeledStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExpressionStatement}
	 * labeled alternative in {@link MiniJSParser#expressionStatementRule}.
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
	 * Visit a parse tree produced by the {@code ReturnStatement}
	 * labeled alternative in {@link MiniJSParser#returnStatementRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatement(MiniJSParser.ReturnStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ThrowStatement}
	 * labeled alternative in {@link MiniJSParser#throwStatementRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThrowStatement(MiniJSParser.ThrowStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BreakStatement}
	 * labeled alternative in {@link MiniJSParser#breakStatementRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBreakStatement(MiniJSParser.BreakStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ContinueStatement}
	 * labeled alternative in {@link MiniJSParser#continueStatementRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContinueStatement(MiniJSParser.ContinueStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DebuggerStatement}
	 * labeled alternative in {@link MiniJSParser#debuggerStatementRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDebuggerStatement(MiniJSParser.DebuggerStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IfStatement}
	 * labeled alternative in {@link MiniJSParser#ifStatementRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatement(MiniJSParser.IfStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SwitchStatement}
	 * labeled alternative in {@link MiniJSParser#switchStatementRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchStatement(MiniJSParser.SwitchStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SwitchCaseBlock}
	 * labeled alternative in {@link MiniJSParser#caseBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchCaseBlock(MiniJSParser.SwitchCaseBlockContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SwitchCaseClause}
	 * labeled alternative in {@link MiniJSParser#caseClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchCaseClause(MiniJSParser.SwitchCaseClauseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SwitchDefaultClause}
	 * labeled alternative in {@link MiniJSParser#defaultClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchDefaultClause(MiniJSParser.SwitchDefaultClauseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DoWhileStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDoWhileStatement(MiniJSParser.DoWhileStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code WhileStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStatement(MiniJSParser.WhileStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStatement(MiniJSParser.ForStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForInStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForInStatement(MiniJSParser.ForInStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForOfStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForOfStatement(MiniJSParser.ForOfStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForAwaitOfStatement}
	 * labeled alternative in {@link MiniJSParser#iterationStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForAwaitOfStatement(MiniJSParser.ForAwaitOfStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForInitVar}
	 * labeled alternative in {@link MiniJSParser#forInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForInitVar(MiniJSParser.ForInitVarContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForInitExpr}
	 * labeled alternative in {@link MiniJSParser#forInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForInitExpr(MiniJSParser.ForInitExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForEachVarDecl}
	 * labeled alternative in {@link MiniJSParser#forEachTarget}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForEachVarDecl(MiniJSParser.ForEachVarDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForEachExpr}
	 * labeled alternative in {@link MiniJSParser#forEachTarget}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForEachExpr(MiniJSParser.ForEachExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TryStatement}
	 * labeled alternative in {@link MiniJSParser#tryStatementRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTryStatement(MiniJSParser.TryStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CatchClause}
	 * labeled alternative in {@link MiniJSParser#catchClauseRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCatchClause(MiniJSParser.CatchClauseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FinallyClause}
	 * labeled alternative in {@link MiniJSParser#finallyClauseRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFinallyClause(MiniJSParser.FinallyClauseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Literal}
	 * labeled alternative in {@link MiniJSParser#literalRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(MiniJSParser.LiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ModuleSourceLiteral}
	 * labeled alternative in {@link MiniJSParser#moduleSource}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModuleSourceLiteral(MiniJSParser.ModuleSourceLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TemplateLiteral}
	 * labeled alternative in {@link MiniJSParser#templateLiteralRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateLiteral(MiniJSParser.TemplateLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TemplateChunkPart}
	 * labeled alternative in {@link MiniJSParser#templatePart}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateChunkPart(MiniJSParser.TemplateChunkPartContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TemplateExprPart}
	 * labeled alternative in {@link MiniJSParser#templatePart}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateExprPart(MiniJSParser.TemplateExprPartContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SpreadElement}
	 * labeled alternative in {@link MiniJSParser#spreadElementRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSpreadElement(MiniJSParser.SpreadElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrayExpression}
	 * labeled alternative in {@link MiniJSParser#arrayLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayExpression(MiniJSParser.ArrayExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrayElementSlot}
	 * labeled alternative in {@link MiniJSParser#arraySlot}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayElementSlot(MiniJSParser.ArrayElementSlotContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SpreadArrayElem}
	 * labeled alternative in {@link MiniJSParser#arrayElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSpreadArrayElem(MiniJSParser.SpreadArrayElemContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NormalArrayElem}
	 * labeled alternative in {@link MiniJSParser#arrayElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNormalArrayElem(MiniJSParser.NormalArrayElemContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectExpression}
	 * labeled alternative in {@link MiniJSParser#objectLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectExpression(MiniJSParser.ObjectExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code KeyValueProperty}
	 * labeled alternative in {@link MiniJSParser#propertyDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitKeyValueProperty(MiniJSParser.KeyValuePropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MethodProperty}
	 * labeled alternative in {@link MiniJSParser#propertyDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodProperty(MiniJSParser.MethodPropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ShorthandProperty}
	 * labeled alternative in {@link MiniJSParser#propertyDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShorthandProperty(MiniJSParser.ShorthandPropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SpreadProperty}
	 * labeled alternative in {@link MiniJSParser#propertyDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSpreadProperty(MiniJSParser.SpreadPropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdentifierPropertyName}
	 * labeled alternative in {@link MiniJSParser#propertyName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierPropertyName(MiniJSParser.IdentifierPropertyNameContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ReservedPropertyName}
	 * labeled alternative in {@link MiniJSParser#propertyName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReservedPropertyName(MiniJSParser.ReservedPropertyNameContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LiteralPropertyName}
	 * labeled alternative in {@link MiniJSParser#propertyName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteralPropertyName(MiniJSParser.LiteralPropertyNameContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ComputedPropertyName}
	 * labeled alternative in {@link MiniJSParser#propertyName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComputedPropertyName(MiniJSParser.ComputedPropertyNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#reservedWord}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReservedWord(MiniJSParser.ReservedWordContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrayPattern}
	 * labeled alternative in {@link MiniJSParser#bindingPattern}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayPattern(MiniJSParser.ArrayPatternContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectPattern}
	 * labeled alternative in {@link MiniJSParser#bindingPattern}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectPattern(MiniJSParser.ObjectPatternContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BindingElementSlot}
	 * labeled alternative in {@link MiniJSParser#bindingSlot}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBindingElementSlot(MiniJSParser.BindingElementSlotContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BindingDefaultElem}
	 * labeled alternative in {@link MiniJSParser#bindingDefault}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBindingDefaultElem(MiniJSParser.BindingDefaultElemContext ctx);
	/**
	 * Visit a parse tree produced by the {@code KeyValueBindingProperty}
	 * labeled alternative in {@link MiniJSParser#bindingProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitKeyValueBindingProperty(MiniJSParser.KeyValueBindingPropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ShorthandBindingProperty}
	 * labeled alternative in {@link MiniJSParser#bindingProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShorthandBindingProperty(MiniJSParser.ShorthandBindingPropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectRestElem}
	 * labeled alternative in {@link MiniJSParser#objectRest}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectRestElem(MiniJSParser.ObjectRestElemContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VarLetDeclaration}
	 * labeled alternative in {@link MiniJSParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarLetDeclaration(MiniJSParser.VarLetDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ConstVariableDeclaration}
	 * labeled alternative in {@link MiniJSParser#variableStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstVariableDeclaration(MiniJSParser.ConstVariableDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdVariableDeclarator}
	 * labeled alternative in {@link MiniJSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdVariableDeclarator(MiniJSParser.IdVariableDeclaratorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PatternVariableDeclarator}
	 * labeled alternative in {@link MiniJSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPatternVariableDeclarator(MiniJSParser.PatternVariableDeclaratorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ConstVariableDeclarator}
	 * labeled alternative in {@link MiniJSParser#constDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstVariableDeclarator(MiniJSParser.ConstVariableDeclaratorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Identifier}
	 * labeled alternative in {@link MiniJSParser#identifierRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifier(MiniJSParser.IdentifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code EmptyFormalParams}
	 * labeled alternative in {@link MiniJSParser#formalParameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEmptyFormalParams(MiniJSParser.EmptyFormalParamsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code RestOnlyFormalParams}
	 * labeled alternative in {@link MiniJSParser#formalParameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRestOnlyFormalParams(MiniJSParser.RestOnlyFormalParamsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ListFormalParams}
	 * labeled alternative in {@link MiniJSParser#formalParameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListFormalParams(MiniJSParser.ListFormalParamsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FormalParameter}
	 * labeled alternative in {@link MiniJSParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFormalParameter(MiniJSParser.FormalParameterContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdBindingElement}
	 * labeled alternative in {@link MiniJSParser#bindingElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdBindingElement(MiniJSParser.IdBindingElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PatternBindingElement}
	 * labeled alternative in {@link MiniJSParser#bindingElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPatternBindingElement(MiniJSParser.PatternBindingElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code RestElement}
	 * labeled alternative in {@link MiniJSParser#restParameterRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRestElement(MiniJSParser.RestElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FunctionBlockBody}
	 * labeled alternative in {@link MiniJSParser#functionBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionBlockBody(MiniJSParser.FunctionBlockBodyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FunctionDeclaration}
	 * labeled alternative in {@link MiniJSParser#functionDeclarationRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDeclaration(MiniJSParser.FunctionDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FunctionExpression}
	 * labeled alternative in {@link MiniJSParser#functionExpressionRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionExpression(MiniJSParser.FunctionExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrowFunctionExpression}
	 * labeled alternative in {@link MiniJSParser#arrowFunction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowFunctionExpression(MiniJSParser.ArrowFunctionExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParenArrowParams}
	 * labeled alternative in {@link MiniJSParser#arrowParameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenArrowParams(MiniJSParser.ParenArrowParamsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SingleIdArrowParam}
	 * labeled alternative in {@link MiniJSParser#arrowParameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSingleIdArrowParam(MiniJSParser.SingleIdArrowParamContext ctx);
	/**
	 * Visit a parse tree produced by the {@code RegularMethodDef}
	 * labeled alternative in {@link MiniJSParser#methodDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRegularMethodDef(MiniJSParser.RegularMethodDefContext ctx);
	/**
	 * Visit a parse tree produced by the {@code GetterMethodDef}
	 * labeled alternative in {@link MiniJSParser#methodDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGetterMethodDef(MiniJSParser.GetterMethodDefContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SetterMethodDef}
	 * labeled alternative in {@link MiniJSParser#methodDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSetterMethodDef(MiniJSParser.SetterMethodDefContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ClassDeclaration}
	 * labeled alternative in {@link MiniJSParser#classDeclarationRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDeclaration(MiniJSParser.ClassDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ClassExpression}
	 * labeled alternative in {@link MiniJSParser#classExpressionRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassExpression(MiniJSParser.ClassExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ClassBody}
	 * labeled alternative in {@link MiniJSParser#classBodyRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassBody(MiniJSParser.ClassBodyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ClassMethodElem}
	 * labeled alternative in {@link MiniJSParser#classElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassMethodElem(MiniJSParser.ClassMethodElemContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ClassFieldElem}
	 * labeled alternative in {@link MiniJSParser#classElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassFieldElem(MiniJSParser.ClassFieldElemContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ClassStaticBlockElem}
	 * labeled alternative in {@link MiniJSParser#classElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassStaticBlockElem(MiniJSParser.ClassStaticBlockElemContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ClassEmptyElem}
	 * labeled alternative in {@link MiniJSParser#classElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassEmptyElem(MiniJSParser.ClassEmptyElemContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ImportDeclaration}
	 * labeled alternative in {@link MiniJSParser#importStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportDeclaration(MiniJSParser.ImportDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SideEffectImportDeclaration}
	 * labeled alternative in {@link MiniJSParser#importStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSideEffectImportDeclaration(MiniJSParser.SideEffectImportDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DefaultImportClause}
	 * labeled alternative in {@link MiniJSParser#importClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefaultImportClause(MiniJSParser.DefaultImportClauseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NamespaceOnlyImportClause}
	 * labeled alternative in {@link MiniJSParser#importClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNamespaceOnlyImportClause(MiniJSParser.NamespaceOnlyImportClauseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NamedOnlyImportClause}
	 * labeled alternative in {@link MiniJSParser#importClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNamedOnlyImportClause(MiniJSParser.NamedOnlyImportClauseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ImportNamespaceSpecifier}
	 * labeled alternative in {@link MiniJSParser#nameSpaceImport}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportNamespaceSpecifier(MiniJSParser.ImportNamespaceSpecifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NamedImportsList}
	 * labeled alternative in {@link MiniJSParser#namedImports}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNamedImportsList(MiniJSParser.NamedImportsListContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ImportSpecifier}
	 * labeled alternative in {@link MiniJSParser#importSpecifierRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportSpecifier(MiniJSParser.ImportSpecifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExportDefaultDeclaration}
	 * labeled alternative in {@link MiniJSParser#exportStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExportDefaultDeclaration(MiniJSParser.ExportDefaultDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExportDeclDeclaration}
	 * labeled alternative in {@link MiniJSParser#exportStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExportDeclDeclaration(MiniJSParser.ExportDeclDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExportAllDeclaration}
	 * labeled alternative in {@link MiniJSParser#exportStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExportAllDeclaration(MiniJSParser.ExportAllDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExportNamedListDeclaration}
	 * labeled alternative in {@link MiniJSParser#exportStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExportNamedListDeclaration(MiniJSParser.ExportNamedListDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NamedExportsList}
	 * labeled alternative in {@link MiniJSParser#namedExports}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNamedExportsList(MiniJSParser.NamedExportsListContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExportSpecifier}
	 * labeled alternative in {@link MiniJSParser#exportSpecifierRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExportSpecifier(MiniJSParser.ExportSpecifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code YieldExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitYieldExpression(MiniJSParser.YieldExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DotMemberExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDotMemberExpression(MiniJSParser.DotMemberExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NewExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNewExpression(MiniJSParser.NewExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ConditionalExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConditionalExpression(MiniJSParser.ConditionalExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code OptionalDotMemberExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOptionalDotMemberExpression(MiniJSParser.OptionalDotMemberExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code OptionalBracketMemberExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOptionalBracketMemberExpression(MiniJSParser.OptionalBracketMemberExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PostfixUpdateExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPostfixUpdateExpression(MiniJSParser.PostfixUpdateExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LogicalExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalExpression(MiniJSParser.LogicalExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code OptionalCallExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOptionalCallExpression(MiniJSParser.OptionalCallExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BinaryExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBinaryExpression(MiniJSParser.BinaryExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AssignmentExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentExpression(MiniJSParser.AssignmentExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TaggedTemplateExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTaggedTemplateExpression(MiniJSParser.TaggedTemplateExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PrefixExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrefixExpression(MiniJSParser.PrefixExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BracketMemberExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBracketMemberExpression(MiniJSParser.BracketMemberExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrowExpr}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowExpr(MiniJSParser.ArrowExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryExpr(MiniJSParser.PrimaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CallExpression}
	 * labeled alternative in {@link MiniJSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCallExpression(MiniJSParser.CallExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NewCalleeBracket}
	 * labeled alternative in {@link MiniJSParser#newCallee}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNewCalleeBracket(MiniJSParser.NewCalleeBracketContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NewCalleePrimary}
	 * labeled alternative in {@link MiniJSParser#newCallee}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNewCalleePrimary(MiniJSParser.NewCalleePrimaryContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NewCalleeNestedNew}
	 * labeled alternative in {@link MiniJSParser#newCallee}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNewCalleeNestedNew(MiniJSParser.NewCalleeNestedNewContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NewCalleeDot}
	 * labeled alternative in {@link MiniJSParser#newCallee}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNewCalleeDot(MiniJSParser.NewCalleeDotContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdentMemberName}
	 * labeled alternative in {@link MiniJSParser#memberName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentMemberName(MiniJSParser.IdentMemberNameContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PrivateMemberName}
	 * labeled alternative in {@link MiniJSParser#memberName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrivateMemberName(MiniJSParser.PrivateMemberNameContext ctx);
	/**
	 * Visit a parse tree produced by the {@code KeywordMemberName}
	 * labeled alternative in {@link MiniJSParser#memberName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitKeywordMemberName(MiniJSParser.KeywordMemberNameContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ThisExpression}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThisExpression(MiniJSParser.ThisExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SuperExpression}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSuperExpression(MiniJSParser.SuperExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdentPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentPrimaryExpr(MiniJSParser.IdentPrimaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LiteralPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteralPrimaryExpr(MiniJSParser.LiteralPrimaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TemplatePrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplatePrimaryExpr(MiniJSParser.TemplatePrimaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrayPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayPrimaryExpr(MiniJSParser.ArrayPrimaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectPrimaryExpr(MiniJSParser.ObjectPrimaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FuncPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncPrimaryExpr(MiniJSParser.FuncPrimaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ClassPrimaryExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassPrimaryExpr(MiniJSParser.ClassPrimaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParenOrSequenceExpr}
	 * labeled alternative in {@link MiniJSParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenOrSequenceExpr(MiniJSParser.ParenOrSequenceExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArgumentsList}
	 * labeled alternative in {@link MiniJSParser#arguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgumentsList(MiniJSParser.ArgumentsListContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SpreadArgument}
	 * labeled alternative in {@link MiniJSParser#argument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSpreadArgument(MiniJSParser.SpreadArgumentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NormalArgument}
	 * labeled alternative in {@link MiniJSParser#argument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNormalArgument(MiniJSParser.NormalArgumentContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniJSParser#assignmentOperator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentOperator(MiniJSParser.AssignmentOperatorContext ctx);
}