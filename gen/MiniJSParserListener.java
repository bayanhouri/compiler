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
	 * Enter a parse tree produced by {@link MiniJSParser#var_declaration}.
	 * @param ctx the parse tree
	 */
	void enterVar_declaration(MiniJSParser.Var_declarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniJSParser#var_declaration}.
	 * @param ctx the parse tree
	 */
	void exitVar_declaration(MiniJSParser.Var_declarationContext ctx);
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
}