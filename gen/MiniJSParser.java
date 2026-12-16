// Generated from C:/Users/bayan/IdeaProjects/compiler/src/MiniJSParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class MiniJSParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		STRING=1, UNTERMINATED_COMMENT=2, UNTERMINATED_STRING=3, UNTERMINATED_TEMPLATE=4, 
		TEMPLATE_CHUNK=5, BREAK=6, CASE=7, CATCH=8, CLASS=9, CONST=10, CONTINUE=11, 
		DEFAULT=12, DELETE=13, DO=14, ELSE=15, EXPORT=16, EXTENDS=17, FINALLY=18, 
		FOR=19, FUNCTION=20, IF=21, IMPORT=22, IN=23, INSTANCEOF=24, NEW=25, RETURN=26, 
		SUPER=27, SWITCH=28, THIS=29, THROW=30, TRY=31, TYPEOF=32, VAR=33, VOID=34, 
		WHILE=35, AWAIT=36, DEBUGGER=37, ENUM=38, WITH=39, YIELD=40, LET=41, BOOLEAN=42, 
		NULL=43, ASYNC=44, OF=45, STATIC=46, GET=47, SET=48, FROM=49, AS=50, PRIVATE_IDENTIFIER=51, 
		IDENTIFIER=52, ASSIGN=53, EQUALS=54, STRICT_EQUALS=55, NOT=56, NOT_EQUALS=57, 
		STRICT_NOT_EQUALS=58, LT=59, GT=60, LE=61, GE=62, PLUS=63, MINUS=64, MULTIPLY=65, 
		DIVIDE=66, MOD=67, AND=68, OR=69, INCREMENT=70, DECREMENT=71, BIT_AND=72, 
		BIT_OR=73, BIT_XOR=74, BIT_NOT=75, SHL=76, SHR=77, USHR=78, PLUS_ASSIGN=79, 
		MINUS_ASSIGN=80, EXPONENTIATION=81, EXPONENTIATION_ASSIGN=82, MULTIPLY_ASSIGN=83, 
		DIVIDE_ASSIGN=84, MOD_ASSIGN=85, BIT_AND_ASSIGN=86, BIT_OR_ASSIGN=87, 
		BIT_XOR_ASSIGN=88, SHL_ASSIGN=89, SHR_ASSIGN=90, USHR_ASSIGN=91, AND_ASSIGN=92, 
		OR_ASSIGN=93, NULLISH_COALESCING=94, NULLISH_ASSIGN=95, OPTIONAL_CHAINING=96, 
		ARROW=97, OPEN_PAREN=98, CLOSE_PAREN=99, OPEN_BRACKET=100, CLOSE_BRACKET=101, 
		OPEN_BRACE=102, CLOSE_BRACE=103, SEMI_COLON=104, COMMA=105, DOT=106, ELLIPSIS=107, 
		QUESTION=108, COLON=109, BIGINT=110, HEX_NUMBER=111, OCTAL_NUMBER=112, 
		INVALID_OCTAL_NUMBER=113, BINARY_NUMBER=114, INVALID_BINARY_NUMBER=115, 
		INVALID_BIGINT=116, FLOAT=117, INVALID_EXPONENT=118, INTEGER=119, INVALID_HEX_NUMBER=120, 
		INVALID_NUMBER_SUFFIX=121, LINE_COMMENT=122, REGEX=123, TEMPLATE_START=124, 
		WS=125, ERROR_TOKEN=126, TEMPLATE_EXPR_START=127, TEMPLATE_END=128, BLOCK_COMMENT_END=129, 
		BLOCK_COMMENT_START=130, STRING_START_DOUBLE=131, STRING_START_SINGLE=132, 
		TEMPLATE_DOLLAR=133;
	public static final int
		RULE_program = 0, RULE_block = 1, RULE_statement = 2, RULE_emptyStatement = 3, 
		RULE_labelledStatement = 4, RULE_expressionStatement = 5, RULE_eos = 6, 
		RULE_returnStatement = 7, RULE_throwStatement = 8, RULE_breakStatement = 9, 
		RULE_continueStatement = 10, RULE_debuggerStatement = 11, RULE_ifStatement = 12, 
		RULE_switchStatement = 13, RULE_caseBlock = 14, RULE_caseClause = 15, 
		RULE_defaultClause = 16, RULE_iterationStatement = 17, RULE_forInit = 18, 
		RULE_forEachTarget = 19, RULE_tryStatement = 20, RULE_catchClause = 21, 
		RULE_finallyClause = 22, RULE_literal = 23, RULE_templateLiteral = 24, 
		RULE_arrayLiteral = 25, RULE_arrayElement = 26, RULE_objectLiteral = 27, 
		RULE_propertyDefinition = 28, RULE_propertyName = 29, RULE_reservedWord = 30, 
		RULE_bindingPattern = 31, RULE_bindingDefault = 32, RULE_bindingProperty = 33, 
		RULE_objectRest = 34, RULE_variableStatement = 35, RULE_variableDeclaration = 36, 
		RULE_constDeclaration = 37, RULE_identifier = 38, RULE_formalParameters = 39, 
		RULE_parameter = 40, RULE_bindingElement = 41, RULE_restParameter = 42, 
		RULE_functionBody = 43, RULE_functionDeclaration = 44, RULE_functionExpression = 45, 
		RULE_arrowFunction = 46, RULE_arrowParameters = 47, RULE_methodDefinition = 48, 
		RULE_classDeclaration = 49, RULE_classExpression = 50, RULE_classBody = 51, 
		RULE_classElement = 52, RULE_importStatement = 53, RULE_importClause = 54, 
		RULE_nameSpaceImport = 55, RULE_namedImports = 56, RULE_importSpecifier = 57, 
		RULE_exportStatement = 58, RULE_namedExports = 59, RULE_exportSpecifier = 60, 
		RULE_expression = 61, RULE_newCallee = 62, RULE_memberName = 63, RULE_primaryExpression = 64, 
		RULE_arguments = 65, RULE_argument = 66, RULE_assignmentOperator = 67;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "block", "statement", "emptyStatement", "labelledStatement", 
			"expressionStatement", "eos", "returnStatement", "throwStatement", "breakStatement", 
			"continueStatement", "debuggerStatement", "ifStatement", "switchStatement", 
			"caseBlock", "caseClause", "defaultClause", "iterationStatement", "forInit", 
			"forEachTarget", "tryStatement", "catchClause", "finallyClause", "literal", 
			"templateLiteral", "arrayLiteral", "arrayElement", "objectLiteral", "propertyDefinition", 
			"propertyName", "reservedWord", "bindingPattern", "bindingDefault", "bindingProperty", 
			"objectRest", "variableStatement", "variableDeclaration", "constDeclaration", 
			"identifier", "formalParameters", "parameter", "bindingElement", "restParameter", 
			"functionBody", "functionDeclaration", "functionExpression", "arrowFunction", 
			"arrowParameters", "methodDefinition", "classDeclaration", "classExpression", 
			"classBody", "classElement", "importStatement", "importClause", "nameSpaceImport", 
			"namedImports", "importSpecifier", "exportStatement", "namedExports", 
			"exportSpecifier", "expression", "newCallee", "memberName", "primaryExpression", 
			"arguments", "argument", "assignmentOperator"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, null, null, null, "'break'", "'case'", "'catch'", "'class'", 
			"'const'", "'continue'", "'default'", "'delete'", "'do'", "'else'", "'export'", 
			"'extends'", "'finally'", "'for'", "'function'", "'if'", "'import'", 
			"'in'", "'instanceof'", "'new'", "'return'", "'super'", "'switch'", "'this'", 
			"'throw'", "'try'", "'typeof'", "'var'", "'void'", "'while'", "'await'", 
			"'debugger'", "'enum'", "'with'", "'yield'", "'let'", null, "'null'", 
			"'async'", "'of'", "'static'", "'get'", "'set'", "'from'", "'as'", null, 
			null, "'='", "'=='", "'==='", "'!'", "'!='", "'!=='", "'<'", "'>'", "'<='", 
			"'>='", "'+'", "'-'", "'*'", "'/'", "'%'", "'&&'", "'||'", "'++'", "'--'", 
			"'&'", "'|'", "'^'", "'~'", "'<<'", "'>>'", "'>>>'", "'+='", "'-='", 
			"'**'", "'**='", "'*='", "'/='", "'%='", "'&='", "'|='", "'^='", "'<<='", 
			"'>>='", "'>>>='", "'&&='", "'||='", "'??'", "'??='", "'?.'", "'=>'", 
			"'('", "')'", "'['", "']'", "'{'", "'}'", "';'", "','", "'.'", "'...'", 
			"'?'", "':'", null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, "'${'", null, "'*/'", "'/*'", 
			"'\"'", "'''", "'$'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "STRING", "UNTERMINATED_COMMENT", "UNTERMINATED_STRING", "UNTERMINATED_TEMPLATE", 
			"TEMPLATE_CHUNK", "BREAK", "CASE", "CATCH", "CLASS", "CONST", "CONTINUE", 
			"DEFAULT", "DELETE", "DO", "ELSE", "EXPORT", "EXTENDS", "FINALLY", "FOR", 
			"FUNCTION", "IF", "IMPORT", "IN", "INSTANCEOF", "NEW", "RETURN", "SUPER", 
			"SWITCH", "THIS", "THROW", "TRY", "TYPEOF", "VAR", "VOID", "WHILE", "AWAIT", 
			"DEBUGGER", "ENUM", "WITH", "YIELD", "LET", "BOOLEAN", "NULL", "ASYNC", 
			"OF", "STATIC", "GET", "SET", "FROM", "AS", "PRIVATE_IDENTIFIER", "IDENTIFIER", 
			"ASSIGN", "EQUALS", "STRICT_EQUALS", "NOT", "NOT_EQUALS", "STRICT_NOT_EQUALS", 
			"LT", "GT", "LE", "GE", "PLUS", "MINUS", "MULTIPLY", "DIVIDE", "MOD", 
			"AND", "OR", "INCREMENT", "DECREMENT", "BIT_AND", "BIT_OR", "BIT_XOR", 
			"BIT_NOT", "SHL", "SHR", "USHR", "PLUS_ASSIGN", "MINUS_ASSIGN", "EXPONENTIATION", 
			"EXPONENTIATION_ASSIGN", "MULTIPLY_ASSIGN", "DIVIDE_ASSIGN", "MOD_ASSIGN", 
			"BIT_AND_ASSIGN", "BIT_OR_ASSIGN", "BIT_XOR_ASSIGN", "SHL_ASSIGN", "SHR_ASSIGN", 
			"USHR_ASSIGN", "AND_ASSIGN", "OR_ASSIGN", "NULLISH_COALESCING", "NULLISH_ASSIGN", 
			"OPTIONAL_CHAINING", "ARROW", "OPEN_PAREN", "CLOSE_PAREN", "OPEN_BRACKET", 
			"CLOSE_BRACKET", "OPEN_BRACE", "CLOSE_BRACE", "SEMI_COLON", "COMMA", 
			"DOT", "ELLIPSIS", "QUESTION", "COLON", "BIGINT", "HEX_NUMBER", "OCTAL_NUMBER", 
			"INVALID_OCTAL_NUMBER", "BINARY_NUMBER", "INVALID_BINARY_NUMBER", "INVALID_BIGINT", 
			"FLOAT", "INVALID_EXPONENT", "INTEGER", "INVALID_HEX_NUMBER", "INVALID_NUMBER_SUFFIX", 
			"LINE_COMMENT", "REGEX", "TEMPLATE_START", "WS", "ERROR_TOKEN", "TEMPLATE_EXPR_START", 
			"TEMPLATE_END", "BLOCK_COMMENT_END", "BLOCK_COMMENT_START", "STRING_START_DOUBLE", 
			"STRING_START_SINGLE", "TEMPLATE_DOLLAR"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "MiniJSParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public MiniJSParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(MiniJSParser.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(139);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(136);
					statement();
					}
					} 
				}
				setState(141);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			}
			setState(142);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockContext extends ParserRuleContext {
		public TerminalNode OPEN_BRACE() { return getToken(MiniJSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(MiniJSParser.CLOSE_BRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_block);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(144);
			match(OPEN_BRACE);
			setState(148);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(145);
					statement();
					}
					} 
				}
				setState(150);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			}
			setState(151);
			match(CLOSE_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
	 
		public StatementContext() { }
		public void copyFrom(StatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SwitchStmtContext extends StatementContext {
		public SwitchStatementContext switchStatement() {
			return getRuleContext(SwitchStatementContext.class,0);
		}
		public SwitchStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterSwitchStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitSwitchStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitSwitchStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VarStmtContext extends StatementContext {
		public VariableStatementContext variableStatement() {
			return getRuleContext(VariableStatementContext.class,0);
		}
		public VarStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterVarStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitVarStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitVarStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassDeclStmtContext extends StatementContext {
		public ClassDeclarationContext classDeclaration() {
			return getRuleContext(ClassDeclarationContext.class,0);
		}
		public ClassDeclStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterClassDeclStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitClassDeclStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitClassDeclStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BlockStmtContext extends StatementContext {
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public BlockStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterBlockStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitBlockStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitBlockStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TryStmtContext extends StatementContext {
		public TryStatementContext tryStatement() {
			return getRuleContext(TryStatementContext.class,0);
		}
		public TryStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterTryStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitTryStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitTryStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IterStmtContext extends StatementContext {
		public IterationStatementContext iterationStatement() {
			return getRuleContext(IterationStatementContext.class,0);
		}
		public IterStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterIterStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitIterStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitIterStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ContinueStmtContext extends StatementContext {
		public ContinueStatementContext continueStatement() {
			return getRuleContext(ContinueStatementContext.class,0);
		}
		public ContinueStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterContinueStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitContinueStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitContinueStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImportStmtContext extends StatementContext {
		public ImportStatementContext importStatement() {
			return getRuleContext(ImportStatementContext.class,0);
		}
		public ImportStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterImportStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitImportStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitImportStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IfStmtContext extends StatementContext {
		public IfStatementContext ifStatement() {
			return getRuleContext(IfStatementContext.class,0);
		}
		public IfStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterIfStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitIfStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitIfStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprStmtContext extends StatementContext {
		public ExpressionStatementContext expressionStatement() {
			return getRuleContext(ExpressionStatementContext.class,0);
		}
		public ExprStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterExprStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitExprStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitExprStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExportStmtContext extends StatementContext {
		public ExportStatementContext exportStatement() {
			return getRuleContext(ExportStatementContext.class,0);
		}
		public ExportStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterExportStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitExportStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitExportStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BreakStmtContext extends StatementContext {
		public BreakStatementContext breakStatement() {
			return getRuleContext(BreakStatementContext.class,0);
		}
		public BreakStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterBreakStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitBreakStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitBreakStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DebuggerStmtContext extends StatementContext {
		public DebuggerStatementContext debuggerStatement() {
			return getRuleContext(DebuggerStatementContext.class,0);
		}
		public DebuggerStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterDebuggerStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitDebuggerStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitDebuggerStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FuncDeclStmtContext extends StatementContext {
		public FunctionDeclarationContext functionDeclaration() {
			return getRuleContext(FunctionDeclarationContext.class,0);
		}
		public FuncDeclStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterFuncDeclStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitFuncDeclStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitFuncDeclStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EmptyStmtContext extends StatementContext {
		public EmptyStatementContext emptyStatement() {
			return getRuleContext(EmptyStatementContext.class,0);
		}
		public EmptyStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterEmptyStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitEmptyStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitEmptyStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LabelledStmtContext extends StatementContext {
		public LabelledStatementContext labelledStatement() {
			return getRuleContext(LabelledStatementContext.class,0);
		}
		public LabelledStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterLabelledStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitLabelledStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitLabelledStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ReturnStmtContext extends StatementContext {
		public ReturnStatementContext returnStatement() {
			return getRuleContext(ReturnStatementContext.class,0);
		}
		public ReturnStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterReturnStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitReturnStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitReturnStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThrowStmtContext extends StatementContext {
		public ThrowStatementContext throwStatement() {
			return getRuleContext(ThrowStatementContext.class,0);
		}
		public ThrowStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterThrowStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitThrowStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitThrowStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_statement);
		try {
			setState(171);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				_localctx = new BlockStmtContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(153);
				block();
				}
				break;
			case 2:
				_localctx = new VarStmtContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(154);
				variableStatement();
				}
				break;
			case 3:
				_localctx = new FuncDeclStmtContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(155);
				functionDeclaration();
				}
				break;
			case 4:
				_localctx = new ClassDeclStmtContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(156);
				classDeclaration();
				}
				break;
			case 5:
				_localctx = new ImportStmtContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(157);
				importStatement();
				}
				break;
			case 6:
				_localctx = new ExportStmtContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(158);
				exportStatement();
				}
				break;
			case 7:
				_localctx = new EmptyStmtContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(159);
				emptyStatement();
				}
				break;
			case 8:
				_localctx = new LabelledStmtContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(160);
				labelledStatement();
				}
				break;
			case 9:
				_localctx = new ExprStmtContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(161);
				expressionStatement();
				}
				break;
			case 10:
				_localctx = new IfStmtContext(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(162);
				ifStatement();
				}
				break;
			case 11:
				_localctx = new SwitchStmtContext(_localctx);
				enterOuterAlt(_localctx, 11);
				{
				setState(163);
				switchStatement();
				}
				break;
			case 12:
				_localctx = new IterStmtContext(_localctx);
				enterOuterAlt(_localctx, 12);
				{
				setState(164);
				iterationStatement();
				}
				break;
			case 13:
				_localctx = new ContinueStmtContext(_localctx);
				enterOuterAlt(_localctx, 13);
				{
				setState(165);
				continueStatement();
				}
				break;
			case 14:
				_localctx = new BreakStmtContext(_localctx);
				enterOuterAlt(_localctx, 14);
				{
				setState(166);
				breakStatement();
				}
				break;
			case 15:
				_localctx = new ReturnStmtContext(_localctx);
				enterOuterAlt(_localctx, 15);
				{
				setState(167);
				returnStatement();
				}
				break;
			case 16:
				_localctx = new ThrowStmtContext(_localctx);
				enterOuterAlt(_localctx, 16);
				{
				setState(168);
				throwStatement();
				}
				break;
			case 17:
				_localctx = new TryStmtContext(_localctx);
				enterOuterAlt(_localctx, 17);
				{
				setState(169);
				tryStatement();
				}
				break;
			case 18:
				_localctx = new DebuggerStmtContext(_localctx);
				enterOuterAlt(_localctx, 18);
				{
				setState(170);
				debuggerStatement();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EmptyStatementContext extends ParserRuleContext {
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public EmptyStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_emptyStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterEmptyStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitEmptyStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitEmptyStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EmptyStatementContext emptyStatement() throws RecognitionException {
		EmptyStatementContext _localctx = new EmptyStatementContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_emptyStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(173);
			match(SEMI_COLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LabelledStatementContext extends ParserRuleContext {
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public TerminalNode COLON() { return getToken(MiniJSParser.COLON, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public LabelledStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_labelledStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterLabelledStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitLabelledStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitLabelledStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LabelledStatementContext labelledStatement() throws RecognitionException {
		LabelledStatementContext _localctx = new LabelledStatementContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_labelledStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(175);
			identifier();
			setState(176);
			match(COLON);
			setState(177);
			statement();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionStatementContext extends ParserRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public ExpressionStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expressionStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterExpressionStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitExpressionStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitExpressionStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionStatementContext expressionStatement() throws RecognitionException {
		ExpressionStatementContext _localctx = new ExpressionStatementContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_expressionStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(179);
			if (!(_input.LA(1) != OPEN_BRACE && _input.LA(1) != FUNCTION && _input.LA(1) != CLASS)) throw new FailedPredicateException(this, "_input.LA(1) != OPEN_BRACE && _input.LA(1) != FUNCTION && _input.LA(1) != CLASS");
			setState(180);
			expression(0);
			setState(181);
			eos();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EosContext extends ParserRuleContext {
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public TerminalNode EOF() { return getToken(MiniJSParser.EOF, 0); }
		public EosContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_eos; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterEos(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitEos(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitEos(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EosContext eos() throws RecognitionException {
		EosContext _localctx = new EosContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_eos);
		try {
			setState(186);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(183);
				match(SEMI_COLON);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(184);
				match(EOF);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(185);
				if (!( _input.LA(1) == CLOSE_BRACE )) throw new FailedPredicateException(this, " _input.LA(1) == CLOSE_BRACE ");
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReturnStatementContext extends ParserRuleContext {
		public TerminalNode RETURN() { return getToken(MiniJSParser.RETURN, 0); }
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ReturnStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterReturnStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitReturnStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitReturnStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ReturnStatementContext returnStatement() throws RecognitionException {
		ReturnStatementContext _localctx = new ReturnStatementContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_returnStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(188);
			match(RETURN);
			setState(190);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				{
				setState(189);
				expression(0);
				}
				break;
			}
			setState(192);
			eos();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ThrowStatementContext extends ParserRuleContext {
		public TerminalNode THROW() { return getToken(MiniJSParser.THROW, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public ThrowStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_throwStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterThrowStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitThrowStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitThrowStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ThrowStatementContext throwStatement() throws RecognitionException {
		ThrowStatementContext _localctx = new ThrowStatementContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_throwStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(194);
			match(THROW);
			setState(195);
			expression(0);
			setState(196);
			eos();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BreakStatementContext extends ParserRuleContext {
		public TerminalNode BREAK() { return getToken(MiniJSParser.BREAK, 0); }
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public BreakStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_breakStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterBreakStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitBreakStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitBreakStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BreakStatementContext breakStatement() throws RecognitionException {
		BreakStatementContext _localctx = new BreakStatementContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_breakStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(198);
			match(BREAK);
			setState(200);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
			case 1:
				{
				setState(199);
				identifier();
				}
				break;
			}
			setState(202);
			eos();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ContinueStatementContext extends ParserRuleContext {
		public TerminalNode CONTINUE() { return getToken(MiniJSParser.CONTINUE, 0); }
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public ContinueStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_continueStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterContinueStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitContinueStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitContinueStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ContinueStatementContext continueStatement() throws RecognitionException {
		ContinueStatementContext _localctx = new ContinueStatementContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_continueStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(204);
			match(CONTINUE);
			setState(206);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,6,_ctx) ) {
			case 1:
				{
				setState(205);
				identifier();
				}
				break;
			}
			setState(208);
			eos();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DebuggerStatementContext extends ParserRuleContext {
		public TerminalNode DEBUGGER() { return getToken(MiniJSParser.DEBUGGER, 0); }
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public DebuggerStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_debuggerStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterDebuggerStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitDebuggerStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitDebuggerStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DebuggerStatementContext debuggerStatement() throws RecognitionException {
		DebuggerStatementContext _localctx = new DebuggerStatementContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_debuggerStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(210);
			match(DEBUGGER);
			setState(211);
			eos();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStatementContext extends ParserRuleContext {
		public TerminalNode IF() { return getToken(MiniJSParser.IF, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public TerminalNode ELSE() { return getToken(MiniJSParser.ELSE, 0); }
		public IfStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterIfStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitIfStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitIfStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfStatementContext ifStatement() throws RecognitionException {
		IfStatementContext _localctx = new IfStatementContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_ifStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(213);
			match(IF);
			setState(214);
			match(OPEN_PAREN);
			setState(215);
			expression(0);
			setState(216);
			match(CLOSE_PAREN);
			setState(217);
			statement();
			setState(220);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
			case 1:
				{
				setState(218);
				match(ELSE);
				setState(219);
				statement();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SwitchStatementContext extends ParserRuleContext {
		public TerminalNode SWITCH() { return getToken(MiniJSParser.SWITCH, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public CaseBlockContext caseBlock() {
			return getRuleContext(CaseBlockContext.class,0);
		}
		public SwitchStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_switchStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterSwitchStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitSwitchStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitSwitchStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SwitchStatementContext switchStatement() throws RecognitionException {
		SwitchStatementContext _localctx = new SwitchStatementContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_switchStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(222);
			match(SWITCH);
			setState(223);
			match(OPEN_PAREN);
			setState(224);
			expression(0);
			setState(225);
			match(CLOSE_PAREN);
			setState(226);
			caseBlock();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CaseBlockContext extends ParserRuleContext {
		public TerminalNode OPEN_BRACE() { return getToken(MiniJSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(MiniJSParser.CLOSE_BRACE, 0); }
		public List<CaseClauseContext> caseClause() {
			return getRuleContexts(CaseClauseContext.class);
		}
		public CaseClauseContext caseClause(int i) {
			return getRuleContext(CaseClauseContext.class,i);
		}
		public DefaultClauseContext defaultClause() {
			return getRuleContext(DefaultClauseContext.class,0);
		}
		public CaseBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_caseBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterCaseBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitCaseBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitCaseBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CaseBlockContext caseBlock() throws RecognitionException {
		CaseBlockContext _localctx = new CaseBlockContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_caseBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(228);
			match(OPEN_BRACE);
			setState(232);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CASE) {
				{
				{
				setState(229);
				caseClause();
				}
				}
				setState(234);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(242);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DEFAULT) {
				{
				setState(235);
				defaultClause();
				setState(239);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==CASE) {
					{
					{
					setState(236);
					caseClause();
					}
					}
					setState(241);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(244);
			match(CLOSE_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CaseClauseContext extends ParserRuleContext {
		public TerminalNode CASE() { return getToken(MiniJSParser.CASE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode COLON() { return getToken(MiniJSParser.COLON, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public CaseClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_caseClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterCaseClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitCaseClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitCaseClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CaseClauseContext caseClause() throws RecognitionException {
		CaseClauseContext _localctx = new CaseClauseContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_caseClause);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(246);
			match(CASE);
			setState(247);
			expression(0);
			setState(248);
			match(COLON);
			setState(252);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(249);
					statement();
					}
					} 
				}
				setState(254);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DefaultClauseContext extends ParserRuleContext {
		public TerminalNode DEFAULT() { return getToken(MiniJSParser.DEFAULT, 0); }
		public TerminalNode COLON() { return getToken(MiniJSParser.COLON, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public DefaultClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_defaultClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterDefaultClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitDefaultClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitDefaultClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DefaultClauseContext defaultClause() throws RecognitionException {
		DefaultClauseContext _localctx = new DefaultClauseContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_defaultClause);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(255);
			match(DEFAULT);
			setState(256);
			match(COLON);
			setState(260);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(257);
					statement();
					}
					} 
				}
				setState(262);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IterationStatementContext extends ParserRuleContext {
		public IterationStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_iterationStatement; }
	 
		public IterationStatementContext() { }
		public void copyFrom(IterationStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForInStmtContext extends IterationStatementContext {
		public TerminalNode FOR() { return getToken(MiniJSParser.FOR, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public ForEachTargetContext forEachTarget() {
			return getRuleContext(ForEachTargetContext.class,0);
		}
		public TerminalNode IN() { return getToken(MiniJSParser.IN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public ForInStmtContext(IterationStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterForInStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitForInStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitForInStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class WhileStmtContext extends IterationStatementContext {
		public TerminalNode WHILE() { return getToken(MiniJSParser.WHILE, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public WhileStmtContext(IterationStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterWhileStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitWhileStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitWhileStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForAwaitOfStmtContext extends IterationStatementContext {
		public TerminalNode FOR() { return getToken(MiniJSParser.FOR, 0); }
		public TerminalNode AWAIT() { return getToken(MiniJSParser.AWAIT, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public ForEachTargetContext forEachTarget() {
			return getRuleContext(ForEachTargetContext.class,0);
		}
		public TerminalNode OF() { return getToken(MiniJSParser.OF, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public ForAwaitOfStmtContext(IterationStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterForAwaitOfStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitForAwaitOfStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitForAwaitOfStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForOfStmtContext extends IterationStatementContext {
		public TerminalNode FOR() { return getToken(MiniJSParser.FOR, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public ForEachTargetContext forEachTarget() {
			return getRuleContext(ForEachTargetContext.class,0);
		}
		public TerminalNode OF() { return getToken(MiniJSParser.OF, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public ForOfStmtContext(IterationStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterForOfStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitForOfStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitForOfStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DoWhileStmtContext extends IterationStatementContext {
		public TerminalNode DO() { return getToken(MiniJSParser.DO, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public TerminalNode WHILE() { return getToken(MiniJSParser.WHILE, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public DoWhileStmtContext(IterationStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterDoWhileStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitDoWhileStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitDoWhileStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForStmtContext extends IterationStatementContext {
		public TerminalNode FOR() { return getToken(MiniJSParser.FOR, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public ForInitContext forInit() {
			return getRuleContext(ForInitContext.class,0);
		}
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public ForStmtContext(IterationStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterForStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitForStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitForStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IterationStatementContext iterationStatement() throws RecognitionException {
		IterationStatementContext _localctx = new IterationStatementContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_iterationStatement);
		int _la;
		try {
			setState(316);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
			case 1:
				_localctx = new DoWhileStmtContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(263);
				match(DO);
				setState(264);
				statement();
				setState(265);
				match(WHILE);
				setState(266);
				match(OPEN_PAREN);
				setState(267);
				expression(0);
				setState(268);
				match(CLOSE_PAREN);
				setState(270);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
				case 1:
					{
					setState(269);
					match(SEMI_COLON);
					}
					break;
				}
				}
				break;
			case 2:
				_localctx = new WhileStmtContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(272);
				match(WHILE);
				setState(273);
				match(OPEN_PAREN);
				setState(274);
				expression(0);
				setState(275);
				match(CLOSE_PAREN);
				setState(276);
				statement();
				}
				break;
			case 3:
				_localctx = new ForStmtContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(278);
				match(FOR);
				setState(279);
				match(OPEN_PAREN);
				setState(280);
				forInit();
				setState(282);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -9144562251010661886L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 1776037095077316801L) != 0)) {
					{
					setState(281);
					expression(0);
					}
				}

				setState(284);
				match(SEMI_COLON);
				setState(286);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -9144562251010661886L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 1776037095077316801L) != 0)) {
					{
					setState(285);
					expression(0);
					}
				}

				setState(288);
				match(CLOSE_PAREN);
				setState(289);
				statement();
				}
				break;
			case 4:
				_localctx = new ForInStmtContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(291);
				match(FOR);
				setState(292);
				match(OPEN_PAREN);
				setState(293);
				forEachTarget();
				setState(294);
				match(IN);
				setState(295);
				expression(0);
				setState(296);
				match(CLOSE_PAREN);
				setState(297);
				statement();
				}
				break;
			case 5:
				_localctx = new ForOfStmtContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(299);
				match(FOR);
				setState(300);
				match(OPEN_PAREN);
				setState(301);
				forEachTarget();
				setState(302);
				match(OF);
				setState(303);
				expression(0);
				setState(304);
				match(CLOSE_PAREN);
				setState(305);
				statement();
				}
				break;
			case 6:
				_localctx = new ForAwaitOfStmtContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(307);
				match(FOR);
				setState(308);
				match(AWAIT);
				setState(309);
				match(OPEN_PAREN);
				setState(310);
				forEachTarget();
				setState(311);
				match(OF);
				setState(312);
				expression(0);
				setState(313);
				match(CLOSE_PAREN);
				setState(314);
				statement();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForInitContext extends ParserRuleContext {
		public VariableStatementContext variableStatement() {
			return getRuleContext(VariableStatementContext.class,0);
		}
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ForInitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forInit; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterForInit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitForInit(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitForInit(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForInitContext forInit() throws RecognitionException {
		ForInitContext _localctx = new ForInitContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_forInit);
		int _la;
		try {
			setState(323);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CONST:
			case VAR:
			case LET:
				enterOuterAlt(_localctx, 1);
				{
				setState(318);
				variableStatement();
				}
				break;
			case STRING:
			case CLASS:
			case DELETE:
			case FUNCTION:
			case NEW:
			case SUPER:
			case THIS:
			case TYPEOF:
			case VOID:
			case AWAIT:
			case YIELD:
			case BOOLEAN:
			case NULL:
			case ASYNC:
			case OF:
			case STATIC:
			case GET:
			case SET:
			case FROM:
			case AS:
			case IDENTIFIER:
			case NOT:
			case PLUS:
			case MINUS:
			case INCREMENT:
			case DECREMENT:
			case BIT_NOT:
			case OPEN_PAREN:
			case OPEN_BRACKET:
			case OPEN_BRACE:
			case SEMI_COLON:
			case BIGINT:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
			case REGEX:
			case TEMPLATE_START:
				enterOuterAlt(_localctx, 2);
				{
				setState(320);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -9144562251010661886L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 1776037095077316801L) != 0)) {
					{
					setState(319);
					expression(0);
					}
				}

				setState(322);
				match(SEMI_COLON);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForEachTargetContext extends ParserRuleContext {
		public TerminalNode VAR() { return getToken(MiniJSParser.VAR, 0); }
		public TerminalNode LET() { return getToken(MiniJSParser.LET, 0); }
		public TerminalNode CONST() { return getToken(MiniJSParser.CONST, 0); }
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public BindingPatternContext bindingPattern() {
			return getRuleContext(BindingPatternContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ForEachTargetContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forEachTarget; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterForEachTarget(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitForEachTarget(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitForEachTarget(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForEachTargetContext forEachTarget() throws RecognitionException {
		ForEachTargetContext _localctx = new ForEachTargetContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_forEachTarget);
		int _la;
		try {
			setState(331);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CONST:
			case VAR:
			case LET:
				enterOuterAlt(_localctx, 1);
				{
				setState(325);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 2207613191168L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(328);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case ASYNC:
				case OF:
				case STATIC:
				case GET:
				case SET:
				case FROM:
				case AS:
				case IDENTIFIER:
					{
					setState(326);
					identifier();
					}
					break;
				case OPEN_BRACKET:
				case OPEN_BRACE:
					{
					setState(327);
					bindingPattern();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				break;
			case STRING:
			case CLASS:
			case DELETE:
			case FUNCTION:
			case NEW:
			case SUPER:
			case THIS:
			case TYPEOF:
			case VOID:
			case AWAIT:
			case YIELD:
			case BOOLEAN:
			case NULL:
			case ASYNC:
			case OF:
			case STATIC:
			case GET:
			case SET:
			case FROM:
			case AS:
			case IDENTIFIER:
			case NOT:
			case PLUS:
			case MINUS:
			case INCREMENT:
			case DECREMENT:
			case BIT_NOT:
			case OPEN_PAREN:
			case OPEN_BRACKET:
			case OPEN_BRACE:
			case BIGINT:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
			case REGEX:
			case TEMPLATE_START:
				enterOuterAlt(_localctx, 2);
				{
				setState(330);
				expression(0);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TryStatementContext extends ParserRuleContext {
		public TerminalNode TRY() { return getToken(MiniJSParser.TRY, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public CatchClauseContext catchClause() {
			return getRuleContext(CatchClauseContext.class,0);
		}
		public FinallyClauseContext finallyClause() {
			return getRuleContext(FinallyClauseContext.class,0);
		}
		public TryStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tryStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterTryStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitTryStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitTryStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TryStatementContext tryStatement() throws RecognitionException {
		TryStatementContext _localctx = new TryStatementContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_tryStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(333);
			match(TRY);
			setState(334);
			block();
			setState(340);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CATCH:
				{
				setState(335);
				catchClause();
				setState(337);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,21,_ctx) ) {
				case 1:
					{
					setState(336);
					finallyClause();
					}
					break;
				}
				}
				break;
			case FINALLY:
				{
				setState(339);
				finallyClause();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CatchClauseContext extends ParserRuleContext {
		public TerminalNode CATCH() { return getToken(MiniJSParser.CATCH, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public BindingPatternContext bindingPattern() {
			return getRuleContext(BindingPatternContext.class,0);
		}
		public CatchClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_catchClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterCatchClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitCatchClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitCatchClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CatchClauseContext catchClause() throws RecognitionException {
		CatchClauseContext _localctx = new CatchClauseContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_catchClause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(342);
			match(CATCH);
			setState(350);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==OPEN_PAREN) {
				{
				setState(343);
				match(OPEN_PAREN);
				setState(346);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case ASYNC:
				case OF:
				case STATIC:
				case GET:
				case SET:
				case FROM:
				case AS:
				case IDENTIFIER:
					{
					setState(344);
					identifier();
					}
					break;
				case OPEN_BRACKET:
				case OPEN_BRACE:
					{
					setState(345);
					bindingPattern();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(348);
				match(CLOSE_PAREN);
				}
			}

			setState(352);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FinallyClauseContext extends ParserRuleContext {
		public TerminalNode FINALLY() { return getToken(MiniJSParser.FINALLY, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public FinallyClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_finallyClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterFinallyClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitFinallyClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitFinallyClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FinallyClauseContext finallyClause() throws RecognitionException {
		FinallyClauseContext _localctx = new FinallyClauseContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_finallyClause);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(354);
			match(FINALLY);
			setState(355);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LiteralContext extends ParserRuleContext {
		public TerminalNode INTEGER() { return getToken(MiniJSParser.INTEGER, 0); }
		public TerminalNode FLOAT() { return getToken(MiniJSParser.FLOAT, 0); }
		public TerminalNode HEX_NUMBER() { return getToken(MiniJSParser.HEX_NUMBER, 0); }
		public TerminalNode OCTAL_NUMBER() { return getToken(MiniJSParser.OCTAL_NUMBER, 0); }
		public TerminalNode BINARY_NUMBER() { return getToken(MiniJSParser.BINARY_NUMBER, 0); }
		public TerminalNode BIGINT() { return getToken(MiniJSParser.BIGINT, 0); }
		public TerminalNode STRING() { return getToken(MiniJSParser.STRING, 0); }
		public TerminalNode BOOLEAN() { return getToken(MiniJSParser.BOOLEAN, 0); }
		public TerminalNode NULL() { return getToken(MiniJSParser.NULL, 0); }
		public TerminalNode REGEX() { return getToken(MiniJSParser.REGEX, 0); }
		public LiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_literal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LiteralContext literal() throws RecognitionException {
		LiteralContext _localctx = new LiteralContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_literal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(357);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 13194139533314L) != 0) || ((((_la - 110)) & ~0x3f) == 0 && ((1L << (_la - 110)) & 8855L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateLiteralContext extends ParserRuleContext {
		public TerminalNode TEMPLATE_START() { return getToken(MiniJSParser.TEMPLATE_START, 0); }
		public TerminalNode TEMPLATE_END() { return getToken(MiniJSParser.TEMPLATE_END, 0); }
		public List<TerminalNode> TEMPLATE_CHUNK() { return getTokens(MiniJSParser.TEMPLATE_CHUNK); }
		public TerminalNode TEMPLATE_CHUNK(int i) {
			return getToken(MiniJSParser.TEMPLATE_CHUNK, i);
		}
		public List<TerminalNode> TEMPLATE_EXPR_START() { return getTokens(MiniJSParser.TEMPLATE_EXPR_START); }
		public TerminalNode TEMPLATE_EXPR_START(int i) {
			return getToken(MiniJSParser.TEMPLATE_EXPR_START, i);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> CLOSE_BRACE() { return getTokens(MiniJSParser.CLOSE_BRACE); }
		public TerminalNode CLOSE_BRACE(int i) {
			return getToken(MiniJSParser.CLOSE_BRACE, i);
		}
		public TemplateLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_templateLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterTemplateLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitTemplateLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitTemplateLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplateLiteralContext templateLiteral() throws RecognitionException {
		TemplateLiteralContext _localctx = new TemplateLiteralContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_templateLiteral);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(359);
			match(TEMPLATE_START);
			setState(367);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==TEMPLATE_CHUNK || _la==TEMPLATE_EXPR_START) {
				{
				setState(365);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case TEMPLATE_CHUNK:
					{
					setState(360);
					match(TEMPLATE_CHUNK);
					}
					break;
				case TEMPLATE_EXPR_START:
					{
					setState(361);
					match(TEMPLATE_EXPR_START);
					setState(362);
					expression(0);
					setState(363);
					match(CLOSE_BRACE);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(369);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(370);
			match(TEMPLATE_END);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayLiteralContext extends ParserRuleContext {
		public TerminalNode OPEN_BRACKET() { return getToken(MiniJSParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(MiniJSParser.CLOSE_BRACKET, 0); }
		public List<TerminalNode> COMMA() { return getTokens(MiniJSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MiniJSParser.COMMA, i);
		}
		public List<ArrayElementContext> arrayElement() {
			return getRuleContexts(ArrayElementContext.class);
		}
		public ArrayElementContext arrayElement(int i) {
			return getRuleContext(ArrayElementContext.class,i);
		}
		public ArrayLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterArrayLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitArrayLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitArrayLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayLiteralContext arrayLiteral() throws RecognitionException {
		ArrayLiteralContext _localctx = new ArrayLiteralContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_arrayLiteral);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(372);
			match(OPEN_BRACKET);
			setState(379);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,28,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(374);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -9144562251010661886L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 1776045891170339009L) != 0)) {
						{
						setState(373);
						arrayElement();
						}
					}

					setState(376);
					match(COMMA);
					}
					} 
				}
				setState(381);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,28,_ctx);
			}
			setState(383);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -9144562251010661886L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 1776045891170339009L) != 0)) {
				{
				setState(382);
				arrayElement();
				}
			}

			setState(385);
			match(CLOSE_BRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayElementContext extends ParserRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode ELLIPSIS() { return getToken(MiniJSParser.ELLIPSIS, 0); }
		public ArrayElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterArrayElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitArrayElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitArrayElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayElementContext arrayElement() throws RecognitionException {
		ArrayElementContext _localctx = new ArrayElementContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_arrayElement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(388);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELLIPSIS) {
				{
				setState(387);
				match(ELLIPSIS);
				}
			}

			setState(390);
			expression(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectLiteralContext extends ParserRuleContext {
		public TerminalNode OPEN_BRACE() { return getToken(MiniJSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(MiniJSParser.CLOSE_BRACE, 0); }
		public List<PropertyDefinitionContext> propertyDefinition() {
			return getRuleContexts(PropertyDefinitionContext.class);
		}
		public PropertyDefinitionContext propertyDefinition(int i) {
			return getRuleContext(PropertyDefinitionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(MiniJSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MiniJSParser.COMMA, i);
		}
		public ObjectLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterObjectLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitObjectLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitObjectLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectLiteralContext objectLiteral() throws RecognitionException {
		ObjectLiteralContext _localctx = new ObjectLiteralContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_objectLiteral);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(392);
			match(OPEN_BRACE);
			setState(404);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 9007199254740930L) != 0) || ((((_la - 65)) & ~0x3f) == 0 && ((1L << (_la - 65)) & 23331671101145089L) != 0)) {
				{
				setState(393);
				propertyDefinition();
				setState(398);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,31,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(394);
						match(COMMA);
						setState(395);
						propertyDefinition();
						}
						} 
					}
					setState(400);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,31,_ctx);
				}
				setState(402);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(401);
					match(COMMA);
					}
				}

				}
			}

			setState(406);
			match(CLOSE_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropertyDefinitionContext extends ParserRuleContext {
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public TerminalNode COLON() { return getToken(MiniJSParser.COLON, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public MethodDefinitionContext methodDefinition() {
			return getRuleContext(MethodDefinitionContext.class,0);
		}
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public TerminalNode ELLIPSIS() { return getToken(MiniJSParser.ELLIPSIS, 0); }
		public PropertyDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propertyDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterPropertyDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitPropertyDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitPropertyDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyDefinitionContext propertyDefinition() throws RecognitionException {
		PropertyDefinitionContext _localctx = new PropertyDefinitionContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_propertyDefinition);
		try {
			setState(416);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,34,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(408);
				propertyName();
				setState(409);
				match(COLON);
				setState(410);
				expression(0);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(412);
				methodDefinition();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(413);
				identifier();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(414);
				match(ELLIPSIS);
				setState(415);
				expression(0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropertyNameContext extends ParserRuleContext {
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public ReservedWordContext reservedWord() {
			return getRuleContext(ReservedWordContext.class,0);
		}
		public TerminalNode STRING() { return getToken(MiniJSParser.STRING, 0); }
		public TerminalNode INTEGER() { return getToken(MiniJSParser.INTEGER, 0); }
		public TerminalNode FLOAT() { return getToken(MiniJSParser.FLOAT, 0); }
		public TerminalNode HEX_NUMBER() { return getToken(MiniJSParser.HEX_NUMBER, 0); }
		public TerminalNode OCTAL_NUMBER() { return getToken(MiniJSParser.OCTAL_NUMBER, 0); }
		public TerminalNode BINARY_NUMBER() { return getToken(MiniJSParser.BINARY_NUMBER, 0); }
		public TerminalNode BIGINT() { return getToken(MiniJSParser.BIGINT, 0); }
		public TerminalNode BOOLEAN() { return getToken(MiniJSParser.BOOLEAN, 0); }
		public TerminalNode NULL() { return getToken(MiniJSParser.NULL, 0); }
		public TerminalNode OPEN_BRACKET() { return getToken(MiniJSParser.OPEN_BRACKET, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(MiniJSParser.CLOSE_BRACKET, 0); }
		public PropertyNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propertyName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterPropertyName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitPropertyName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitPropertyName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyNameContext propertyName() throws RecognitionException {
		PropertyNameContext _localctx = new PropertyNameContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_propertyName);
		try {
			setState(433);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ASYNC:
			case OF:
			case STATIC:
			case GET:
			case SET:
			case FROM:
			case AS:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(418);
				identifier();
				}
				break;
			case BREAK:
			case CASE:
			case CATCH:
			case CLASS:
			case CONST:
			case CONTINUE:
			case DEFAULT:
			case DELETE:
			case DO:
			case ELSE:
			case EXPORT:
			case EXTENDS:
			case FINALLY:
			case FOR:
			case FUNCTION:
			case IF:
			case IMPORT:
			case IN:
			case INSTANCEOF:
			case NEW:
			case RETURN:
			case SUPER:
			case SWITCH:
			case THIS:
			case THROW:
			case TRY:
			case TYPEOF:
			case VAR:
			case VOID:
			case WHILE:
			case AWAIT:
			case DEBUGGER:
			case ENUM:
			case WITH:
			case YIELD:
			case LET:
				enterOuterAlt(_localctx, 2);
				{
				setState(419);
				reservedWord();
				}
				break;
			case STRING:
				enterOuterAlt(_localctx, 3);
				{
				setState(420);
				match(STRING);
				}
				break;
			case INTEGER:
				enterOuterAlt(_localctx, 4);
				{
				setState(421);
				match(INTEGER);
				}
				break;
			case FLOAT:
				enterOuterAlt(_localctx, 5);
				{
				setState(422);
				match(FLOAT);
				}
				break;
			case HEX_NUMBER:
				enterOuterAlt(_localctx, 6);
				{
				setState(423);
				match(HEX_NUMBER);
				}
				break;
			case OCTAL_NUMBER:
				enterOuterAlt(_localctx, 7);
				{
				setState(424);
				match(OCTAL_NUMBER);
				}
				break;
			case BINARY_NUMBER:
				enterOuterAlt(_localctx, 8);
				{
				setState(425);
				match(BINARY_NUMBER);
				}
				break;
			case BIGINT:
				enterOuterAlt(_localctx, 9);
				{
				setState(426);
				match(BIGINT);
				}
				break;
			case BOOLEAN:
				enterOuterAlt(_localctx, 10);
				{
				setState(427);
				match(BOOLEAN);
				}
				break;
			case NULL:
				enterOuterAlt(_localctx, 11);
				{
				setState(428);
				match(NULL);
				}
				break;
			case OPEN_BRACKET:
				enterOuterAlt(_localctx, 12);
				{
				setState(429);
				match(OPEN_BRACKET);
				setState(430);
				expression(0);
				setState(431);
				match(CLOSE_BRACKET);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReservedWordContext extends ParserRuleContext {
		public TerminalNode BREAK() { return getToken(MiniJSParser.BREAK, 0); }
		public TerminalNode CASE() { return getToken(MiniJSParser.CASE, 0); }
		public TerminalNode CATCH() { return getToken(MiniJSParser.CATCH, 0); }
		public TerminalNode CLASS() { return getToken(MiniJSParser.CLASS, 0); }
		public TerminalNode CONST() { return getToken(MiniJSParser.CONST, 0); }
		public TerminalNode CONTINUE() { return getToken(MiniJSParser.CONTINUE, 0); }
		public TerminalNode DEFAULT() { return getToken(MiniJSParser.DEFAULT, 0); }
		public TerminalNode DELETE() { return getToken(MiniJSParser.DELETE, 0); }
		public TerminalNode DO() { return getToken(MiniJSParser.DO, 0); }
		public TerminalNode ELSE() { return getToken(MiniJSParser.ELSE, 0); }
		public TerminalNode EXPORT() { return getToken(MiniJSParser.EXPORT, 0); }
		public TerminalNode EXTENDS() { return getToken(MiniJSParser.EXTENDS, 0); }
		public TerminalNode FINALLY() { return getToken(MiniJSParser.FINALLY, 0); }
		public TerminalNode FOR() { return getToken(MiniJSParser.FOR, 0); }
		public TerminalNode FUNCTION() { return getToken(MiniJSParser.FUNCTION, 0); }
		public TerminalNode IF() { return getToken(MiniJSParser.IF, 0); }
		public TerminalNode IMPORT() { return getToken(MiniJSParser.IMPORT, 0); }
		public TerminalNode IN() { return getToken(MiniJSParser.IN, 0); }
		public TerminalNode INSTANCEOF() { return getToken(MiniJSParser.INSTANCEOF, 0); }
		public TerminalNode NEW() { return getToken(MiniJSParser.NEW, 0); }
		public TerminalNode RETURN() { return getToken(MiniJSParser.RETURN, 0); }
		public TerminalNode SUPER() { return getToken(MiniJSParser.SUPER, 0); }
		public TerminalNode SWITCH() { return getToken(MiniJSParser.SWITCH, 0); }
		public TerminalNode THIS() { return getToken(MiniJSParser.THIS, 0); }
		public TerminalNode THROW() { return getToken(MiniJSParser.THROW, 0); }
		public TerminalNode TRY() { return getToken(MiniJSParser.TRY, 0); }
		public TerminalNode TYPEOF() { return getToken(MiniJSParser.TYPEOF, 0); }
		public TerminalNode VAR() { return getToken(MiniJSParser.VAR, 0); }
		public TerminalNode VOID() { return getToken(MiniJSParser.VOID, 0); }
		public TerminalNode WHILE() { return getToken(MiniJSParser.WHILE, 0); }
		public TerminalNode AWAIT() { return getToken(MiniJSParser.AWAIT, 0); }
		public TerminalNode DEBUGGER() { return getToken(MiniJSParser.DEBUGGER, 0); }
		public TerminalNode ENUM() { return getToken(MiniJSParser.ENUM, 0); }
		public TerminalNode WITH() { return getToken(MiniJSParser.WITH, 0); }
		public TerminalNode YIELD() { return getToken(MiniJSParser.YIELD, 0); }
		public TerminalNode LET() { return getToken(MiniJSParser.LET, 0); }
		public ReservedWordContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_reservedWord; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterReservedWord(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitReservedWord(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitReservedWord(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ReservedWordContext reservedWord() throws RecognitionException {
		ReservedWordContext _localctx = new ReservedWordContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_reservedWord);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(435);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 4398046511040L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BindingPatternContext extends ParserRuleContext {
		public TerminalNode OPEN_BRACKET() { return getToken(MiniJSParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(MiniJSParser.CLOSE_BRACKET, 0); }
		public List<TerminalNode> COMMA() { return getTokens(MiniJSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MiniJSParser.COMMA, i);
		}
		public List<BindingDefaultContext> bindingDefault() {
			return getRuleContexts(BindingDefaultContext.class);
		}
		public BindingDefaultContext bindingDefault(int i) {
			return getRuleContext(BindingDefaultContext.class,i);
		}
		public RestParameterContext restParameter() {
			return getRuleContext(RestParameterContext.class,0);
		}
		public TerminalNode OPEN_BRACE() { return getToken(MiniJSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(MiniJSParser.CLOSE_BRACE, 0); }
		public ObjectRestContext objectRest() {
			return getRuleContext(ObjectRestContext.class,0);
		}
		public List<BindingPropertyContext> bindingProperty() {
			return getRuleContexts(BindingPropertyContext.class);
		}
		public BindingPropertyContext bindingProperty(int i) {
			return getRuleContext(BindingPropertyContext.class,i);
		}
		public BindingPatternContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bindingPattern; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterBindingPattern(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitBindingPattern(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitBindingPattern(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BindingPatternContext bindingPattern() throws RecognitionException {
		BindingPatternContext _localctx = new BindingPatternContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_bindingPattern);
		int _la;
		try {
			int _alt;
			setState(471);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case OPEN_BRACKET:
				enterOuterAlt(_localctx, 1);
				{
				setState(437);
				match(OPEN_BRACKET);
				setState(444);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,37,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(439);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (((((_la - 44)) & ~0x3f) == 0 && ((1L << (_la - 44)) & 360287970189640063L) != 0)) {
							{
							setState(438);
							bindingDefault();
							}
						}

						setState(441);
						match(COMMA);
						}
						} 
					}
					setState(446);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,37,_ctx);
				}
				setState(449);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case ASYNC:
				case OF:
				case STATIC:
				case GET:
				case SET:
				case FROM:
				case AS:
				case IDENTIFIER:
				case OPEN_BRACKET:
				case OPEN_BRACE:
					{
					setState(447);
					bindingDefault();
					}
					break;
				case ELLIPSIS:
					{
					setState(448);
					restParameter();
					}
					break;
				case CLOSE_BRACKET:
					break;
				default:
					break;
				}
				setState(451);
				match(CLOSE_BRACKET);
				}
				break;
			case OPEN_BRACE:
				enterOuterAlt(_localctx, 2);
				{
				setState(452);
				match(OPEN_BRACE);
				setState(468);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case ELLIPSIS:
					{
					setState(453);
					objectRest();
					}
					break;
				case STRING:
				case BREAK:
				case CASE:
				case CATCH:
				case CLASS:
				case CONST:
				case CONTINUE:
				case DEFAULT:
				case DELETE:
				case DO:
				case ELSE:
				case EXPORT:
				case EXTENDS:
				case FINALLY:
				case FOR:
				case FUNCTION:
				case IF:
				case IMPORT:
				case IN:
				case INSTANCEOF:
				case NEW:
				case RETURN:
				case SUPER:
				case SWITCH:
				case THIS:
				case THROW:
				case TRY:
				case TYPEOF:
				case VAR:
				case VOID:
				case WHILE:
				case AWAIT:
				case DEBUGGER:
				case ENUM:
				case WITH:
				case YIELD:
				case LET:
				case BOOLEAN:
				case NULL:
				case ASYNC:
				case OF:
				case STATIC:
				case GET:
				case SET:
				case FROM:
				case AS:
				case IDENTIFIER:
				case OPEN_BRACKET:
				case BIGINT:
				case HEX_NUMBER:
				case OCTAL_NUMBER:
				case BINARY_NUMBER:
				case FLOAT:
				case INTEGER:
					{
					setState(454);
					bindingProperty();
					setState(459);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,39,_ctx);
					while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1 ) {
							{
							{
							setState(455);
							match(COMMA);
							setState(456);
							bindingProperty();
							}
							} 
						}
						setState(461);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,39,_ctx);
					}
					setState(466);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==COMMA) {
						{
						setState(462);
						match(COMMA);
						setState(464);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (_la==ELLIPSIS) {
							{
							setState(463);
							objectRest();
							}
						}

						}
					}

					}
					break;
				case CLOSE_BRACE:
					break;
				default:
					break;
				}
				setState(470);
				match(CLOSE_BRACE);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BindingDefaultContext extends ParserRuleContext {
		public BindingElementContext bindingElement() {
			return getRuleContext(BindingElementContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(MiniJSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public BindingDefaultContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bindingDefault; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterBindingDefault(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitBindingDefault(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitBindingDefault(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BindingDefaultContext bindingDefault() throws RecognitionException {
		BindingDefaultContext _localctx = new BindingDefaultContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_bindingDefault);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(473);
			bindingElement();
			setState(476);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASSIGN) {
				{
				setState(474);
				match(ASSIGN);
				setState(475);
				expression(0);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BindingPropertyContext extends ParserRuleContext {
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public TerminalNode COLON() { return getToken(MiniJSParser.COLON, 0); }
		public BindingDefaultContext bindingDefault() {
			return getRuleContext(BindingDefaultContext.class,0);
		}
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(MiniJSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public BindingPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bindingProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterBindingProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitBindingProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitBindingProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BindingPropertyContext bindingProperty() throws RecognitionException {
		BindingPropertyContext _localctx = new BindingPropertyContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_bindingProperty);
		int _la;
		try {
			setState(487);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,46,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(478);
				propertyName();
				setState(479);
				match(COLON);
				setState(480);
				bindingDefault();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(482);
				identifier();
				setState(485);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ASSIGN) {
					{
					setState(483);
					match(ASSIGN);
					setState(484);
					expression(0);
					}
				}

				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectRestContext extends ParserRuleContext {
		public TerminalNode ELLIPSIS() { return getToken(MiniJSParser.ELLIPSIS, 0); }
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public ObjectRestContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectRest; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterObjectRest(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitObjectRest(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitObjectRest(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectRestContext objectRest() throws RecognitionException {
		ObjectRestContext _localctx = new ObjectRestContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_objectRest);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(489);
			match(ELLIPSIS);
			setState(490);
			identifier();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariableStatementContext extends ParserRuleContext {
		public List<VariableDeclarationContext> variableDeclaration() {
			return getRuleContexts(VariableDeclarationContext.class);
		}
		public VariableDeclarationContext variableDeclaration(int i) {
			return getRuleContext(VariableDeclarationContext.class,i);
		}
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public TerminalNode VAR() { return getToken(MiniJSParser.VAR, 0); }
		public TerminalNode LET() { return getToken(MiniJSParser.LET, 0); }
		public List<TerminalNode> COMMA() { return getTokens(MiniJSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MiniJSParser.COMMA, i);
		}
		public TerminalNode CONST() { return getToken(MiniJSParser.CONST, 0); }
		public List<ConstDeclarationContext> constDeclaration() {
			return getRuleContexts(ConstDeclarationContext.class);
		}
		public ConstDeclarationContext constDeclaration(int i) {
			return getRuleContext(ConstDeclarationContext.class,i);
		}
		public VariableStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterVariableStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitVariableStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitVariableStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableStatementContext variableStatement() throws RecognitionException {
		VariableStatementContext _localctx = new VariableStatementContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_variableStatement);
		int _la;
		try {
			int _alt;
			setState(514);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case VAR:
			case LET:
				enterOuterAlt(_localctx, 1);
				{
				setState(492);
				_la = _input.LA(1);
				if ( !(_la==VAR || _la==LET) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(493);
				variableDeclaration();
				setState(498);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,47,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(494);
						match(COMMA);
						setState(495);
						variableDeclaration();
						}
						} 
					}
					setState(500);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,47,_ctx);
				}
				setState(501);
				eos();
				}
				break;
			case CONST:
				enterOuterAlt(_localctx, 2);
				{
				setState(503);
				match(CONST);
				setState(504);
				constDeclaration();
				setState(509);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,48,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(505);
						match(COMMA);
						setState(506);
						constDeclaration();
						}
						} 
					}
					setState(511);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,48,_ctx);
				}
				setState(512);
				eos();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclarationContext extends ParserRuleContext {
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(MiniJSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public BindingPatternContext bindingPattern() {
			return getRuleContext(BindingPatternContext.class,0);
		}
		public VariableDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterVariableDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitVariableDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitVariableDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDeclarationContext variableDeclaration() throws RecognitionException {
		VariableDeclarationContext _localctx = new VariableDeclarationContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_variableDeclaration);
		try {
			setState(525);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ASYNC:
			case OF:
			case STATIC:
			case GET:
			case SET:
			case FROM:
			case AS:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(516);
				identifier();
				setState(519);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,50,_ctx) ) {
				case 1:
					{
					setState(517);
					match(ASSIGN);
					setState(518);
					expression(0);
					}
					break;
				}
				}
				break;
			case OPEN_BRACKET:
			case OPEN_BRACE:
				enterOuterAlt(_localctx, 2);
				{
				setState(521);
				bindingPattern();
				setState(522);
				match(ASSIGN);
				setState(523);
				expression(0);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConstDeclarationContext extends ParserRuleContext {
		public TerminalNode ASSIGN() { return getToken(MiniJSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public BindingPatternContext bindingPattern() {
			return getRuleContext(BindingPatternContext.class,0);
		}
		public ConstDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterConstDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitConstDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitConstDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConstDeclarationContext constDeclaration() throws RecognitionException {
		ConstDeclarationContext _localctx = new ConstDeclarationContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_constDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(529);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ASYNC:
			case OF:
			case STATIC:
			case GET:
			case SET:
			case FROM:
			case AS:
			case IDENTIFIER:
				{
				setState(527);
				identifier();
				}
				break;
			case OPEN_BRACKET:
			case OPEN_BRACE:
				{
				setState(528);
				bindingPattern();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(531);
			match(ASSIGN);
			setState(532);
			expression(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(MiniJSParser.IDENTIFIER, 0); }
		public TerminalNode ASYNC() { return getToken(MiniJSParser.ASYNC, 0); }
		public TerminalNode OF() { return getToken(MiniJSParser.OF, 0); }
		public TerminalNode STATIC() { return getToken(MiniJSParser.STATIC, 0); }
		public TerminalNode GET() { return getToken(MiniJSParser.GET, 0); }
		public TerminalNode SET() { return getToken(MiniJSParser.SET, 0); }
		public TerminalNode FROM() { return getToken(MiniJSParser.FROM, 0); }
		public TerminalNode AS() { return getToken(MiniJSParser.AS, 0); }
		public IdentifierContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_identifier; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterIdentifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitIdentifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitIdentifier(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IdentifierContext identifier() throws RecognitionException {
		IdentifierContext _localctx = new IdentifierContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_identifier);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(534);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 6737807255011328L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FormalParametersContext extends ParserRuleContext {
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public RestParameterContext restParameter() {
			return getRuleContext(RestParameterContext.class,0);
		}
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(MiniJSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MiniJSParser.COMMA, i);
		}
		public FormalParametersContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_formalParameters; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterFormalParameters(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitFormalParameters(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitFormalParameters(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FormalParametersContext formalParameters() throws RecognitionException {
		FormalParametersContext _localctx = new FormalParametersContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_formalParameters);
		try {
			int _alt;
			setState(558);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,55,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(536);
				match(OPEN_PAREN);
				setState(537);
				match(CLOSE_PAREN);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(538);
				match(OPEN_PAREN);
				setState(539);
				restParameter();
				setState(540);
				match(CLOSE_PAREN);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(542);
				match(OPEN_PAREN);
				setState(543);
				parameter();
				setState(548);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,53,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(544);
						match(COMMA);
						setState(545);
						parameter();
						}
						} 
					}
					setState(550);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,53,_ctx);
				}
				setState(554);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,54,_ctx) ) {
				case 1:
					{
					setState(551);
					match(COMMA);
					setState(552);
					restParameter();
					}
					break;
				case 2:
					{
					setState(553);
					match(COMMA);
					}
					break;
				}
				setState(556);
				match(CLOSE_PAREN);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterContext extends ParserRuleContext {
		public BindingElementContext bindingElement() {
			return getRuleContext(BindingElementContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(MiniJSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ParameterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitParameter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitParameter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterContext parameter() throws RecognitionException {
		ParameterContext _localctx = new ParameterContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_parameter);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(560);
			bindingElement();
			setState(563);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASSIGN) {
				{
				setState(561);
				match(ASSIGN);
				setState(562);
				expression(0);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BindingElementContext extends ParserRuleContext {
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public BindingPatternContext bindingPattern() {
			return getRuleContext(BindingPatternContext.class,0);
		}
		public BindingElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bindingElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterBindingElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitBindingElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitBindingElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BindingElementContext bindingElement() throws RecognitionException {
		BindingElementContext _localctx = new BindingElementContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_bindingElement);
		try {
			setState(567);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ASYNC:
			case OF:
			case STATIC:
			case GET:
			case SET:
			case FROM:
			case AS:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(565);
				identifier();
				}
				break;
			case OPEN_BRACKET:
			case OPEN_BRACE:
				enterOuterAlt(_localctx, 2);
				{
				setState(566);
				bindingPattern();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RestParameterContext extends ParserRuleContext {
		public TerminalNode ELLIPSIS() { return getToken(MiniJSParser.ELLIPSIS, 0); }
		public BindingElementContext bindingElement() {
			return getRuleContext(BindingElementContext.class,0);
		}
		public RestParameterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_restParameter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterRestParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitRestParameter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitRestParameter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RestParameterContext restParameter() throws RecognitionException {
		RestParameterContext _localctx = new RestParameterContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_restParameter);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(569);
			match(ELLIPSIS);
			setState(570);
			bindingElement();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionBodyContext extends ParserRuleContext {
		public TerminalNode OPEN_BRACE() { return getToken(MiniJSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(MiniJSParser.CLOSE_BRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public FunctionBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterFunctionBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitFunctionBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitFunctionBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionBodyContext functionBody() throws RecognitionException {
		FunctionBodyContext _localctx = new FunctionBodyContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_functionBody);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(572);
			match(OPEN_BRACE);
			setState(576);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,58,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(573);
					statement();
					}
					} 
				}
				setState(578);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,58,_ctx);
			}
			setState(579);
			match(CLOSE_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDeclarationContext extends ParserRuleContext {
		public TerminalNode FUNCTION() { return getToken(MiniJSParser.FUNCTION, 0); }
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public FormalParametersContext formalParameters() {
			return getRuleContext(FormalParametersContext.class,0);
		}
		public FunctionBodyContext functionBody() {
			return getRuleContext(FunctionBodyContext.class,0);
		}
		public TerminalNode ASYNC() { return getToken(MiniJSParser.ASYNC, 0); }
		public TerminalNode MULTIPLY() { return getToken(MiniJSParser.MULTIPLY, 0); }
		public FunctionDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterFunctionDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitFunctionDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitFunctionDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionDeclarationContext functionDeclaration() throws RecognitionException {
		FunctionDeclarationContext _localctx = new FunctionDeclarationContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_functionDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(582);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASYNC) {
				{
				setState(581);
				match(ASYNC);
				}
			}

			setState(584);
			match(FUNCTION);
			setState(586);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==MULTIPLY) {
				{
				setState(585);
				match(MULTIPLY);
				}
			}

			setState(588);
			identifier();
			setState(589);
			formalParameters();
			setState(590);
			functionBody();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionExpressionContext extends ParserRuleContext {
		public TerminalNode FUNCTION() { return getToken(MiniJSParser.FUNCTION, 0); }
		public FormalParametersContext formalParameters() {
			return getRuleContext(FormalParametersContext.class,0);
		}
		public FunctionBodyContext functionBody() {
			return getRuleContext(FunctionBodyContext.class,0);
		}
		public TerminalNode ASYNC() { return getToken(MiniJSParser.ASYNC, 0); }
		public TerminalNode MULTIPLY() { return getToken(MiniJSParser.MULTIPLY, 0); }
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public FunctionExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterFunctionExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitFunctionExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitFunctionExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionExpressionContext functionExpression() throws RecognitionException {
		FunctionExpressionContext _localctx = new FunctionExpressionContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_functionExpression);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(593);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASYNC) {
				{
				setState(592);
				match(ASYNC);
				}
			}

			setState(595);
			match(FUNCTION);
			setState(597);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==MULTIPLY) {
				{
				setState(596);
				match(MULTIPLY);
				}
			}

			setState(600);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 6737807255011328L) != 0)) {
				{
				setState(599);
				identifier();
				}
			}

			setState(602);
			formalParameters();
			setState(603);
			functionBody();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrowFunctionContext extends ParserRuleContext {
		public ArrowParametersContext arrowParameters() {
			return getRuleContext(ArrowParametersContext.class,0);
		}
		public TerminalNode ARROW() { return getToken(MiniJSParser.ARROW, 0); }
		public FunctionBodyContext functionBody() {
			return getRuleContext(FunctionBodyContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode ASYNC() { return getToken(MiniJSParser.ASYNC, 0); }
		public ArrowFunctionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrowFunction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterArrowFunction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitArrowFunction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitArrowFunction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrowFunctionContext arrowFunction() throws RecognitionException {
		ArrowFunctionContext _localctx = new ArrowFunctionContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_arrowFunction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(606);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,64,_ctx) ) {
			case 1:
				{
				setState(605);
				match(ASYNC);
				}
				break;
			}
			setState(608);
			arrowParameters();
			setState(609);
			match(ARROW);
			setState(612);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,65,_ctx) ) {
			case 1:
				{
				setState(610);
				functionBody();
				}
				break;
			case 2:
				{
				setState(611);
				expression(0);
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrowParametersContext extends ParserRuleContext {
		public FormalParametersContext formalParameters() {
			return getRuleContext(FormalParametersContext.class,0);
		}
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public ArrowParametersContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrowParameters; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterArrowParameters(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitArrowParameters(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitArrowParameters(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrowParametersContext arrowParameters() throws RecognitionException {
		ArrowParametersContext _localctx = new ArrowParametersContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_arrowParameters);
		try {
			setState(616);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case OPEN_PAREN:
				enterOuterAlt(_localctx, 1);
				{
				setState(614);
				formalParameters();
				}
				break;
			case ASYNC:
			case OF:
			case STATIC:
			case GET:
			case SET:
			case FROM:
			case AS:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 2);
				{
				setState(615);
				identifier();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodDefinitionContext extends ParserRuleContext {
		public FormalParametersContext formalParameters() {
			return getRuleContext(FormalParametersContext.class,0);
		}
		public FunctionBodyContext functionBody() {
			return getRuleContext(FunctionBodyContext.class,0);
		}
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public TerminalNode PRIVATE_IDENTIFIER() { return getToken(MiniJSParser.PRIVATE_IDENTIFIER, 0); }
		public TerminalNode ASYNC() { return getToken(MiniJSParser.ASYNC, 0); }
		public TerminalNode MULTIPLY() { return getToken(MiniJSParser.MULTIPLY, 0); }
		public TerminalNode GET() { return getToken(MiniJSParser.GET, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public TerminalNode SET() { return getToken(MiniJSParser.SET, 0); }
		public BindingElementContext bindingElement() {
			return getRuleContext(BindingElementContext.class,0);
		}
		public MethodDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterMethodDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitMethodDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitMethodDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodDefinitionContext methodDefinition() throws RecognitionException {
		MethodDefinitionContext _localctx = new MethodDefinitionContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_methodDefinition);
		int _la;
		try {
			setState(649);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,72,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(619);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,67,_ctx) ) {
				case 1:
					{
					setState(618);
					match(ASYNC);
					}
					break;
				}
				setState(622);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==MULTIPLY) {
					{
					setState(621);
					match(MULTIPLY);
					}
				}

				setState(626);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case STRING:
				case BREAK:
				case CASE:
				case CATCH:
				case CLASS:
				case CONST:
				case CONTINUE:
				case DEFAULT:
				case DELETE:
				case DO:
				case ELSE:
				case EXPORT:
				case EXTENDS:
				case FINALLY:
				case FOR:
				case FUNCTION:
				case IF:
				case IMPORT:
				case IN:
				case INSTANCEOF:
				case NEW:
				case RETURN:
				case SUPER:
				case SWITCH:
				case THIS:
				case THROW:
				case TRY:
				case TYPEOF:
				case VAR:
				case VOID:
				case WHILE:
				case AWAIT:
				case DEBUGGER:
				case ENUM:
				case WITH:
				case YIELD:
				case LET:
				case BOOLEAN:
				case NULL:
				case ASYNC:
				case OF:
				case STATIC:
				case GET:
				case SET:
				case FROM:
				case AS:
				case IDENTIFIER:
				case OPEN_BRACKET:
				case BIGINT:
				case HEX_NUMBER:
				case OCTAL_NUMBER:
				case BINARY_NUMBER:
				case FLOAT:
				case INTEGER:
					{
					setState(624);
					propertyName();
					}
					break;
				case PRIVATE_IDENTIFIER:
					{
					setState(625);
					match(PRIVATE_IDENTIFIER);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(628);
				formalParameters();
				setState(629);
				functionBody();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(631);
				match(GET);
				setState(634);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case STRING:
				case BREAK:
				case CASE:
				case CATCH:
				case CLASS:
				case CONST:
				case CONTINUE:
				case DEFAULT:
				case DELETE:
				case DO:
				case ELSE:
				case EXPORT:
				case EXTENDS:
				case FINALLY:
				case FOR:
				case FUNCTION:
				case IF:
				case IMPORT:
				case IN:
				case INSTANCEOF:
				case NEW:
				case RETURN:
				case SUPER:
				case SWITCH:
				case THIS:
				case THROW:
				case TRY:
				case TYPEOF:
				case VAR:
				case VOID:
				case WHILE:
				case AWAIT:
				case DEBUGGER:
				case ENUM:
				case WITH:
				case YIELD:
				case LET:
				case BOOLEAN:
				case NULL:
				case ASYNC:
				case OF:
				case STATIC:
				case GET:
				case SET:
				case FROM:
				case AS:
				case IDENTIFIER:
				case OPEN_BRACKET:
				case BIGINT:
				case HEX_NUMBER:
				case OCTAL_NUMBER:
				case BINARY_NUMBER:
				case FLOAT:
				case INTEGER:
					{
					setState(632);
					propertyName();
					}
					break;
				case PRIVATE_IDENTIFIER:
					{
					setState(633);
					match(PRIVATE_IDENTIFIER);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(636);
				match(OPEN_PAREN);
				setState(637);
				match(CLOSE_PAREN);
				setState(638);
				functionBody();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(639);
				match(SET);
				setState(642);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case STRING:
				case BREAK:
				case CASE:
				case CATCH:
				case CLASS:
				case CONST:
				case CONTINUE:
				case DEFAULT:
				case DELETE:
				case DO:
				case ELSE:
				case EXPORT:
				case EXTENDS:
				case FINALLY:
				case FOR:
				case FUNCTION:
				case IF:
				case IMPORT:
				case IN:
				case INSTANCEOF:
				case NEW:
				case RETURN:
				case SUPER:
				case SWITCH:
				case THIS:
				case THROW:
				case TRY:
				case TYPEOF:
				case VAR:
				case VOID:
				case WHILE:
				case AWAIT:
				case DEBUGGER:
				case ENUM:
				case WITH:
				case YIELD:
				case LET:
				case BOOLEAN:
				case NULL:
				case ASYNC:
				case OF:
				case STATIC:
				case GET:
				case SET:
				case FROM:
				case AS:
				case IDENTIFIER:
				case OPEN_BRACKET:
				case BIGINT:
				case HEX_NUMBER:
				case OCTAL_NUMBER:
				case BINARY_NUMBER:
				case FLOAT:
				case INTEGER:
					{
					setState(640);
					propertyName();
					}
					break;
				case PRIVATE_IDENTIFIER:
					{
					setState(641);
					match(PRIVATE_IDENTIFIER);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(644);
				match(OPEN_PAREN);
				setState(645);
				bindingElement();
				setState(646);
				match(CLOSE_PAREN);
				setState(647);
				functionBody();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassDeclarationContext extends ParserRuleContext {
		public TerminalNode CLASS() { return getToken(MiniJSParser.CLASS, 0); }
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public ClassBodyContext classBody() {
			return getRuleContext(ClassBodyContext.class,0);
		}
		public TerminalNode EXTENDS() { return getToken(MiniJSParser.EXTENDS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ClassDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterClassDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitClassDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitClassDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassDeclarationContext classDeclaration() throws RecognitionException {
		ClassDeclarationContext _localctx = new ClassDeclarationContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_classDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(651);
			match(CLASS);
			setState(652);
			identifier();
			setState(655);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXTENDS) {
				{
				setState(653);
				match(EXTENDS);
				setState(654);
				expression(0);
				}
			}

			setState(657);
			classBody();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassExpressionContext extends ParserRuleContext {
		public TerminalNode CLASS() { return getToken(MiniJSParser.CLASS, 0); }
		public ClassBodyContext classBody() {
			return getRuleContext(ClassBodyContext.class,0);
		}
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public TerminalNode EXTENDS() { return getToken(MiniJSParser.EXTENDS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ClassExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterClassExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitClassExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitClassExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassExpressionContext classExpression() throws RecognitionException {
		ClassExpressionContext _localctx = new ClassExpressionContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_classExpression);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(659);
			match(CLASS);
			setState(661);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 6737807255011328L) != 0)) {
				{
				setState(660);
				identifier();
				}
			}

			setState(665);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXTENDS) {
				{
				setState(663);
				match(EXTENDS);
				setState(664);
				expression(0);
				}
			}

			setState(667);
			classBody();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassBodyContext extends ParserRuleContext {
		public TerminalNode OPEN_BRACE() { return getToken(MiniJSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(MiniJSParser.CLOSE_BRACE, 0); }
		public List<ClassElementContext> classElement() {
			return getRuleContexts(ClassElementContext.class);
		}
		public ClassElementContext classElement(int i) {
			return getRuleContext(ClassElementContext.class,i);
		}
		public ClassBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterClassBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitClassBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitClassBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassBodyContext classBody() throws RecognitionException {
		ClassBodyContext _localctx = new ClassBodyContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_classBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(669);
			match(OPEN_BRACE);
			setState(673);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 9007199254740930L) != 0) || ((((_la - 65)) & ~0x3f) == 0 && ((1L << (_la - 65)) & 23327822810447873L) != 0)) {
				{
				{
				setState(670);
				classElement();
				}
				}
				setState(675);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(676);
			match(CLOSE_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassElementContext extends ParserRuleContext {
		public MethodDefinitionContext methodDefinition() {
			return getRuleContext(MethodDefinitionContext.class,0);
		}
		public TerminalNode STATIC() { return getToken(MiniJSParser.STATIC, 0); }
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public TerminalNode PRIVATE_IDENTIFIER() { return getToken(MiniJSParser.PRIVATE_IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(MiniJSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public ClassElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterClassElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitClassElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitClassElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassElementContext classElement() throws RecognitionException {
		ClassElementContext _localctx = new ClassElementContext(_ctx, getState());
		enterRule(_localctx, 104, RULE_classElement);
		int _la;
		try {
			setState(699);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,82,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(679);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,77,_ctx) ) {
				case 1:
					{
					setState(678);
					match(STATIC);
					}
					break;
				}
				setState(681);
				methodDefinition();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(683);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,78,_ctx) ) {
				case 1:
					{
					setState(682);
					match(STATIC);
					}
					break;
				}
				setState(687);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case STRING:
				case BREAK:
				case CASE:
				case CATCH:
				case CLASS:
				case CONST:
				case CONTINUE:
				case DEFAULT:
				case DELETE:
				case DO:
				case ELSE:
				case EXPORT:
				case EXTENDS:
				case FINALLY:
				case FOR:
				case FUNCTION:
				case IF:
				case IMPORT:
				case IN:
				case INSTANCEOF:
				case NEW:
				case RETURN:
				case SUPER:
				case SWITCH:
				case THIS:
				case THROW:
				case TRY:
				case TYPEOF:
				case VAR:
				case VOID:
				case WHILE:
				case AWAIT:
				case DEBUGGER:
				case ENUM:
				case WITH:
				case YIELD:
				case LET:
				case BOOLEAN:
				case NULL:
				case ASYNC:
				case OF:
				case STATIC:
				case GET:
				case SET:
				case FROM:
				case AS:
				case IDENTIFIER:
				case OPEN_BRACKET:
				case BIGINT:
				case HEX_NUMBER:
				case OCTAL_NUMBER:
				case BINARY_NUMBER:
				case FLOAT:
				case INTEGER:
					{
					setState(685);
					propertyName();
					}
					break;
				case PRIVATE_IDENTIFIER:
					{
					setState(686);
					match(PRIVATE_IDENTIFIER);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(691);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ASSIGN) {
					{
					setState(689);
					match(ASSIGN);
					setState(690);
					expression(0);
					}
				}

				setState(694);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,81,_ctx) ) {
				case 1:
					{
					setState(693);
					match(SEMI_COLON);
					}
					break;
				}
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(696);
				match(STATIC);
				setState(697);
				block();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(698);
				match(SEMI_COLON);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportStatementContext extends ParserRuleContext {
		public TerminalNode IMPORT() { return getToken(MiniJSParser.IMPORT, 0); }
		public ImportClauseContext importClause() {
			return getRuleContext(ImportClauseContext.class,0);
		}
		public TerminalNode FROM() { return getToken(MiniJSParser.FROM, 0); }
		public TerminalNode STRING() { return getToken(MiniJSParser.STRING, 0); }
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public ImportStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterImportStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitImportStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitImportStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportStatementContext importStatement() throws RecognitionException {
		ImportStatementContext _localctx = new ImportStatementContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_importStatement);
		try {
			setState(713);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,85,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(701);
				match(IMPORT);
				setState(702);
				importClause();
				setState(703);
				match(FROM);
				setState(704);
				match(STRING);
				setState(706);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,83,_ctx) ) {
				case 1:
					{
					setState(705);
					match(SEMI_COLON);
					}
					break;
				}
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(708);
				match(IMPORT);
				setState(709);
				match(STRING);
				setState(711);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,84,_ctx) ) {
				case 1:
					{
					setState(710);
					match(SEMI_COLON);
					}
					break;
				}
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportClauseContext extends ParserRuleContext {
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(MiniJSParser.COMMA, 0); }
		public NameSpaceImportContext nameSpaceImport() {
			return getRuleContext(NameSpaceImportContext.class,0);
		}
		public NamedImportsContext namedImports() {
			return getRuleContext(NamedImportsContext.class,0);
		}
		public ImportClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterImportClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitImportClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitImportClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportClauseContext importClause() throws RecognitionException {
		ImportClauseContext _localctx = new ImportClauseContext(_ctx, getState());
		enterRule(_localctx, 108, RULE_importClause);
		int _la;
		try {
			setState(725);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ASYNC:
			case OF:
			case STATIC:
			case GET:
			case SET:
			case FROM:
			case AS:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(715);
				identifier();
				setState(721);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(716);
					match(COMMA);
					setState(719);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case MULTIPLY:
						{
						setState(717);
						nameSpaceImport();
						}
						break;
					case OPEN_BRACE:
						{
						setState(718);
						namedImports();
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					}
				}

				}
				break;
			case MULTIPLY:
				enterOuterAlt(_localctx, 2);
				{
				setState(723);
				nameSpaceImport();
				}
				break;
			case OPEN_BRACE:
				enterOuterAlt(_localctx, 3);
				{
				setState(724);
				namedImports();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NameSpaceImportContext extends ParserRuleContext {
		public TerminalNode MULTIPLY() { return getToken(MiniJSParser.MULTIPLY, 0); }
		public TerminalNode AS() { return getToken(MiniJSParser.AS, 0); }
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public NameSpaceImportContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_nameSpaceImport; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterNameSpaceImport(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitNameSpaceImport(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitNameSpaceImport(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NameSpaceImportContext nameSpaceImport() throws RecognitionException {
		NameSpaceImportContext _localctx = new NameSpaceImportContext(_ctx, getState());
		enterRule(_localctx, 110, RULE_nameSpaceImport);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(727);
			match(MULTIPLY);
			setState(728);
			match(AS);
			setState(729);
			identifier();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NamedImportsContext extends ParserRuleContext {
		public TerminalNode OPEN_BRACE() { return getToken(MiniJSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(MiniJSParser.CLOSE_BRACE, 0); }
		public List<ImportSpecifierContext> importSpecifier() {
			return getRuleContexts(ImportSpecifierContext.class);
		}
		public ImportSpecifierContext importSpecifier(int i) {
			return getRuleContext(ImportSpecifierContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(MiniJSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MiniJSParser.COMMA, i);
		}
		public NamedImportsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_namedImports; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterNamedImports(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitNamedImports(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitNamedImports(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NamedImportsContext namedImports() throws RecognitionException {
		NamedImportsContext _localctx = new NamedImportsContext(_ctx, getState());
		enterRule(_localctx, 112, RULE_namedImports);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(731);
			match(OPEN_BRACE);
			setState(743);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 6737807255011328L) != 0)) {
				{
				setState(732);
				importSpecifier();
				setState(737);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,89,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(733);
						match(COMMA);
						setState(734);
						importSpecifier();
						}
						} 
					}
					setState(739);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,89,_ctx);
				}
				setState(741);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(740);
					match(COMMA);
					}
				}

				}
			}

			setState(745);
			match(CLOSE_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportSpecifierContext extends ParserRuleContext {
		public List<IdentifierContext> identifier() {
			return getRuleContexts(IdentifierContext.class);
		}
		public IdentifierContext identifier(int i) {
			return getRuleContext(IdentifierContext.class,i);
		}
		public TerminalNode AS() { return getToken(MiniJSParser.AS, 0); }
		public ImportSpecifierContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importSpecifier; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterImportSpecifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitImportSpecifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitImportSpecifier(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportSpecifierContext importSpecifier() throws RecognitionException {
		ImportSpecifierContext _localctx = new ImportSpecifierContext(_ctx, getState());
		enterRule(_localctx, 114, RULE_importSpecifier);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(747);
			identifier();
			setState(750);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==AS) {
				{
				setState(748);
				match(AS);
				setState(749);
				identifier();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExportStatementContext extends ParserRuleContext {
		public TerminalNode EXPORT() { return getToken(MiniJSParser.EXPORT, 0); }
		public TerminalNode DEFAULT() { return getToken(MiniJSParser.DEFAULT, 0); }
		public FunctionDeclarationContext functionDeclaration() {
			return getRuleContext(FunctionDeclarationContext.class,0);
		}
		public ClassDeclarationContext classDeclaration() {
			return getRuleContext(ClassDeclarationContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public VariableStatementContext variableStatement() {
			return getRuleContext(VariableStatementContext.class,0);
		}
		public TerminalNode MULTIPLY() { return getToken(MiniJSParser.MULTIPLY, 0); }
		public TerminalNode FROM() { return getToken(MiniJSParser.FROM, 0); }
		public TerminalNode STRING() { return getToken(MiniJSParser.STRING, 0); }
		public TerminalNode AS() { return getToken(MiniJSParser.AS, 0); }
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public NamedExportsContext namedExports() {
			return getRuleContext(NamedExportsContext.class,0);
		}
		public ExportStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exportStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterExportStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitExportStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitExportStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExportStatementContext exportStatement() throws RecognitionException {
		ExportStatementContext _localctx = new ExportStatementContext(_ctx, getState());
		enterRule(_localctx, 116, RULE_exportStatement);
		int _la;
		try {
			setState(788);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,100,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(752);
				match(EXPORT);
				setState(753);
				match(DEFAULT);
				setState(760);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,94,_ctx) ) {
				case 1:
					{
					setState(754);
					functionDeclaration();
					}
					break;
				case 2:
					{
					setState(755);
					classDeclaration();
					}
					break;
				case 3:
					{
					setState(756);
					expression(0);
					setState(758);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,93,_ctx) ) {
					case 1:
						{
						setState(757);
						match(SEMI_COLON);
						}
						break;
					}
					}
					break;
				}
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(762);
				match(EXPORT);
				setState(766);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case CONST:
				case VAR:
				case LET:
					{
					setState(763);
					variableStatement();
					}
					break;
				case FUNCTION:
				case ASYNC:
					{
					setState(764);
					functionDeclaration();
					}
					break;
				case CLASS:
					{
					setState(765);
					classDeclaration();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(768);
				match(EXPORT);
				setState(769);
				match(MULTIPLY);
				setState(772);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==AS) {
					{
					setState(770);
					match(AS);
					setState(771);
					identifier();
					}
				}

				setState(774);
				match(FROM);
				setState(775);
				match(STRING);
				setState(777);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,97,_ctx) ) {
				case 1:
					{
					setState(776);
					match(SEMI_COLON);
					}
					break;
				}
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(779);
				match(EXPORT);
				setState(780);
				namedExports();
				setState(783);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,98,_ctx) ) {
				case 1:
					{
					setState(781);
					match(FROM);
					setState(782);
					match(STRING);
					}
					break;
				}
				setState(786);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,99,_ctx) ) {
				case 1:
					{
					setState(785);
					match(SEMI_COLON);
					}
					break;
				}
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NamedExportsContext extends ParserRuleContext {
		public TerminalNode OPEN_BRACE() { return getToken(MiniJSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(MiniJSParser.CLOSE_BRACE, 0); }
		public List<ExportSpecifierContext> exportSpecifier() {
			return getRuleContexts(ExportSpecifierContext.class);
		}
		public ExportSpecifierContext exportSpecifier(int i) {
			return getRuleContext(ExportSpecifierContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(MiniJSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MiniJSParser.COMMA, i);
		}
		public NamedExportsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_namedExports; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterNamedExports(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitNamedExports(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitNamedExports(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NamedExportsContext namedExports() throws RecognitionException {
		NamedExportsContext _localctx = new NamedExportsContext(_ctx, getState());
		enterRule(_localctx, 118, RULE_namedExports);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(790);
			match(OPEN_BRACE);
			setState(802);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 6737807255011328L) != 0)) {
				{
				setState(791);
				exportSpecifier();
				setState(796);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,101,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(792);
						match(COMMA);
						setState(793);
						exportSpecifier();
						}
						} 
					}
					setState(798);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,101,_ctx);
				}
				setState(800);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(799);
					match(COMMA);
					}
				}

				}
			}

			setState(804);
			match(CLOSE_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExportSpecifierContext extends ParserRuleContext {
		public List<IdentifierContext> identifier() {
			return getRuleContexts(IdentifierContext.class);
		}
		public IdentifierContext identifier(int i) {
			return getRuleContext(IdentifierContext.class,i);
		}
		public TerminalNode AS() { return getToken(MiniJSParser.AS, 0); }
		public ExportSpecifierContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exportSpecifier; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterExportSpecifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitExportSpecifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitExportSpecifier(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExportSpecifierContext exportSpecifier() throws RecognitionException {
		ExportSpecifierContext _localctx = new ExportSpecifierContext(_ctx, getState());
		enterRule(_localctx, 120, RULE_exportSpecifier);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(806);
			identifier();
			setState(809);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==AS) {
				{
				setState(807);
				match(AS);
				setState(808);
				identifier();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public TerminalNode NEW() { return getToken(MiniJSParser.NEW, 0); }
		public NewCalleeContext newCallee() {
			return getRuleContext(NewCalleeContext.class,0);
		}
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode NOT() { return getToken(MiniJSParser.NOT, 0); }
		public TerminalNode BIT_NOT() { return getToken(MiniJSParser.BIT_NOT, 0); }
		public TerminalNode PLUS() { return getToken(MiniJSParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(MiniJSParser.MINUS, 0); }
		public TerminalNode INCREMENT() { return getToken(MiniJSParser.INCREMENT, 0); }
		public TerminalNode DECREMENT() { return getToken(MiniJSParser.DECREMENT, 0); }
		public TerminalNode TYPEOF() { return getToken(MiniJSParser.TYPEOF, 0); }
		public TerminalNode VOID() { return getToken(MiniJSParser.VOID, 0); }
		public TerminalNode DELETE() { return getToken(MiniJSParser.DELETE, 0); }
		public TerminalNode AWAIT() { return getToken(MiniJSParser.AWAIT, 0); }
		public TerminalNode YIELD() { return getToken(MiniJSParser.YIELD, 0); }
		public TerminalNode MULTIPLY() { return getToken(MiniJSParser.MULTIPLY, 0); }
		public ArrowFunctionContext arrowFunction() {
			return getRuleContext(ArrowFunctionContext.class,0);
		}
		public PrimaryExpressionContext primaryExpression() {
			return getRuleContext(PrimaryExpressionContext.class,0);
		}
		public TerminalNode EXPONENTIATION() { return getToken(MiniJSParser.EXPONENTIATION, 0); }
		public TerminalNode DIVIDE() { return getToken(MiniJSParser.DIVIDE, 0); }
		public TerminalNode MOD() { return getToken(MiniJSParser.MOD, 0); }
		public TerminalNode SHL() { return getToken(MiniJSParser.SHL, 0); }
		public TerminalNode SHR() { return getToken(MiniJSParser.SHR, 0); }
		public TerminalNode USHR() { return getToken(MiniJSParser.USHR, 0); }
		public TerminalNode LT() { return getToken(MiniJSParser.LT, 0); }
		public TerminalNode GT() { return getToken(MiniJSParser.GT, 0); }
		public TerminalNode LE() { return getToken(MiniJSParser.LE, 0); }
		public TerminalNode GE() { return getToken(MiniJSParser.GE, 0); }
		public TerminalNode INSTANCEOF() { return getToken(MiniJSParser.INSTANCEOF, 0); }
		public TerminalNode IN() { return getToken(MiniJSParser.IN, 0); }
		public TerminalNode EQUALS() { return getToken(MiniJSParser.EQUALS, 0); }
		public TerminalNode NOT_EQUALS() { return getToken(MiniJSParser.NOT_EQUALS, 0); }
		public TerminalNode STRICT_EQUALS() { return getToken(MiniJSParser.STRICT_EQUALS, 0); }
		public TerminalNode STRICT_NOT_EQUALS() { return getToken(MiniJSParser.STRICT_NOT_EQUALS, 0); }
		public TerminalNode BIT_AND() { return getToken(MiniJSParser.BIT_AND, 0); }
		public TerminalNode BIT_XOR() { return getToken(MiniJSParser.BIT_XOR, 0); }
		public TerminalNode BIT_OR() { return getToken(MiniJSParser.BIT_OR, 0); }
		public TerminalNode AND() { return getToken(MiniJSParser.AND, 0); }
		public TerminalNode OR() { return getToken(MiniJSParser.OR, 0); }
		public TerminalNode NULLISH_COALESCING() { return getToken(MiniJSParser.NULLISH_COALESCING, 0); }
		public TerminalNode QUESTION() { return getToken(MiniJSParser.QUESTION, 0); }
		public TerminalNode COLON() { return getToken(MiniJSParser.COLON, 0); }
		public AssignmentOperatorContext assignmentOperator() {
			return getRuleContext(AssignmentOperatorContext.class,0);
		}
		public TerminalNode DOT() { return getToken(MiniJSParser.DOT, 0); }
		public MemberNameContext memberName() {
			return getRuleContext(MemberNameContext.class,0);
		}
		public TerminalNode OPTIONAL_CHAINING() { return getToken(MiniJSParser.OPTIONAL_CHAINING, 0); }
		public TerminalNode OPEN_BRACKET() { return getToken(MiniJSParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(MiniJSParser.CLOSE_BRACKET, 0); }
		public TemplateLiteralContext templateLiteral() {
			return getRuleContext(TemplateLiteralContext.class,0);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 122;
		enterRecursionRule(_localctx, 122, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(828);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,108,_ctx) ) {
			case 1:
				{
				setState(812);
				match(NEW);
				setState(813);
				newCallee(0);
				setState(815);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,105,_ctx) ) {
				case 1:
					{
					setState(814);
					arguments();
					}
					break;
				}
				}
				break;
			case 2:
				{
				setState(817);
				_la = _input.LA(1);
				if ( !(((((_la - 13)) & ~0x3f) == 0 && ((1L << (_la - 13)) & 5047418078479515649L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(818);
				expression(17);
				}
				break;
			case 3:
				{
				setState(819);
				match(YIELD);
				setState(821);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,106,_ctx) ) {
				case 1:
					{
					setState(820);
					match(MULTIPLY);
					}
					break;
				}
				setState(824);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,107,_ctx) ) {
				case 1:
					{
					setState(823);
					expression(0);
					}
					break;
				}
				}
				break;
			case 4:
				{
				setState(826);
				arrowFunction();
				}
				break;
			case 5:
				{
				setState(827);
				primaryExpression();
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(901);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,110,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(899);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,109,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(830);
						if (!(precpred(_ctx, 16))) throw new FailedPredicateException(this, "precpred(_ctx, 16)");
						setState(831);
						match(EXPONENTIATION);
						setState(832);
						expression(16);
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(833);
						if (!(precpred(_ctx, 15))) throw new FailedPredicateException(this, "precpred(_ctx, 15)");
						setState(834);
						_la = _input.LA(1);
						if ( !(((((_la - 65)) & ~0x3f) == 0 && ((1L << (_la - 65)) & 7L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(835);
						expression(16);
						}
						break;
					case 3:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(836);
						if (!(precpred(_ctx, 14))) throw new FailedPredicateException(this, "precpred(_ctx, 14)");
						setState(837);
						_la = _input.LA(1);
						if ( !(_la==PLUS || _la==MINUS) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(838);
						expression(15);
						}
						break;
					case 4:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(839);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(840);
						_la = _input.LA(1);
						if ( !(((((_la - 76)) & ~0x3f) == 0 && ((1L << (_la - 76)) & 7L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(841);
						expression(14);
						}
						break;
					case 5:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(842);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(843);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 8646911284576518144L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(844);
						expression(13);
						}
						break;
					case 6:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(845);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(846);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 486388759756013568L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(847);
						expression(12);
						}
						break;
					case 7:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(848);
						if (!(precpred(_ctx, 10))) throw new FailedPredicateException(this, "precpred(_ctx, 10)");
						setState(849);
						match(BIT_AND);
						setState(850);
						expression(11);
						}
						break;
					case 8:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(851);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(852);
						match(BIT_XOR);
						setState(853);
						expression(10);
						}
						break;
					case 9:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(854);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(855);
						match(BIT_OR);
						setState(856);
						expression(9);
						}
						break;
					case 10:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(857);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(858);
						match(AND);
						setState(859);
						expression(8);
						}
						break;
					case 11:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(860);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(861);
						_la = _input.LA(1);
						if ( !(_la==OR || _la==NULLISH_COALESCING) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(862);
						expression(7);
						}
						break;
					case 12:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(863);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(864);
						match(QUESTION);
						setState(865);
						expression(0);
						setState(866);
						match(COLON);
						setState(867);
						expression(5);
						}
						break;
					case 13:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(869);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(870);
						assignmentOperator();
						setState(871);
						expression(4);
						}
						break;
					case 14:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(873);
						if (!(precpred(_ctx, 26))) throw new FailedPredicateException(this, "precpred(_ctx, 26)");
						setState(874);
						match(DOT);
						setState(875);
						memberName();
						}
						break;
					case 15:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(876);
						if (!(precpred(_ctx, 25))) throw new FailedPredicateException(this, "precpred(_ctx, 25)");
						setState(877);
						match(OPTIONAL_CHAINING);
						setState(878);
						memberName();
						}
						break;
					case 16:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(879);
						if (!(precpred(_ctx, 24))) throw new FailedPredicateException(this, "precpred(_ctx, 24)");
						setState(880);
						match(OPTIONAL_CHAINING);
						setState(881);
						match(OPEN_BRACKET);
						setState(882);
						expression(0);
						setState(883);
						match(CLOSE_BRACKET);
						}
						break;
					case 17:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(885);
						if (!(precpred(_ctx, 23))) throw new FailedPredicateException(this, "precpred(_ctx, 23)");
						setState(886);
						match(OPEN_BRACKET);
						setState(887);
						expression(0);
						setState(888);
						match(CLOSE_BRACKET);
						}
						break;
					case 18:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(890);
						if (!(precpred(_ctx, 22))) throw new FailedPredicateException(this, "precpred(_ctx, 22)");
						setState(891);
						templateLiteral();
						}
						break;
					case 19:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(892);
						if (!(precpred(_ctx, 20))) throw new FailedPredicateException(this, "precpred(_ctx, 20)");
						setState(893);
						match(OPTIONAL_CHAINING);
						setState(894);
						arguments();
						}
						break;
					case 20:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(895);
						if (!(precpred(_ctx, 19))) throw new FailedPredicateException(this, "precpred(_ctx, 19)");
						setState(896);
						arguments();
						}
						break;
					case 21:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(897);
						if (!(precpred(_ctx, 18))) throw new FailedPredicateException(this, "precpred(_ctx, 18)");
						setState(898);
						_la = _input.LA(1);
						if ( !(_la==INCREMENT || _la==DECREMENT) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						}
						break;
					}
					} 
				}
				setState(903);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,110,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NewCalleeContext extends ParserRuleContext {
		public TerminalNode NEW() { return getToken(MiniJSParser.NEW, 0); }
		public NewCalleeContext newCallee() {
			return getRuleContext(NewCalleeContext.class,0);
		}
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public PrimaryExpressionContext primaryExpression() {
			return getRuleContext(PrimaryExpressionContext.class,0);
		}
		public TerminalNode DOT() { return getToken(MiniJSParser.DOT, 0); }
		public MemberNameContext memberName() {
			return getRuleContext(MemberNameContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(MiniJSParser.OPEN_BRACKET, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(MiniJSParser.CLOSE_BRACKET, 0); }
		public NewCalleeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_newCallee; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterNewCallee(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitNewCallee(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitNewCallee(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NewCalleeContext newCallee() throws RecognitionException {
		return newCallee(0);
	}

	private NewCalleeContext newCallee(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		NewCalleeContext _localctx = new NewCalleeContext(_ctx, _parentState);
		NewCalleeContext _prevctx = _localctx;
		int _startState = 124;
		enterRecursionRule(_localctx, 124, RULE_newCallee, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(911);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NEW:
				{
				setState(905);
				match(NEW);
				setState(906);
				newCallee(0);
				setState(908);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,111,_ctx) ) {
				case 1:
					{
					setState(907);
					arguments();
					}
					break;
				}
				}
				break;
			case STRING:
			case CLASS:
			case FUNCTION:
			case SUPER:
			case THIS:
			case BOOLEAN:
			case NULL:
			case ASYNC:
			case OF:
			case STATIC:
			case GET:
			case SET:
			case FROM:
			case AS:
			case IDENTIFIER:
			case OPEN_PAREN:
			case OPEN_BRACKET:
			case OPEN_BRACE:
			case BIGINT:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
			case REGEX:
			case TEMPLATE_START:
				{
				setState(910);
				primaryExpression();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(923);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,114,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(921);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,113,_ctx) ) {
					case 1:
						{
						_localctx = new NewCalleeContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_newCallee);
						setState(913);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(914);
						match(DOT);
						setState(915);
						memberName();
						}
						break;
					case 2:
						{
						_localctx = new NewCalleeContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_newCallee);
						setState(916);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(917);
						match(OPEN_BRACKET);
						setState(918);
						expression(0);
						setState(919);
						match(CLOSE_BRACKET);
						}
						break;
					}
					} 
				}
				setState(925);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,114,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MemberNameContext extends ParserRuleContext {
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public TerminalNode PRIVATE_IDENTIFIER() { return getToken(MiniJSParser.PRIVATE_IDENTIFIER, 0); }
		public TerminalNode BREAK() { return getToken(MiniJSParser.BREAK, 0); }
		public TerminalNode CASE() { return getToken(MiniJSParser.CASE, 0); }
		public TerminalNode CATCH() { return getToken(MiniJSParser.CATCH, 0); }
		public TerminalNode CLASS() { return getToken(MiniJSParser.CLASS, 0); }
		public TerminalNode CONST() { return getToken(MiniJSParser.CONST, 0); }
		public TerminalNode CONTINUE() { return getToken(MiniJSParser.CONTINUE, 0); }
		public TerminalNode DEFAULT() { return getToken(MiniJSParser.DEFAULT, 0); }
		public TerminalNode DELETE() { return getToken(MiniJSParser.DELETE, 0); }
		public TerminalNode DO() { return getToken(MiniJSParser.DO, 0); }
		public TerminalNode ELSE() { return getToken(MiniJSParser.ELSE, 0); }
		public TerminalNode EXPORT() { return getToken(MiniJSParser.EXPORT, 0); }
		public TerminalNode EXTENDS() { return getToken(MiniJSParser.EXTENDS, 0); }
		public TerminalNode FINALLY() { return getToken(MiniJSParser.FINALLY, 0); }
		public TerminalNode FOR() { return getToken(MiniJSParser.FOR, 0); }
		public TerminalNode FUNCTION() { return getToken(MiniJSParser.FUNCTION, 0); }
		public TerminalNode IF() { return getToken(MiniJSParser.IF, 0); }
		public TerminalNode IMPORT() { return getToken(MiniJSParser.IMPORT, 0); }
		public TerminalNode IN() { return getToken(MiniJSParser.IN, 0); }
		public TerminalNode INSTANCEOF() { return getToken(MiniJSParser.INSTANCEOF, 0); }
		public TerminalNode NEW() { return getToken(MiniJSParser.NEW, 0); }
		public TerminalNode RETURN() { return getToken(MiniJSParser.RETURN, 0); }
		public TerminalNode SUPER() { return getToken(MiniJSParser.SUPER, 0); }
		public TerminalNode SWITCH() { return getToken(MiniJSParser.SWITCH, 0); }
		public TerminalNode THIS() { return getToken(MiniJSParser.THIS, 0); }
		public TerminalNode THROW() { return getToken(MiniJSParser.THROW, 0); }
		public TerminalNode TRY() { return getToken(MiniJSParser.TRY, 0); }
		public TerminalNode TYPEOF() { return getToken(MiniJSParser.TYPEOF, 0); }
		public TerminalNode VAR() { return getToken(MiniJSParser.VAR, 0); }
		public TerminalNode VOID() { return getToken(MiniJSParser.VOID, 0); }
		public TerminalNode WHILE() { return getToken(MiniJSParser.WHILE, 0); }
		public TerminalNode AWAIT() { return getToken(MiniJSParser.AWAIT, 0); }
		public TerminalNode DEBUGGER() { return getToken(MiniJSParser.DEBUGGER, 0); }
		public TerminalNode ENUM() { return getToken(MiniJSParser.ENUM, 0); }
		public TerminalNode WITH() { return getToken(MiniJSParser.WITH, 0); }
		public TerminalNode YIELD() { return getToken(MiniJSParser.YIELD, 0); }
		public TerminalNode LET() { return getToken(MiniJSParser.LET, 0); }
		public TerminalNode BOOLEAN() { return getToken(MiniJSParser.BOOLEAN, 0); }
		public TerminalNode NULL() { return getToken(MiniJSParser.NULL, 0); }
		public MemberNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_memberName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterMemberName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitMemberName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitMemberName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MemberNameContext memberName() throws RecognitionException {
		MemberNameContext _localctx = new MemberNameContext(_ctx, getState());
		enterRule(_localctx, 126, RULE_memberName);
		try {
			setState(966);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ASYNC:
			case OF:
			case STATIC:
			case GET:
			case SET:
			case FROM:
			case AS:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(926);
				identifier();
				}
				break;
			case PRIVATE_IDENTIFIER:
				enterOuterAlt(_localctx, 2);
				{
				setState(927);
				match(PRIVATE_IDENTIFIER);
				}
				break;
			case BREAK:
				enterOuterAlt(_localctx, 3);
				{
				setState(928);
				match(BREAK);
				}
				break;
			case CASE:
				enterOuterAlt(_localctx, 4);
				{
				setState(929);
				match(CASE);
				}
				break;
			case CATCH:
				enterOuterAlt(_localctx, 5);
				{
				setState(930);
				match(CATCH);
				}
				break;
			case CLASS:
				enterOuterAlt(_localctx, 6);
				{
				setState(931);
				match(CLASS);
				}
				break;
			case CONST:
				enterOuterAlt(_localctx, 7);
				{
				setState(932);
				match(CONST);
				}
				break;
			case CONTINUE:
				enterOuterAlt(_localctx, 8);
				{
				setState(933);
				match(CONTINUE);
				}
				break;
			case DEFAULT:
				enterOuterAlt(_localctx, 9);
				{
				setState(934);
				match(DEFAULT);
				}
				break;
			case DELETE:
				enterOuterAlt(_localctx, 10);
				{
				setState(935);
				match(DELETE);
				}
				break;
			case DO:
				enterOuterAlt(_localctx, 11);
				{
				setState(936);
				match(DO);
				}
				break;
			case ELSE:
				enterOuterAlt(_localctx, 12);
				{
				setState(937);
				match(ELSE);
				}
				break;
			case EXPORT:
				enterOuterAlt(_localctx, 13);
				{
				setState(938);
				match(EXPORT);
				}
				break;
			case EXTENDS:
				enterOuterAlt(_localctx, 14);
				{
				setState(939);
				match(EXTENDS);
				}
				break;
			case FINALLY:
				enterOuterAlt(_localctx, 15);
				{
				setState(940);
				match(FINALLY);
				}
				break;
			case FOR:
				enterOuterAlt(_localctx, 16);
				{
				setState(941);
				match(FOR);
				}
				break;
			case FUNCTION:
				enterOuterAlt(_localctx, 17);
				{
				setState(942);
				match(FUNCTION);
				}
				break;
			case IF:
				enterOuterAlt(_localctx, 18);
				{
				setState(943);
				match(IF);
				}
				break;
			case IMPORT:
				enterOuterAlt(_localctx, 19);
				{
				setState(944);
				match(IMPORT);
				}
				break;
			case IN:
				enterOuterAlt(_localctx, 20);
				{
				setState(945);
				match(IN);
				}
				break;
			case INSTANCEOF:
				enterOuterAlt(_localctx, 21);
				{
				setState(946);
				match(INSTANCEOF);
				}
				break;
			case NEW:
				enterOuterAlt(_localctx, 22);
				{
				setState(947);
				match(NEW);
				}
				break;
			case RETURN:
				enterOuterAlt(_localctx, 23);
				{
				setState(948);
				match(RETURN);
				}
				break;
			case SUPER:
				enterOuterAlt(_localctx, 24);
				{
				setState(949);
				match(SUPER);
				}
				break;
			case SWITCH:
				enterOuterAlt(_localctx, 25);
				{
				setState(950);
				match(SWITCH);
				}
				break;
			case THIS:
				enterOuterAlt(_localctx, 26);
				{
				setState(951);
				match(THIS);
				}
				break;
			case THROW:
				enterOuterAlt(_localctx, 27);
				{
				setState(952);
				match(THROW);
				}
				break;
			case TRY:
				enterOuterAlt(_localctx, 28);
				{
				setState(953);
				match(TRY);
				}
				break;
			case TYPEOF:
				enterOuterAlt(_localctx, 29);
				{
				setState(954);
				match(TYPEOF);
				}
				break;
			case VAR:
				enterOuterAlt(_localctx, 30);
				{
				setState(955);
				match(VAR);
				}
				break;
			case VOID:
				enterOuterAlt(_localctx, 31);
				{
				setState(956);
				match(VOID);
				}
				break;
			case WHILE:
				enterOuterAlt(_localctx, 32);
				{
				setState(957);
				match(WHILE);
				}
				break;
			case AWAIT:
				enterOuterAlt(_localctx, 33);
				{
				setState(958);
				match(AWAIT);
				}
				break;
			case DEBUGGER:
				enterOuterAlt(_localctx, 34);
				{
				setState(959);
				match(DEBUGGER);
				}
				break;
			case ENUM:
				enterOuterAlt(_localctx, 35);
				{
				setState(960);
				match(ENUM);
				}
				break;
			case WITH:
				enterOuterAlt(_localctx, 36);
				{
				setState(961);
				match(WITH);
				}
				break;
			case YIELD:
				enterOuterAlt(_localctx, 37);
				{
				setState(962);
				match(YIELD);
				}
				break;
			case LET:
				enterOuterAlt(_localctx, 38);
				{
				setState(963);
				match(LET);
				}
				break;
			case BOOLEAN:
				enterOuterAlt(_localctx, 39);
				{
				setState(964);
				match(BOOLEAN);
				}
				break;
			case NULL:
				enterOuterAlt(_localctx, 40);
				{
				setState(965);
				match(NULL);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrimaryExpressionContext extends ParserRuleContext {
		public TerminalNode THIS() { return getToken(MiniJSParser.THIS, 0); }
		public TerminalNode SUPER() { return getToken(MiniJSParser.SUPER, 0); }
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public LiteralContext literal() {
			return getRuleContext(LiteralContext.class,0);
		}
		public TemplateLiteralContext templateLiteral() {
			return getRuleContext(TemplateLiteralContext.class,0);
		}
		public ArrayLiteralContext arrayLiteral() {
			return getRuleContext(ArrayLiteralContext.class,0);
		}
		public ObjectLiteralContext objectLiteral() {
			return getRuleContext(ObjectLiteralContext.class,0);
		}
		public FunctionExpressionContext functionExpression() {
			return getRuleContext(FunctionExpressionContext.class,0);
		}
		public ClassExpressionContext classExpression() {
			return getRuleContext(ClassExpressionContext.class,0);
		}
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public List<TerminalNode> COMMA() { return getTokens(MiniJSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MiniJSParser.COMMA, i);
		}
		public PrimaryExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primaryExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterPrimaryExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitPrimaryExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitPrimaryExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrimaryExpressionContext primaryExpression() throws RecognitionException {
		PrimaryExpressionContext _localctx = new PrimaryExpressionContext(_ctx, getState());
		enterRule(_localctx, 128, RULE_primaryExpression);
		int _la;
		try {
			setState(988);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,117,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(968);
				match(THIS);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(969);
				match(SUPER);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(970);
				identifier();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(971);
				literal();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(972);
				templateLiteral();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(973);
				arrayLiteral();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(974);
				objectLiteral();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(975);
				functionExpression();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(976);
				classExpression();
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(977);
				match(OPEN_PAREN);
				setState(978);
				expression(0);
				setState(983);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(979);
					match(COMMA);
					setState(980);
					expression(0);
					}
					}
					setState(985);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(986);
				match(CLOSE_PAREN);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentsContext extends ParserRuleContext {
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public List<ArgumentContext> argument() {
			return getRuleContexts(ArgumentContext.class);
		}
		public ArgumentContext argument(int i) {
			return getRuleContext(ArgumentContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(MiniJSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MiniJSParser.COMMA, i);
		}
		public ArgumentsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arguments; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterArguments(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitArguments(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitArguments(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentsContext arguments() throws RecognitionException {
		ArgumentsContext _localctx = new ArgumentsContext(_ctx, getState());
		enterRule(_localctx, 130, RULE_arguments);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(990);
			match(OPEN_PAREN);
			setState(1002);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -9144562251010661886L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 1776045891170339009L) != 0)) {
				{
				setState(991);
				argument();
				setState(996);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,118,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(992);
						match(COMMA);
						setState(993);
						argument();
						}
						} 
					}
					setState(998);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,118,_ctx);
				}
				setState(1000);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(999);
					match(COMMA);
					}
				}

				}
			}

			setState(1004);
			match(CLOSE_PAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentContext extends ParserRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode ELLIPSIS() { return getToken(MiniJSParser.ELLIPSIS, 0); }
		public ArgumentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argument; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterArgument(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitArgument(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitArgument(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentContext argument() throws RecognitionException {
		ArgumentContext _localctx = new ArgumentContext(_ctx, getState());
		enterRule(_localctx, 132, RULE_argument);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1007);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELLIPSIS) {
				{
				setState(1006);
				match(ELLIPSIS);
				}
			}

			setState(1009);
			expression(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentOperatorContext extends ParserRuleContext {
		public TerminalNode ASSIGN() { return getToken(MiniJSParser.ASSIGN, 0); }
		public TerminalNode PLUS_ASSIGN() { return getToken(MiniJSParser.PLUS_ASSIGN, 0); }
		public TerminalNode MINUS_ASSIGN() { return getToken(MiniJSParser.MINUS_ASSIGN, 0); }
		public TerminalNode MULTIPLY_ASSIGN() { return getToken(MiniJSParser.MULTIPLY_ASSIGN, 0); }
		public TerminalNode DIVIDE_ASSIGN() { return getToken(MiniJSParser.DIVIDE_ASSIGN, 0); }
		public TerminalNode MOD_ASSIGN() { return getToken(MiniJSParser.MOD_ASSIGN, 0); }
		public TerminalNode EXPONENTIATION_ASSIGN() { return getToken(MiniJSParser.EXPONENTIATION_ASSIGN, 0); }
		public TerminalNode SHL_ASSIGN() { return getToken(MiniJSParser.SHL_ASSIGN, 0); }
		public TerminalNode SHR_ASSIGN() { return getToken(MiniJSParser.SHR_ASSIGN, 0); }
		public TerminalNode USHR_ASSIGN() { return getToken(MiniJSParser.USHR_ASSIGN, 0); }
		public TerminalNode BIT_AND_ASSIGN() { return getToken(MiniJSParser.BIT_AND_ASSIGN, 0); }
		public TerminalNode BIT_OR_ASSIGN() { return getToken(MiniJSParser.BIT_OR_ASSIGN, 0); }
		public TerminalNode BIT_XOR_ASSIGN() { return getToken(MiniJSParser.BIT_XOR_ASSIGN, 0); }
		public TerminalNode AND_ASSIGN() { return getToken(MiniJSParser.AND_ASSIGN, 0); }
		public TerminalNode OR_ASSIGN() { return getToken(MiniJSParser.OR_ASSIGN, 0); }
		public TerminalNode NULLISH_ASSIGN() { return getToken(MiniJSParser.NULLISH_ASSIGN, 0); }
		public AssignmentOperatorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignmentOperator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterAssignmentOperator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitAssignmentOperator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitAssignmentOperator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentOperatorContext assignmentOperator() throws RecognitionException {
		AssignmentOperatorContext _localctx = new AssignmentOperatorContext(_ctx, getState());
		enterRule(_localctx, 134, RULE_assignmentOperator);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1011);
			_la = _input.LA(1);
			if ( !(((((_la - 53)) & ~0x3f) == 0 && ((1L << (_la - 53)) & 6596734222337L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 5:
			return expressionStatement_sempred((ExpressionStatementContext)_localctx, predIndex);
		case 6:
			return eos_sempred((EosContext)_localctx, predIndex);
		case 61:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		case 62:
			return newCallee_sempred((NewCalleeContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expressionStatement_sempred(ExpressionStatementContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return _input.LA(1) != OPEN_BRACE && _input.LA(1) != FUNCTION && _input.LA(1) != CLASS;
		}
		return true;
	}
	private boolean eos_sempred(EosContext _localctx, int predIndex) {
		switch (predIndex) {
		case 1:
			return  _input.LA(1) == CLOSE_BRACE ;
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 2:
			return precpred(_ctx, 16);
		case 3:
			return precpred(_ctx, 15);
		case 4:
			return precpred(_ctx, 14);
		case 5:
			return precpred(_ctx, 13);
		case 6:
			return precpred(_ctx, 12);
		case 7:
			return precpred(_ctx, 11);
		case 8:
			return precpred(_ctx, 10);
		case 9:
			return precpred(_ctx, 9);
		case 10:
			return precpred(_ctx, 8);
		case 11:
			return precpred(_ctx, 7);
		case 12:
			return precpred(_ctx, 6);
		case 13:
			return precpred(_ctx, 5);
		case 14:
			return precpred(_ctx, 4);
		case 15:
			return precpred(_ctx, 26);
		case 16:
			return precpred(_ctx, 25);
		case 17:
			return precpred(_ctx, 24);
		case 18:
			return precpred(_ctx, 23);
		case 19:
			return precpred(_ctx, 22);
		case 20:
			return precpred(_ctx, 20);
		case 21:
			return precpred(_ctx, 19);
		case 22:
			return precpred(_ctx, 18);
		}
		return true;
	}
	private boolean newCallee_sempred(NewCalleeContext _localctx, int predIndex) {
		switch (predIndex) {
		case 23:
			return precpred(_ctx, 4);
		case 24:
			return precpred(_ctx, 3);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0085\u03f6\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007"+
		"\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007"+
		"\u0012\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007"+
		"\u0015\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007"+
		"\u0018\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007"+
		"\u001b\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007"+
		"\u001e\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007"+
		"\"\u0002#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007"+
		"\'\u0002(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007"+
		",\u0002-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u0007"+
		"1\u00022\u00072\u00023\u00073\u00024\u00074\u00025\u00075\u00026\u0007"+
		"6\u00027\u00077\u00028\u00078\u00029\u00079\u0002:\u0007:\u0002;\u0007"+
		";\u0002<\u0007<\u0002=\u0007=\u0002>\u0007>\u0002?\u0007?\u0002@\u0007"+
		"@\u0002A\u0007A\u0002B\u0007B\u0002C\u0007C\u0001\u0000\u0005\u0000\u008a"+
		"\b\u0000\n\u0000\f\u0000\u008d\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001"+
		"\u0001\u0001\u0005\u0001\u0093\b\u0001\n\u0001\f\u0001\u0096\t\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0003\u0002\u00ac\b\u0002\u0001\u0003\u0001\u0003\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006\u00bb"+
		"\b\u0006\u0001\u0007\u0001\u0007\u0003\u0007\u00bf\b\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0003\t\u00c9"+
		"\b\t\u0001\t\u0001\t\u0001\n\u0001\n\u0003\n\u00cf\b\n\u0001\n\u0001\n"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0003\f\u00dd\b\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\u000e\u0001\u000e\u0005\u000e\u00e7\b\u000e\n\u000e\f"+
		"\u000e\u00ea\t\u000e\u0001\u000e\u0001\u000e\u0005\u000e\u00ee\b\u000e"+
		"\n\u000e\f\u000e\u00f1\t\u000e\u0003\u000e\u00f3\b\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0005\u000f\u00fb"+
		"\b\u000f\n\u000f\f\u000f\u00fe\t\u000f\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0005\u0010\u0103\b\u0010\n\u0010\f\u0010\u0106\t\u0010\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0003"+
		"\u0011\u010f\b\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0003"+
		"\u0011\u011b\b\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u011f\b\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u013d\b\u0011"+
		"\u0001\u0012\u0001\u0012\u0003\u0012\u0141\b\u0012\u0001\u0012\u0003\u0012"+
		"\u0144\b\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0003\u0013\u0149\b"+
		"\u0013\u0001\u0013\u0003\u0013\u014c\b\u0013\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0014\u0003\u0014\u0152\b\u0014\u0001\u0014\u0003\u0014\u0155"+
		"\b\u0014\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u015b"+
		"\b\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u015f\b\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0017\u0001\u0017"+
		"\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018"+
		"\u0005\u0018\u016e\b\u0018\n\u0018\f\u0018\u0171\t\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0019\u0001\u0019\u0003\u0019\u0177\b\u0019\u0001\u0019\u0005"+
		"\u0019\u017a\b\u0019\n\u0019\f\u0019\u017d\t\u0019\u0001\u0019\u0003\u0019"+
		"\u0180\b\u0019\u0001\u0019\u0001\u0019\u0001\u001a\u0003\u001a\u0185\b"+
		"\u001a\u0001\u001a\u0001\u001a\u0001\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0005\u001b\u018d\b\u001b\n\u001b\f\u001b\u0190\t\u001b\u0001\u001b"+
		"\u0003\u001b\u0193\b\u001b\u0003\u001b\u0195\b\u001b\u0001\u001b\u0001"+
		"\u001b\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0003\u001c\u01a1\b\u001c\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0003\u001d\u01b2\b\u001d\u0001\u001e\u0001\u001e\u0001"+
		"\u001f\u0001\u001f\u0003\u001f\u01b8\b\u001f\u0001\u001f\u0005\u001f\u01bb"+
		"\b\u001f\n\u001f\f\u001f\u01be\t\u001f\u0001\u001f\u0001\u001f\u0003\u001f"+
		"\u01c2\b\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f"+
		"\u0001\u001f\u0005\u001f\u01ca\b\u001f\n\u001f\f\u001f\u01cd\t\u001f\u0001"+
		"\u001f\u0001\u001f\u0003\u001f\u01d1\b\u001f\u0003\u001f\u01d3\b\u001f"+
		"\u0003\u001f\u01d5\b\u001f\u0001\u001f\u0003\u001f\u01d8\b\u001f\u0001"+
		" \u0001 \u0001 \u0003 \u01dd\b \u0001!\u0001!\u0001!\u0001!\u0001!\u0001"+
		"!\u0001!\u0003!\u01e6\b!\u0003!\u01e8\b!\u0001\"\u0001\"\u0001\"\u0001"+
		"#\u0001#\u0001#\u0001#\u0005#\u01f1\b#\n#\f#\u01f4\t#\u0001#\u0001#\u0001"+
		"#\u0001#\u0001#\u0001#\u0005#\u01fc\b#\n#\f#\u01ff\t#\u0001#\u0001#\u0003"+
		"#\u0203\b#\u0001$\u0001$\u0001$\u0003$\u0208\b$\u0001$\u0001$\u0001$\u0001"+
		"$\u0003$\u020e\b$\u0001%\u0001%\u0003%\u0212\b%\u0001%\u0001%\u0001%\u0001"+
		"&\u0001&\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001"+
		"\'\u0001\'\u0001\'\u0005\'\u0223\b\'\n\'\f\'\u0226\t\'\u0001\'\u0001\'"+
		"\u0001\'\u0003\'\u022b\b\'\u0001\'\u0001\'\u0003\'\u022f\b\'\u0001(\u0001"+
		"(\u0001(\u0003(\u0234\b(\u0001)\u0001)\u0003)\u0238\b)\u0001*\u0001*\u0001"+
		"*\u0001+\u0001+\u0005+\u023f\b+\n+\f+\u0242\t+\u0001+\u0001+\u0001,\u0003"+
		",\u0247\b,\u0001,\u0001,\u0003,\u024b\b,\u0001,\u0001,\u0001,\u0001,\u0001"+
		"-\u0003-\u0252\b-\u0001-\u0001-\u0003-\u0256\b-\u0001-\u0003-\u0259\b"+
		"-\u0001-\u0001-\u0001-\u0001.\u0003.\u025f\b.\u0001.\u0001.\u0001.\u0001"+
		".\u0003.\u0265\b.\u0001/\u0001/\u0003/\u0269\b/\u00010\u00030\u026c\b"+
		"0\u00010\u00030\u026f\b0\u00010\u00010\u00030\u0273\b0\u00010\u00010\u0001"+
		"0\u00010\u00010\u00010\u00030\u027b\b0\u00010\u00010\u00010\u00010\u0001"+
		"0\u00010\u00030\u0283\b0\u00010\u00010\u00010\u00010\u00010\u00030\u028a"+
		"\b0\u00011\u00011\u00011\u00011\u00031\u0290\b1\u00011\u00011\u00012\u0001"+
		"2\u00032\u0296\b2\u00012\u00012\u00032\u029a\b2\u00012\u00012\u00013\u0001"+
		"3\u00053\u02a0\b3\n3\f3\u02a3\t3\u00013\u00013\u00014\u00034\u02a8\b4"+
		"\u00014\u00014\u00034\u02ac\b4\u00014\u00014\u00034\u02b0\b4\u00014\u0001"+
		"4\u00034\u02b4\b4\u00014\u00034\u02b7\b4\u00014\u00014\u00014\u00034\u02bc"+
		"\b4\u00015\u00015\u00015\u00015\u00015\u00035\u02c3\b5\u00015\u00015\u0001"+
		"5\u00035\u02c8\b5\u00035\u02ca\b5\u00016\u00016\u00016\u00016\u00036\u02d0"+
		"\b6\u00036\u02d2\b6\u00016\u00016\u00036\u02d6\b6\u00017\u00017\u0001"+
		"7\u00017\u00018\u00018\u00018\u00018\u00058\u02e0\b8\n8\f8\u02e3\t8\u0001"+
		"8\u00038\u02e6\b8\u00038\u02e8\b8\u00018\u00018\u00019\u00019\u00019\u0003"+
		"9\u02ef\b9\u0001:\u0001:\u0001:\u0001:\u0001:\u0001:\u0003:\u02f7\b:\u0003"+
		":\u02f9\b:\u0001:\u0001:\u0001:\u0001:\u0003:\u02ff\b:\u0001:\u0001:\u0001"+
		":\u0001:\u0003:\u0305\b:\u0001:\u0001:\u0001:\u0003:\u030a\b:\u0001:\u0001"+
		":\u0001:\u0001:\u0003:\u0310\b:\u0001:\u0003:\u0313\b:\u0003:\u0315\b"+
		":\u0001;\u0001;\u0001;\u0001;\u0005;\u031b\b;\n;\f;\u031e\t;\u0001;\u0003"+
		";\u0321\b;\u0003;\u0323\b;\u0001;\u0001;\u0001<\u0001<\u0001<\u0003<\u032a"+
		"\b<\u0001=\u0001=\u0001=\u0001=\u0003=\u0330\b=\u0001=\u0001=\u0001=\u0001"+
		"=\u0003=\u0336\b=\u0001=\u0003=\u0339\b=\u0001=\u0001=\u0003=\u033d\b"+
		"=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001"+
		"=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001"+
		"=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001"+
		"=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001"+
		"=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001"+
		"=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001"+
		"=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0005"+
		"=\u0384\b=\n=\f=\u0387\t=\u0001>\u0001>\u0001>\u0001>\u0003>\u038d\b>"+
		"\u0001>\u0003>\u0390\b>\u0001>\u0001>\u0001>\u0001>\u0001>\u0001>\u0001"+
		">\u0001>\u0005>\u039a\b>\n>\f>\u039d\t>\u0001?\u0001?\u0001?\u0001?\u0001"+
		"?\u0001?\u0001?\u0001?\u0001?\u0001?\u0001?\u0001?\u0001?\u0001?\u0001"+
		"?\u0001?\u0001?\u0001?\u0001?\u0001?\u0001?\u0001?\u0001?\u0001?\u0001"+
		"?\u0001?\u0001?\u0001?\u0001?\u0001?\u0001?\u0001?\u0001?\u0001?\u0001"+
		"?\u0001?\u0001?\u0001?\u0001?\u0001?\u0003?\u03c7\b?\u0001@\u0001@\u0001"+
		"@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001"+
		"@\u0005@\u03d6\b@\n@\f@\u03d9\t@\u0001@\u0001@\u0003@\u03dd\b@\u0001A"+
		"\u0001A\u0001A\u0001A\u0005A\u03e3\bA\nA\fA\u03e6\tA\u0001A\u0003A\u03e9"+
		"\bA\u0003A\u03eb\bA\u0001A\u0001A\u0001B\u0003B\u03f0\bB\u0001B\u0001"+
		"B\u0001C\u0001C\u0001C\u0000\u0002z|D\u0000\u0002\u0004\u0006\b\n\f\u000e"+
		"\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.02468:<>@BDF"+
		"HJLNPRTVXZ\\^`bdfhjlnprtvxz|~\u0080\u0082\u0084\u0086\u0000\u000e\u0003"+
		"\u0000\n\n!!))\u0007\u0000\u0001\u0001*+nprruuww{{\u0001\u0000\u0006)"+
		"\u0002\u0000!!))\u0002\u0000,244\b\u0000\r\r  \"\"$$88?@FGKK\u0001\u0000"+
		"AC\u0001\u0000?@\u0001\u0000LN\u0002\u0000\u0017\u0018;>\u0002\u00006"+
		"79:\u0002\u0000EE^^\u0001\u0000FG\u0004\u000055OPR]__\u049c\u0000\u008b"+
		"\u0001\u0000\u0000\u0000\u0002\u0090\u0001\u0000\u0000\u0000\u0004\u00ab"+
		"\u0001\u0000\u0000\u0000\u0006\u00ad\u0001\u0000\u0000\u0000\b\u00af\u0001"+
		"\u0000\u0000\u0000\n\u00b3\u0001\u0000\u0000\u0000\f\u00ba\u0001\u0000"+
		"\u0000\u0000\u000e\u00bc\u0001\u0000\u0000\u0000\u0010\u00c2\u0001\u0000"+
		"\u0000\u0000\u0012\u00c6\u0001\u0000\u0000\u0000\u0014\u00cc\u0001\u0000"+
		"\u0000\u0000\u0016\u00d2\u0001\u0000\u0000\u0000\u0018\u00d5\u0001\u0000"+
		"\u0000\u0000\u001a\u00de\u0001\u0000\u0000\u0000\u001c\u00e4\u0001\u0000"+
		"\u0000\u0000\u001e\u00f6\u0001\u0000\u0000\u0000 \u00ff\u0001\u0000\u0000"+
		"\u0000\"\u013c\u0001\u0000\u0000\u0000$\u0143\u0001\u0000\u0000\u0000"+
		"&\u014b\u0001\u0000\u0000\u0000(\u014d\u0001\u0000\u0000\u0000*\u0156"+
		"\u0001\u0000\u0000\u0000,\u0162\u0001\u0000\u0000\u0000.\u0165\u0001\u0000"+
		"\u0000\u00000\u0167\u0001\u0000\u0000\u00002\u0174\u0001\u0000\u0000\u0000"+
		"4\u0184\u0001\u0000\u0000\u00006\u0188\u0001\u0000\u0000\u00008\u01a0"+
		"\u0001\u0000\u0000\u0000:\u01b1\u0001\u0000\u0000\u0000<\u01b3\u0001\u0000"+
		"\u0000\u0000>\u01d7\u0001\u0000\u0000\u0000@\u01d9\u0001\u0000\u0000\u0000"+
		"B\u01e7\u0001\u0000\u0000\u0000D\u01e9\u0001\u0000\u0000\u0000F\u0202"+
		"\u0001\u0000\u0000\u0000H\u020d\u0001\u0000\u0000\u0000J\u0211\u0001\u0000"+
		"\u0000\u0000L\u0216\u0001\u0000\u0000\u0000N\u022e\u0001\u0000\u0000\u0000"+
		"P\u0230\u0001\u0000\u0000\u0000R\u0237\u0001\u0000\u0000\u0000T\u0239"+
		"\u0001\u0000\u0000\u0000V\u023c\u0001\u0000\u0000\u0000X\u0246\u0001\u0000"+
		"\u0000\u0000Z\u0251\u0001\u0000\u0000\u0000\\\u025e\u0001\u0000\u0000"+
		"\u0000^\u0268\u0001\u0000\u0000\u0000`\u0289\u0001\u0000\u0000\u0000b"+
		"\u028b\u0001\u0000\u0000\u0000d\u0293\u0001\u0000\u0000\u0000f\u029d\u0001"+
		"\u0000\u0000\u0000h\u02bb\u0001\u0000\u0000\u0000j\u02c9\u0001\u0000\u0000"+
		"\u0000l\u02d5\u0001\u0000\u0000\u0000n\u02d7\u0001\u0000\u0000\u0000p"+
		"\u02db\u0001\u0000\u0000\u0000r\u02eb\u0001\u0000\u0000\u0000t\u0314\u0001"+
		"\u0000\u0000\u0000v\u0316\u0001\u0000\u0000\u0000x\u0326\u0001\u0000\u0000"+
		"\u0000z\u033c\u0001\u0000\u0000\u0000|\u038f\u0001\u0000\u0000\u0000~"+
		"\u03c6\u0001\u0000\u0000\u0000\u0080\u03dc\u0001\u0000\u0000\u0000\u0082"+
		"\u03de\u0001\u0000\u0000\u0000\u0084\u03ef\u0001\u0000\u0000\u0000\u0086"+
		"\u03f3\u0001\u0000\u0000\u0000\u0088\u008a\u0003\u0004\u0002\u0000\u0089"+
		"\u0088\u0001\u0000\u0000\u0000\u008a\u008d\u0001\u0000\u0000\u0000\u008b"+
		"\u0089\u0001\u0000\u0000\u0000\u008b\u008c\u0001\u0000\u0000\u0000\u008c"+
		"\u008e\u0001\u0000\u0000\u0000\u008d\u008b\u0001\u0000\u0000\u0000\u008e"+
		"\u008f\u0005\u0000\u0000\u0001\u008f\u0001\u0001\u0000\u0000\u0000\u0090"+
		"\u0094\u0005f\u0000\u0000\u0091\u0093\u0003\u0004\u0002\u0000\u0092\u0091"+
		"\u0001\u0000\u0000\u0000\u0093\u0096\u0001\u0000\u0000\u0000\u0094\u0092"+
		"\u0001\u0000\u0000\u0000\u0094\u0095\u0001\u0000\u0000\u0000\u0095\u0097"+
		"\u0001\u0000\u0000\u0000\u0096\u0094\u0001\u0000\u0000\u0000\u0097\u0098"+
		"\u0005g\u0000\u0000\u0098\u0003\u0001\u0000\u0000\u0000\u0099\u00ac\u0003"+
		"\u0002\u0001\u0000\u009a\u00ac\u0003F#\u0000\u009b\u00ac\u0003X,\u0000"+
		"\u009c\u00ac\u0003b1\u0000\u009d\u00ac\u0003j5\u0000\u009e\u00ac\u0003"+
		"t:\u0000\u009f\u00ac\u0003\u0006\u0003\u0000\u00a0\u00ac\u0003\b\u0004"+
		"\u0000\u00a1\u00ac\u0003\n\u0005\u0000\u00a2\u00ac\u0003\u0018\f\u0000"+
		"\u00a3\u00ac\u0003\u001a\r\u0000\u00a4\u00ac\u0003\"\u0011\u0000\u00a5"+
		"\u00ac\u0003\u0014\n\u0000\u00a6\u00ac\u0003\u0012\t\u0000\u00a7\u00ac"+
		"\u0003\u000e\u0007\u0000\u00a8\u00ac\u0003\u0010\b\u0000\u00a9\u00ac\u0003"+
		"(\u0014\u0000\u00aa\u00ac\u0003\u0016\u000b\u0000\u00ab\u0099\u0001\u0000"+
		"\u0000\u0000\u00ab\u009a\u0001\u0000\u0000\u0000\u00ab\u009b\u0001\u0000"+
		"\u0000\u0000\u00ab\u009c\u0001\u0000\u0000\u0000\u00ab\u009d\u0001\u0000"+
		"\u0000\u0000\u00ab\u009e\u0001\u0000\u0000\u0000\u00ab\u009f\u0001\u0000"+
		"\u0000\u0000\u00ab\u00a0\u0001\u0000\u0000\u0000\u00ab\u00a1\u0001\u0000"+
		"\u0000\u0000\u00ab\u00a2\u0001\u0000\u0000\u0000\u00ab\u00a3\u0001\u0000"+
		"\u0000\u0000\u00ab\u00a4\u0001\u0000\u0000\u0000\u00ab\u00a5\u0001\u0000"+
		"\u0000\u0000\u00ab\u00a6\u0001\u0000\u0000\u0000\u00ab\u00a7\u0001\u0000"+
		"\u0000\u0000\u00ab\u00a8\u0001\u0000\u0000\u0000\u00ab\u00a9\u0001\u0000"+
		"\u0000\u0000\u00ab\u00aa\u0001\u0000\u0000\u0000\u00ac\u0005\u0001\u0000"+
		"\u0000\u0000\u00ad\u00ae\u0005h\u0000\u0000\u00ae\u0007\u0001\u0000\u0000"+
		"\u0000\u00af\u00b0\u0003L&\u0000\u00b0\u00b1\u0005m\u0000\u0000\u00b1"+
		"\u00b2\u0003\u0004\u0002\u0000\u00b2\t\u0001\u0000\u0000\u0000\u00b3\u00b4"+
		"\u0004\u0005\u0000\u0000\u00b4\u00b5\u0003z=\u0000\u00b5\u00b6\u0003\f"+
		"\u0006\u0000\u00b6\u000b\u0001\u0000\u0000\u0000\u00b7\u00bb\u0005h\u0000"+
		"\u0000\u00b8\u00bb\u0005\u0000\u0000\u0001\u00b9\u00bb\u0004\u0006\u0001"+
		"\u0000\u00ba\u00b7\u0001\u0000\u0000\u0000\u00ba\u00b8\u0001\u0000\u0000"+
		"\u0000\u00ba\u00b9\u0001\u0000\u0000\u0000\u00bb\r\u0001\u0000\u0000\u0000"+
		"\u00bc\u00be\u0005\u001a\u0000\u0000\u00bd\u00bf\u0003z=\u0000\u00be\u00bd"+
		"\u0001\u0000\u0000\u0000\u00be\u00bf\u0001\u0000\u0000\u0000\u00bf\u00c0"+
		"\u0001\u0000\u0000\u0000\u00c0\u00c1\u0003\f\u0006\u0000\u00c1\u000f\u0001"+
		"\u0000\u0000\u0000\u00c2\u00c3\u0005\u001e\u0000\u0000\u00c3\u00c4\u0003"+
		"z=\u0000\u00c4\u00c5\u0003\f\u0006\u0000\u00c5\u0011\u0001\u0000\u0000"+
		"\u0000\u00c6\u00c8\u0005\u0006\u0000\u0000\u00c7\u00c9\u0003L&\u0000\u00c8"+
		"\u00c7\u0001\u0000\u0000\u0000\u00c8\u00c9\u0001\u0000\u0000\u0000\u00c9"+
		"\u00ca\u0001\u0000\u0000\u0000\u00ca\u00cb\u0003\f\u0006\u0000\u00cb\u0013"+
		"\u0001\u0000\u0000\u0000\u00cc\u00ce\u0005\u000b\u0000\u0000\u00cd\u00cf"+
		"\u0003L&\u0000\u00ce\u00cd\u0001\u0000\u0000\u0000\u00ce\u00cf\u0001\u0000"+
		"\u0000\u0000\u00cf\u00d0\u0001\u0000\u0000\u0000\u00d0\u00d1\u0003\f\u0006"+
		"\u0000\u00d1\u0015\u0001\u0000\u0000\u0000\u00d2\u00d3\u0005%\u0000\u0000"+
		"\u00d3\u00d4\u0003\f\u0006\u0000\u00d4\u0017\u0001\u0000\u0000\u0000\u00d5"+
		"\u00d6\u0005\u0015\u0000\u0000\u00d6\u00d7\u0005b\u0000\u0000\u00d7\u00d8"+
		"\u0003z=\u0000\u00d8\u00d9\u0005c\u0000\u0000\u00d9\u00dc\u0003\u0004"+
		"\u0002\u0000\u00da\u00db\u0005\u000f\u0000\u0000\u00db\u00dd\u0003\u0004"+
		"\u0002\u0000\u00dc\u00da\u0001\u0000\u0000\u0000\u00dc\u00dd\u0001\u0000"+
		"\u0000\u0000\u00dd\u0019\u0001\u0000\u0000\u0000\u00de\u00df\u0005\u001c"+
		"\u0000\u0000\u00df\u00e0\u0005b\u0000\u0000\u00e0\u00e1\u0003z=\u0000"+
		"\u00e1\u00e2\u0005c\u0000\u0000\u00e2\u00e3\u0003\u001c\u000e\u0000\u00e3"+
		"\u001b\u0001\u0000\u0000\u0000\u00e4\u00e8\u0005f\u0000\u0000\u00e5\u00e7"+
		"\u0003\u001e\u000f\u0000\u00e6\u00e5\u0001\u0000\u0000\u0000\u00e7\u00ea"+
		"\u0001\u0000\u0000\u0000\u00e8\u00e6\u0001\u0000\u0000\u0000\u00e8\u00e9"+
		"\u0001\u0000\u0000\u0000\u00e9\u00f2\u0001\u0000\u0000\u0000\u00ea\u00e8"+
		"\u0001\u0000\u0000\u0000\u00eb\u00ef\u0003 \u0010\u0000\u00ec\u00ee\u0003"+
		"\u001e\u000f\u0000\u00ed\u00ec\u0001\u0000\u0000\u0000\u00ee\u00f1\u0001"+
		"\u0000\u0000\u0000\u00ef\u00ed\u0001\u0000\u0000\u0000\u00ef\u00f0\u0001"+
		"\u0000\u0000\u0000\u00f0\u00f3\u0001\u0000\u0000\u0000\u00f1\u00ef\u0001"+
		"\u0000\u0000\u0000\u00f2\u00eb\u0001\u0000\u0000\u0000\u00f2\u00f3\u0001"+
		"\u0000\u0000\u0000\u00f3\u00f4\u0001\u0000\u0000\u0000\u00f4\u00f5\u0005"+
		"g\u0000\u0000\u00f5\u001d\u0001\u0000\u0000\u0000\u00f6\u00f7\u0005\u0007"+
		"\u0000\u0000\u00f7\u00f8\u0003z=\u0000\u00f8\u00fc\u0005m\u0000\u0000"+
		"\u00f9\u00fb\u0003\u0004\u0002\u0000\u00fa\u00f9\u0001\u0000\u0000\u0000"+
		"\u00fb\u00fe\u0001\u0000\u0000\u0000\u00fc\u00fa\u0001\u0000\u0000\u0000"+
		"\u00fc\u00fd\u0001\u0000\u0000\u0000\u00fd\u001f\u0001\u0000\u0000\u0000"+
		"\u00fe\u00fc\u0001\u0000\u0000\u0000\u00ff\u0100\u0005\f\u0000\u0000\u0100"+
		"\u0104\u0005m\u0000\u0000\u0101\u0103\u0003\u0004\u0002\u0000\u0102\u0101"+
		"\u0001\u0000\u0000\u0000\u0103\u0106\u0001\u0000\u0000\u0000\u0104\u0102"+
		"\u0001\u0000\u0000\u0000\u0104\u0105\u0001\u0000\u0000\u0000\u0105!\u0001"+
		"\u0000\u0000\u0000\u0106\u0104\u0001\u0000\u0000\u0000\u0107\u0108\u0005"+
		"\u000e\u0000\u0000\u0108\u0109\u0003\u0004\u0002\u0000\u0109\u010a\u0005"+
		"#\u0000\u0000\u010a\u010b\u0005b\u0000\u0000\u010b\u010c\u0003z=\u0000"+
		"\u010c\u010e\u0005c\u0000\u0000\u010d\u010f\u0005h\u0000\u0000\u010e\u010d"+
		"\u0001\u0000\u0000\u0000\u010e\u010f\u0001\u0000\u0000\u0000\u010f\u013d"+
		"\u0001\u0000\u0000\u0000\u0110\u0111\u0005#\u0000\u0000\u0111\u0112\u0005"+
		"b\u0000\u0000\u0112\u0113\u0003z=\u0000\u0113\u0114\u0005c\u0000\u0000"+
		"\u0114\u0115\u0003\u0004\u0002\u0000\u0115\u013d\u0001\u0000\u0000\u0000"+
		"\u0116\u0117\u0005\u0013\u0000\u0000\u0117\u0118\u0005b\u0000\u0000\u0118"+
		"\u011a\u0003$\u0012\u0000\u0119\u011b\u0003z=\u0000\u011a\u0119\u0001"+
		"\u0000\u0000\u0000\u011a\u011b\u0001\u0000\u0000\u0000\u011b\u011c\u0001"+
		"\u0000\u0000\u0000\u011c\u011e\u0005h\u0000\u0000\u011d\u011f\u0003z="+
		"\u0000\u011e\u011d\u0001\u0000\u0000\u0000\u011e\u011f\u0001\u0000\u0000"+
		"\u0000\u011f\u0120\u0001\u0000\u0000\u0000\u0120\u0121\u0005c\u0000\u0000"+
		"\u0121\u0122\u0003\u0004\u0002\u0000\u0122\u013d\u0001\u0000\u0000\u0000"+
		"\u0123\u0124\u0005\u0013\u0000\u0000\u0124\u0125\u0005b\u0000\u0000\u0125"+
		"\u0126\u0003&\u0013\u0000\u0126\u0127\u0005\u0017\u0000\u0000\u0127\u0128"+
		"\u0003z=\u0000\u0128\u0129\u0005c\u0000\u0000\u0129\u012a\u0003\u0004"+
		"\u0002\u0000\u012a\u013d\u0001\u0000\u0000\u0000\u012b\u012c\u0005\u0013"+
		"\u0000\u0000\u012c\u012d\u0005b\u0000\u0000\u012d\u012e\u0003&\u0013\u0000"+
		"\u012e\u012f\u0005-\u0000\u0000\u012f\u0130\u0003z=\u0000\u0130\u0131"+
		"\u0005c\u0000\u0000\u0131\u0132\u0003\u0004\u0002\u0000\u0132\u013d\u0001"+
		"\u0000\u0000\u0000\u0133\u0134\u0005\u0013\u0000\u0000\u0134\u0135\u0005"+
		"$\u0000\u0000\u0135\u0136\u0005b\u0000\u0000\u0136\u0137\u0003&\u0013"+
		"\u0000\u0137\u0138\u0005-\u0000\u0000\u0138\u0139\u0003z=\u0000\u0139"+
		"\u013a\u0005c\u0000\u0000\u013a\u013b\u0003\u0004\u0002\u0000\u013b\u013d"+
		"\u0001\u0000\u0000\u0000\u013c\u0107\u0001\u0000\u0000\u0000\u013c\u0110"+
		"\u0001\u0000\u0000\u0000\u013c\u0116\u0001\u0000\u0000\u0000\u013c\u0123"+
		"\u0001\u0000\u0000\u0000\u013c\u012b\u0001\u0000\u0000\u0000\u013c\u0133"+
		"\u0001\u0000\u0000\u0000\u013d#\u0001\u0000\u0000\u0000\u013e\u0144\u0003"+
		"F#\u0000\u013f\u0141\u0003z=\u0000\u0140\u013f\u0001\u0000\u0000\u0000"+
		"\u0140\u0141\u0001\u0000\u0000\u0000\u0141\u0142\u0001\u0000\u0000\u0000"+
		"\u0142\u0144\u0005h\u0000\u0000\u0143\u013e\u0001\u0000\u0000\u0000\u0143"+
		"\u0140\u0001\u0000\u0000\u0000\u0144%\u0001\u0000\u0000\u0000\u0145\u0148"+
		"\u0007\u0000\u0000\u0000\u0146\u0149\u0003L&\u0000\u0147\u0149\u0003>"+
		"\u001f\u0000\u0148\u0146\u0001\u0000\u0000\u0000\u0148\u0147\u0001\u0000"+
		"\u0000\u0000\u0149\u014c\u0001\u0000\u0000\u0000\u014a\u014c\u0003z=\u0000"+
		"\u014b\u0145\u0001\u0000\u0000\u0000\u014b\u014a\u0001\u0000\u0000\u0000"+
		"\u014c\'\u0001\u0000\u0000\u0000\u014d\u014e\u0005\u001f\u0000\u0000\u014e"+
		"\u0154\u0003\u0002\u0001\u0000\u014f\u0151\u0003*\u0015\u0000\u0150\u0152"+
		"\u0003,\u0016\u0000\u0151\u0150\u0001\u0000\u0000\u0000\u0151\u0152\u0001"+
		"\u0000\u0000\u0000\u0152\u0155\u0001\u0000\u0000\u0000\u0153\u0155\u0003"+
		",\u0016\u0000\u0154\u014f\u0001\u0000\u0000\u0000\u0154\u0153\u0001\u0000"+
		"\u0000\u0000\u0155)\u0001\u0000\u0000\u0000\u0156\u015e\u0005\b\u0000"+
		"\u0000\u0157\u015a\u0005b\u0000\u0000\u0158\u015b\u0003L&\u0000\u0159"+
		"\u015b\u0003>\u001f\u0000\u015a\u0158\u0001\u0000\u0000\u0000\u015a\u0159"+
		"\u0001\u0000\u0000\u0000\u015b\u015c\u0001\u0000\u0000\u0000\u015c\u015d"+
		"\u0005c\u0000\u0000\u015d\u015f\u0001\u0000\u0000\u0000\u015e\u0157\u0001"+
		"\u0000\u0000\u0000\u015e\u015f\u0001\u0000\u0000\u0000\u015f\u0160\u0001"+
		"\u0000\u0000\u0000\u0160\u0161\u0003\u0002\u0001\u0000\u0161+\u0001\u0000"+
		"\u0000\u0000\u0162\u0163\u0005\u0012\u0000\u0000\u0163\u0164\u0003\u0002"+
		"\u0001\u0000\u0164-\u0001\u0000\u0000\u0000\u0165\u0166\u0007\u0001\u0000"+
		"\u0000\u0166/\u0001\u0000\u0000\u0000\u0167\u016f\u0005|\u0000\u0000\u0168"+
		"\u016e\u0005\u0005\u0000\u0000\u0169\u016a\u0005\u007f\u0000\u0000\u016a"+
		"\u016b\u0003z=\u0000\u016b\u016c\u0005g\u0000\u0000\u016c\u016e\u0001"+
		"\u0000\u0000\u0000\u016d\u0168\u0001\u0000\u0000\u0000\u016d\u0169\u0001"+
		"\u0000\u0000\u0000\u016e\u0171\u0001\u0000\u0000\u0000\u016f\u016d\u0001"+
		"\u0000\u0000\u0000\u016f\u0170\u0001\u0000\u0000\u0000\u0170\u0172\u0001"+
		"\u0000\u0000\u0000\u0171\u016f\u0001\u0000\u0000\u0000\u0172\u0173\u0005"+
		"\u0080\u0000\u0000\u01731\u0001\u0000\u0000\u0000\u0174\u017b\u0005d\u0000"+
		"\u0000\u0175\u0177\u00034\u001a\u0000\u0176\u0175\u0001\u0000\u0000\u0000"+
		"\u0176\u0177\u0001\u0000\u0000\u0000\u0177\u0178\u0001\u0000\u0000\u0000"+
		"\u0178\u017a\u0005i\u0000\u0000\u0179\u0176\u0001\u0000\u0000\u0000\u017a"+
		"\u017d\u0001\u0000\u0000\u0000\u017b\u0179\u0001\u0000\u0000\u0000\u017b"+
		"\u017c\u0001\u0000\u0000\u0000\u017c\u017f\u0001\u0000\u0000\u0000\u017d"+
		"\u017b\u0001\u0000\u0000\u0000\u017e\u0180\u00034\u001a\u0000\u017f\u017e"+
		"\u0001\u0000\u0000\u0000\u017f\u0180\u0001\u0000\u0000\u0000\u0180\u0181"+
		"\u0001\u0000\u0000\u0000\u0181\u0182\u0005e\u0000\u0000\u01823\u0001\u0000"+
		"\u0000\u0000\u0183\u0185\u0005k\u0000\u0000\u0184\u0183\u0001\u0000\u0000"+
		"\u0000\u0184\u0185\u0001\u0000\u0000\u0000\u0185\u0186\u0001\u0000\u0000"+
		"\u0000\u0186\u0187\u0003z=\u0000\u01875\u0001\u0000\u0000\u0000\u0188"+
		"\u0194\u0005f\u0000\u0000\u0189\u018e\u00038\u001c\u0000\u018a\u018b\u0005"+
		"i\u0000\u0000\u018b\u018d\u00038\u001c\u0000\u018c\u018a\u0001\u0000\u0000"+
		"\u0000\u018d\u0190\u0001\u0000\u0000\u0000\u018e\u018c\u0001\u0000\u0000"+
		"\u0000\u018e\u018f\u0001\u0000\u0000\u0000\u018f\u0192\u0001\u0000\u0000"+
		"\u0000\u0190\u018e\u0001\u0000\u0000\u0000\u0191\u0193\u0005i\u0000\u0000"+
		"\u0192\u0191\u0001\u0000\u0000\u0000\u0192\u0193\u0001\u0000\u0000\u0000"+
		"\u0193\u0195\u0001\u0000\u0000\u0000\u0194\u0189\u0001\u0000\u0000\u0000"+
		"\u0194\u0195\u0001\u0000\u0000\u0000\u0195\u0196\u0001\u0000\u0000\u0000"+
		"\u0196\u0197\u0005g\u0000\u0000\u01977\u0001\u0000\u0000\u0000\u0198\u0199"+
		"\u0003:\u001d\u0000\u0199\u019a\u0005m\u0000\u0000\u019a\u019b\u0003z"+
		"=\u0000\u019b\u01a1\u0001\u0000\u0000\u0000\u019c\u01a1\u0003`0\u0000"+
		"\u019d\u01a1\u0003L&\u0000\u019e\u019f\u0005k\u0000\u0000\u019f\u01a1"+
		"\u0003z=\u0000\u01a0\u0198\u0001\u0000\u0000\u0000\u01a0\u019c\u0001\u0000"+
		"\u0000\u0000\u01a0\u019d\u0001\u0000\u0000\u0000\u01a0\u019e\u0001\u0000"+
		"\u0000\u0000\u01a19\u0001\u0000\u0000\u0000\u01a2\u01b2\u0003L&\u0000"+
		"\u01a3\u01b2\u0003<\u001e\u0000\u01a4\u01b2\u0005\u0001\u0000\u0000\u01a5"+
		"\u01b2\u0005w\u0000\u0000\u01a6\u01b2\u0005u\u0000\u0000\u01a7\u01b2\u0005"+
		"o\u0000\u0000\u01a8\u01b2\u0005p\u0000\u0000\u01a9\u01b2\u0005r\u0000"+
		"\u0000\u01aa\u01b2\u0005n\u0000\u0000\u01ab\u01b2\u0005*\u0000\u0000\u01ac"+
		"\u01b2\u0005+\u0000\u0000\u01ad\u01ae\u0005d\u0000\u0000\u01ae\u01af\u0003"+
		"z=\u0000\u01af\u01b0\u0005e\u0000\u0000\u01b0\u01b2\u0001\u0000\u0000"+
		"\u0000\u01b1\u01a2\u0001\u0000\u0000\u0000\u01b1\u01a3\u0001\u0000\u0000"+
		"\u0000\u01b1\u01a4\u0001\u0000\u0000\u0000\u01b1\u01a5\u0001\u0000\u0000"+
		"\u0000\u01b1\u01a6\u0001\u0000\u0000\u0000\u01b1\u01a7\u0001\u0000\u0000"+
		"\u0000\u01b1\u01a8\u0001\u0000\u0000\u0000\u01b1\u01a9\u0001\u0000\u0000"+
		"\u0000\u01b1\u01aa\u0001\u0000\u0000\u0000\u01b1\u01ab\u0001\u0000\u0000"+
		"\u0000\u01b1\u01ac\u0001\u0000\u0000\u0000\u01b1\u01ad\u0001\u0000\u0000"+
		"\u0000\u01b2;\u0001\u0000\u0000\u0000\u01b3\u01b4\u0007\u0002\u0000\u0000"+
		"\u01b4=\u0001\u0000\u0000\u0000\u01b5\u01bc\u0005d\u0000\u0000\u01b6\u01b8"+
		"\u0003@ \u0000\u01b7\u01b6\u0001\u0000\u0000\u0000\u01b7\u01b8\u0001\u0000"+
		"\u0000\u0000\u01b8\u01b9\u0001\u0000\u0000\u0000\u01b9\u01bb\u0005i\u0000"+
		"\u0000\u01ba\u01b7\u0001\u0000\u0000\u0000\u01bb\u01be\u0001\u0000\u0000"+
		"\u0000\u01bc\u01ba\u0001\u0000\u0000\u0000\u01bc\u01bd\u0001\u0000\u0000"+
		"\u0000\u01bd\u01c1\u0001\u0000\u0000\u0000\u01be\u01bc\u0001\u0000\u0000"+
		"\u0000\u01bf\u01c2\u0003@ \u0000\u01c0\u01c2\u0003T*\u0000\u01c1\u01bf"+
		"\u0001\u0000\u0000\u0000\u01c1\u01c0\u0001\u0000\u0000\u0000\u01c1\u01c2"+
		"\u0001\u0000\u0000\u0000\u01c2\u01c3\u0001\u0000\u0000\u0000\u01c3\u01d8"+
		"\u0005e\u0000\u0000\u01c4\u01d4\u0005f\u0000\u0000\u01c5\u01d5\u0003D"+
		"\"\u0000\u01c6\u01cb\u0003B!\u0000\u01c7\u01c8\u0005i\u0000\u0000\u01c8"+
		"\u01ca\u0003B!\u0000\u01c9\u01c7\u0001\u0000\u0000\u0000\u01ca\u01cd\u0001"+
		"\u0000\u0000\u0000\u01cb\u01c9\u0001\u0000\u0000\u0000\u01cb\u01cc\u0001"+
		"\u0000\u0000\u0000\u01cc\u01d2\u0001\u0000\u0000\u0000\u01cd\u01cb\u0001"+
		"\u0000\u0000\u0000\u01ce\u01d0\u0005i\u0000\u0000\u01cf\u01d1\u0003D\""+
		"\u0000\u01d0\u01cf\u0001\u0000\u0000\u0000\u01d0\u01d1\u0001\u0000\u0000"+
		"\u0000\u01d1\u01d3\u0001\u0000\u0000\u0000\u01d2\u01ce\u0001\u0000\u0000"+
		"\u0000\u01d2\u01d3\u0001\u0000\u0000\u0000\u01d3\u01d5\u0001\u0000\u0000"+
		"\u0000\u01d4\u01c5\u0001\u0000\u0000\u0000\u01d4\u01c6\u0001\u0000\u0000"+
		"\u0000\u01d4\u01d5\u0001\u0000\u0000\u0000\u01d5\u01d6\u0001\u0000\u0000"+
		"\u0000\u01d6\u01d8\u0005g\u0000\u0000\u01d7\u01b5\u0001\u0000\u0000\u0000"+
		"\u01d7\u01c4\u0001\u0000\u0000\u0000\u01d8?\u0001\u0000\u0000\u0000\u01d9"+
		"\u01dc\u0003R)\u0000\u01da\u01db\u00055\u0000\u0000\u01db\u01dd\u0003"+
		"z=\u0000\u01dc\u01da\u0001\u0000\u0000\u0000\u01dc\u01dd\u0001\u0000\u0000"+
		"\u0000\u01ddA\u0001\u0000\u0000\u0000\u01de\u01df\u0003:\u001d\u0000\u01df"+
		"\u01e0\u0005m\u0000\u0000\u01e0\u01e1\u0003@ \u0000\u01e1\u01e8\u0001"+
		"\u0000\u0000\u0000\u01e2\u01e5\u0003L&\u0000\u01e3\u01e4\u00055\u0000"+
		"\u0000\u01e4\u01e6\u0003z=\u0000\u01e5\u01e3\u0001\u0000\u0000\u0000\u01e5"+
		"\u01e6\u0001\u0000\u0000\u0000\u01e6\u01e8\u0001\u0000\u0000\u0000\u01e7"+
		"\u01de\u0001\u0000\u0000\u0000\u01e7\u01e2\u0001\u0000\u0000\u0000\u01e8"+
		"C\u0001\u0000\u0000\u0000\u01e9\u01ea\u0005k\u0000\u0000\u01ea\u01eb\u0003"+
		"L&\u0000\u01ebE\u0001\u0000\u0000\u0000\u01ec\u01ed\u0007\u0003\u0000"+
		"\u0000\u01ed\u01f2\u0003H$\u0000\u01ee\u01ef\u0005i\u0000\u0000\u01ef"+
		"\u01f1\u0003H$\u0000\u01f0\u01ee\u0001\u0000\u0000\u0000\u01f1\u01f4\u0001"+
		"\u0000\u0000\u0000\u01f2\u01f0\u0001\u0000\u0000\u0000\u01f2\u01f3\u0001"+
		"\u0000\u0000\u0000\u01f3\u01f5\u0001\u0000\u0000\u0000\u01f4\u01f2\u0001"+
		"\u0000\u0000\u0000\u01f5\u01f6\u0003\f\u0006\u0000\u01f6\u0203\u0001\u0000"+
		"\u0000\u0000\u01f7\u01f8\u0005\n\u0000\u0000\u01f8\u01fd\u0003J%\u0000"+
		"\u01f9\u01fa\u0005i\u0000\u0000\u01fa\u01fc\u0003J%\u0000\u01fb\u01f9"+
		"\u0001\u0000\u0000\u0000\u01fc\u01ff\u0001\u0000\u0000\u0000\u01fd\u01fb"+
		"\u0001\u0000\u0000\u0000\u01fd\u01fe\u0001\u0000\u0000\u0000\u01fe\u0200"+
		"\u0001\u0000\u0000\u0000\u01ff\u01fd\u0001\u0000\u0000\u0000\u0200\u0201"+
		"\u0003\f\u0006\u0000\u0201\u0203\u0001\u0000\u0000\u0000\u0202\u01ec\u0001"+
		"\u0000\u0000\u0000\u0202\u01f7\u0001\u0000\u0000\u0000\u0203G\u0001\u0000"+
		"\u0000\u0000\u0204\u0207\u0003L&\u0000\u0205\u0206\u00055\u0000\u0000"+
		"\u0206\u0208\u0003z=\u0000\u0207\u0205\u0001\u0000\u0000\u0000\u0207\u0208"+
		"\u0001\u0000\u0000\u0000\u0208\u020e\u0001\u0000\u0000\u0000\u0209\u020a"+
		"\u0003>\u001f\u0000\u020a\u020b\u00055\u0000\u0000\u020b\u020c\u0003z"+
		"=\u0000\u020c\u020e\u0001\u0000\u0000\u0000\u020d\u0204\u0001\u0000\u0000"+
		"\u0000\u020d\u0209\u0001\u0000\u0000\u0000\u020eI\u0001\u0000\u0000\u0000"+
		"\u020f\u0212\u0003L&\u0000\u0210\u0212\u0003>\u001f\u0000\u0211\u020f"+
		"\u0001\u0000\u0000\u0000\u0211\u0210\u0001\u0000\u0000\u0000\u0212\u0213"+
		"\u0001\u0000\u0000\u0000\u0213\u0214\u00055\u0000\u0000\u0214\u0215\u0003"+
		"z=\u0000\u0215K\u0001\u0000\u0000\u0000\u0216\u0217\u0007\u0004\u0000"+
		"\u0000\u0217M\u0001\u0000\u0000\u0000\u0218\u0219\u0005b\u0000\u0000\u0219"+
		"\u022f\u0005c\u0000\u0000\u021a\u021b\u0005b\u0000\u0000\u021b\u021c\u0003"+
		"T*\u0000\u021c\u021d\u0005c\u0000\u0000\u021d\u022f\u0001\u0000\u0000"+
		"\u0000\u021e\u021f\u0005b\u0000\u0000\u021f\u0224\u0003P(\u0000\u0220"+
		"\u0221\u0005i\u0000\u0000\u0221\u0223\u0003P(\u0000\u0222\u0220\u0001"+
		"\u0000\u0000\u0000\u0223\u0226\u0001\u0000\u0000\u0000\u0224\u0222\u0001"+
		"\u0000\u0000\u0000\u0224\u0225\u0001\u0000\u0000\u0000\u0225\u022a\u0001"+
		"\u0000\u0000\u0000\u0226\u0224\u0001\u0000\u0000\u0000\u0227\u0228\u0005"+
		"i\u0000\u0000\u0228\u022b\u0003T*\u0000\u0229\u022b\u0005i\u0000\u0000"+
		"\u022a\u0227\u0001\u0000\u0000\u0000\u022a\u0229\u0001\u0000\u0000\u0000"+
		"\u022a\u022b\u0001\u0000\u0000\u0000\u022b\u022c\u0001\u0000\u0000\u0000"+
		"\u022c\u022d\u0005c\u0000\u0000\u022d\u022f\u0001\u0000\u0000\u0000\u022e"+
		"\u0218\u0001\u0000\u0000\u0000\u022e\u021a\u0001\u0000\u0000\u0000\u022e"+
		"\u021e\u0001\u0000\u0000\u0000\u022fO\u0001\u0000\u0000\u0000\u0230\u0233"+
		"\u0003R)\u0000\u0231\u0232\u00055\u0000\u0000\u0232\u0234\u0003z=\u0000"+
		"\u0233\u0231\u0001\u0000\u0000\u0000\u0233\u0234\u0001\u0000\u0000\u0000"+
		"\u0234Q\u0001\u0000\u0000\u0000\u0235\u0238\u0003L&\u0000\u0236\u0238"+
		"\u0003>\u001f\u0000\u0237\u0235\u0001\u0000\u0000\u0000\u0237\u0236\u0001"+
		"\u0000\u0000\u0000\u0238S\u0001\u0000\u0000\u0000\u0239\u023a\u0005k\u0000"+
		"\u0000\u023a\u023b\u0003R)\u0000\u023bU\u0001\u0000\u0000\u0000\u023c"+
		"\u0240\u0005f\u0000\u0000\u023d\u023f\u0003\u0004\u0002\u0000\u023e\u023d"+
		"\u0001\u0000\u0000\u0000\u023f\u0242\u0001\u0000\u0000\u0000\u0240\u023e"+
		"\u0001\u0000\u0000\u0000\u0240\u0241\u0001\u0000\u0000\u0000\u0241\u0243"+
		"\u0001\u0000\u0000\u0000\u0242\u0240\u0001\u0000\u0000\u0000\u0243\u0244"+
		"\u0005g\u0000\u0000\u0244W\u0001\u0000\u0000\u0000\u0245\u0247\u0005,"+
		"\u0000\u0000\u0246\u0245\u0001\u0000\u0000\u0000\u0246\u0247\u0001\u0000"+
		"\u0000\u0000\u0247\u0248\u0001\u0000\u0000\u0000\u0248\u024a\u0005\u0014"+
		"\u0000\u0000\u0249\u024b\u0005A\u0000\u0000\u024a\u0249\u0001\u0000\u0000"+
		"\u0000\u024a\u024b\u0001\u0000\u0000\u0000\u024b\u024c\u0001\u0000\u0000"+
		"\u0000\u024c\u024d\u0003L&\u0000\u024d\u024e\u0003N\'\u0000\u024e\u024f"+
		"\u0003V+\u0000\u024fY\u0001\u0000\u0000\u0000\u0250\u0252\u0005,\u0000"+
		"\u0000\u0251\u0250\u0001\u0000\u0000\u0000\u0251\u0252\u0001\u0000\u0000"+
		"\u0000\u0252\u0253\u0001\u0000\u0000\u0000\u0253\u0255\u0005\u0014\u0000"+
		"\u0000\u0254\u0256\u0005A\u0000\u0000\u0255\u0254\u0001\u0000\u0000\u0000"+
		"\u0255\u0256\u0001\u0000\u0000\u0000\u0256\u0258\u0001\u0000\u0000\u0000"+
		"\u0257\u0259\u0003L&\u0000\u0258\u0257\u0001\u0000\u0000\u0000\u0258\u0259"+
		"\u0001\u0000\u0000\u0000\u0259\u025a\u0001\u0000\u0000\u0000\u025a\u025b"+
		"\u0003N\'\u0000\u025b\u025c\u0003V+\u0000\u025c[\u0001\u0000\u0000\u0000"+
		"\u025d\u025f\u0005,\u0000\u0000\u025e\u025d\u0001\u0000\u0000\u0000\u025e"+
		"\u025f\u0001\u0000\u0000\u0000\u025f\u0260\u0001\u0000\u0000\u0000\u0260"+
		"\u0261\u0003^/\u0000\u0261\u0264\u0005a\u0000\u0000\u0262\u0265\u0003"+
		"V+\u0000\u0263\u0265\u0003z=\u0000\u0264\u0262\u0001\u0000\u0000\u0000"+
		"\u0264\u0263\u0001\u0000\u0000\u0000\u0265]\u0001\u0000\u0000\u0000\u0266"+
		"\u0269\u0003N\'\u0000\u0267\u0269\u0003L&\u0000\u0268\u0266\u0001\u0000"+
		"\u0000\u0000\u0268\u0267\u0001\u0000\u0000\u0000\u0269_\u0001\u0000\u0000"+
		"\u0000\u026a\u026c\u0005,\u0000\u0000\u026b\u026a\u0001\u0000\u0000\u0000"+
		"\u026b\u026c\u0001\u0000\u0000\u0000\u026c\u026e\u0001\u0000\u0000\u0000"+
		"\u026d\u026f\u0005A\u0000\u0000\u026e\u026d\u0001\u0000\u0000\u0000\u026e"+
		"\u026f\u0001\u0000\u0000\u0000\u026f\u0272\u0001\u0000\u0000\u0000\u0270"+
		"\u0273\u0003:\u001d\u0000\u0271\u0273\u00053\u0000\u0000\u0272\u0270\u0001"+
		"\u0000\u0000\u0000\u0272\u0271\u0001\u0000\u0000\u0000\u0273\u0274\u0001"+
		"\u0000\u0000\u0000\u0274\u0275\u0003N\'\u0000\u0275\u0276\u0003V+\u0000"+
		"\u0276\u028a\u0001\u0000\u0000\u0000\u0277\u027a\u0005/\u0000\u0000\u0278"+
		"\u027b\u0003:\u001d\u0000\u0279\u027b\u00053\u0000\u0000\u027a\u0278\u0001"+
		"\u0000\u0000\u0000\u027a\u0279\u0001\u0000\u0000\u0000\u027b\u027c\u0001"+
		"\u0000\u0000\u0000\u027c\u027d\u0005b\u0000\u0000\u027d\u027e\u0005c\u0000"+
		"\u0000\u027e\u028a\u0003V+\u0000\u027f\u0282\u00050\u0000\u0000\u0280"+
		"\u0283\u0003:\u001d\u0000\u0281\u0283\u00053\u0000\u0000\u0282\u0280\u0001"+
		"\u0000\u0000\u0000\u0282\u0281\u0001\u0000\u0000\u0000\u0283\u0284\u0001"+
		"\u0000\u0000\u0000\u0284\u0285\u0005b\u0000\u0000\u0285\u0286\u0003R)"+
		"\u0000\u0286\u0287\u0005c\u0000\u0000\u0287\u0288\u0003V+\u0000\u0288"+
		"\u028a\u0001\u0000\u0000\u0000\u0289\u026b\u0001\u0000\u0000\u0000\u0289"+
		"\u0277\u0001\u0000\u0000\u0000\u0289\u027f\u0001\u0000\u0000\u0000\u028a"+
		"a\u0001\u0000\u0000\u0000\u028b\u028c\u0005\t\u0000\u0000\u028c\u028f"+
		"\u0003L&\u0000\u028d\u028e\u0005\u0011\u0000\u0000\u028e\u0290\u0003z"+
		"=\u0000\u028f\u028d\u0001\u0000\u0000\u0000\u028f\u0290\u0001\u0000\u0000"+
		"\u0000\u0290\u0291\u0001\u0000\u0000\u0000\u0291\u0292\u0003f3\u0000\u0292"+
		"c\u0001\u0000\u0000\u0000\u0293\u0295\u0005\t\u0000\u0000\u0294\u0296"+
		"\u0003L&\u0000\u0295\u0294\u0001\u0000\u0000\u0000\u0295\u0296\u0001\u0000"+
		"\u0000\u0000\u0296\u0299\u0001\u0000\u0000\u0000\u0297\u0298\u0005\u0011"+
		"\u0000\u0000\u0298\u029a\u0003z=\u0000\u0299\u0297\u0001\u0000\u0000\u0000"+
		"\u0299\u029a\u0001\u0000\u0000\u0000\u029a\u029b\u0001\u0000\u0000\u0000"+
		"\u029b\u029c\u0003f3\u0000\u029ce\u0001\u0000\u0000\u0000\u029d\u02a1"+
		"\u0005f\u0000\u0000\u029e\u02a0\u0003h4\u0000\u029f\u029e\u0001\u0000"+
		"\u0000\u0000\u02a0\u02a3\u0001\u0000\u0000\u0000\u02a1\u029f\u0001\u0000"+
		"\u0000\u0000\u02a1\u02a2\u0001\u0000\u0000\u0000\u02a2\u02a4\u0001\u0000"+
		"\u0000\u0000\u02a3\u02a1\u0001\u0000\u0000\u0000\u02a4\u02a5\u0005g\u0000"+
		"\u0000\u02a5g\u0001\u0000\u0000\u0000\u02a6\u02a8\u0005.\u0000\u0000\u02a7"+
		"\u02a6\u0001\u0000\u0000\u0000\u02a7\u02a8\u0001\u0000\u0000\u0000\u02a8"+
		"\u02a9\u0001\u0000\u0000\u0000\u02a9\u02bc\u0003`0\u0000\u02aa\u02ac\u0005"+
		".\u0000\u0000\u02ab\u02aa\u0001\u0000\u0000\u0000\u02ab\u02ac\u0001\u0000"+
		"\u0000\u0000\u02ac\u02af\u0001\u0000\u0000\u0000\u02ad\u02b0\u0003:\u001d"+
		"\u0000\u02ae\u02b0\u00053\u0000\u0000\u02af\u02ad\u0001\u0000\u0000\u0000"+
		"\u02af\u02ae\u0001\u0000\u0000\u0000\u02b0\u02b3\u0001\u0000\u0000\u0000"+
		"\u02b1\u02b2\u00055\u0000\u0000\u02b2\u02b4\u0003z=\u0000\u02b3\u02b1"+
		"\u0001\u0000\u0000\u0000\u02b3\u02b4\u0001\u0000\u0000\u0000\u02b4\u02b6"+
		"\u0001\u0000\u0000\u0000\u02b5\u02b7\u0005h\u0000\u0000\u02b6\u02b5\u0001"+
		"\u0000\u0000\u0000\u02b6\u02b7\u0001\u0000\u0000\u0000\u02b7\u02bc\u0001"+
		"\u0000\u0000\u0000\u02b8\u02b9\u0005.\u0000\u0000\u02b9\u02bc\u0003\u0002"+
		"\u0001\u0000\u02ba\u02bc\u0005h\u0000\u0000\u02bb\u02a7\u0001\u0000\u0000"+
		"\u0000\u02bb\u02ab\u0001\u0000\u0000\u0000\u02bb\u02b8\u0001\u0000\u0000"+
		"\u0000\u02bb\u02ba\u0001\u0000\u0000\u0000\u02bci\u0001\u0000\u0000\u0000"+
		"\u02bd\u02be\u0005\u0016\u0000\u0000\u02be\u02bf\u0003l6\u0000\u02bf\u02c0"+
		"\u00051\u0000\u0000\u02c0\u02c2\u0005\u0001\u0000\u0000\u02c1\u02c3\u0005"+
		"h\u0000\u0000\u02c2\u02c1\u0001\u0000\u0000\u0000\u02c2\u02c3\u0001\u0000"+
		"\u0000\u0000\u02c3\u02ca\u0001\u0000\u0000\u0000\u02c4\u02c5\u0005\u0016"+
		"\u0000\u0000\u02c5\u02c7\u0005\u0001\u0000\u0000\u02c6\u02c8\u0005h\u0000"+
		"\u0000\u02c7\u02c6\u0001\u0000\u0000\u0000\u02c7\u02c8\u0001\u0000\u0000"+
		"\u0000\u02c8\u02ca\u0001\u0000\u0000\u0000\u02c9\u02bd\u0001\u0000\u0000"+
		"\u0000\u02c9\u02c4\u0001\u0000\u0000\u0000\u02cak\u0001\u0000\u0000\u0000"+
		"\u02cb\u02d1\u0003L&\u0000\u02cc\u02cf\u0005i\u0000\u0000\u02cd\u02d0"+
		"\u0003n7\u0000\u02ce\u02d0\u0003p8\u0000\u02cf\u02cd\u0001\u0000\u0000"+
		"\u0000\u02cf\u02ce\u0001\u0000\u0000\u0000\u02d0\u02d2\u0001\u0000\u0000"+
		"\u0000\u02d1\u02cc\u0001\u0000\u0000\u0000\u02d1\u02d2\u0001\u0000\u0000"+
		"\u0000\u02d2\u02d6\u0001\u0000\u0000\u0000\u02d3\u02d6\u0003n7\u0000\u02d4"+
		"\u02d6\u0003p8\u0000\u02d5\u02cb\u0001\u0000\u0000\u0000\u02d5\u02d3\u0001"+
		"\u0000\u0000\u0000\u02d5\u02d4\u0001\u0000\u0000\u0000\u02d6m\u0001\u0000"+
		"\u0000\u0000\u02d7\u02d8\u0005A\u0000\u0000\u02d8\u02d9\u00052\u0000\u0000"+
		"\u02d9\u02da\u0003L&\u0000\u02dao\u0001\u0000\u0000\u0000\u02db\u02e7"+
		"\u0005f\u0000\u0000\u02dc\u02e1\u0003r9\u0000\u02dd\u02de\u0005i\u0000"+
		"\u0000\u02de\u02e0\u0003r9\u0000\u02df\u02dd\u0001\u0000\u0000\u0000\u02e0"+
		"\u02e3\u0001\u0000\u0000\u0000\u02e1\u02df\u0001\u0000\u0000\u0000\u02e1"+
		"\u02e2\u0001\u0000\u0000\u0000\u02e2\u02e5\u0001\u0000\u0000\u0000\u02e3"+
		"\u02e1\u0001\u0000\u0000\u0000\u02e4\u02e6\u0005i\u0000\u0000\u02e5\u02e4"+
		"\u0001\u0000\u0000\u0000\u02e5\u02e6\u0001\u0000\u0000\u0000\u02e6\u02e8"+
		"\u0001\u0000\u0000\u0000\u02e7\u02dc\u0001\u0000\u0000\u0000\u02e7\u02e8"+
		"\u0001\u0000\u0000\u0000\u02e8\u02e9\u0001\u0000\u0000\u0000\u02e9\u02ea"+
		"\u0005g\u0000\u0000\u02eaq\u0001\u0000\u0000\u0000\u02eb\u02ee\u0003L"+
		"&\u0000\u02ec\u02ed\u00052\u0000\u0000\u02ed\u02ef\u0003L&\u0000\u02ee"+
		"\u02ec\u0001\u0000\u0000\u0000\u02ee\u02ef\u0001\u0000\u0000\u0000\u02ef"+
		"s\u0001\u0000\u0000\u0000\u02f0\u02f1\u0005\u0010\u0000\u0000\u02f1\u02f8"+
		"\u0005\f\u0000\u0000\u02f2\u02f9\u0003X,\u0000\u02f3\u02f9\u0003b1\u0000"+
		"\u02f4\u02f6\u0003z=\u0000\u02f5\u02f7\u0005h\u0000\u0000\u02f6\u02f5"+
		"\u0001\u0000\u0000\u0000\u02f6\u02f7\u0001\u0000\u0000\u0000\u02f7\u02f9"+
		"\u0001\u0000\u0000\u0000\u02f8\u02f2\u0001\u0000\u0000\u0000\u02f8\u02f3"+
		"\u0001\u0000\u0000\u0000\u02f8\u02f4\u0001\u0000\u0000\u0000\u02f9\u0315"+
		"\u0001\u0000\u0000\u0000\u02fa\u02fe\u0005\u0010\u0000\u0000\u02fb\u02ff"+
		"\u0003F#\u0000\u02fc\u02ff\u0003X,\u0000\u02fd\u02ff\u0003b1\u0000\u02fe"+
		"\u02fb\u0001\u0000\u0000\u0000\u02fe\u02fc\u0001\u0000\u0000\u0000\u02fe"+
		"\u02fd\u0001\u0000\u0000\u0000\u02ff\u0315\u0001\u0000\u0000\u0000\u0300"+
		"\u0301\u0005\u0010\u0000\u0000\u0301\u0304\u0005A\u0000\u0000\u0302\u0303"+
		"\u00052\u0000\u0000\u0303\u0305\u0003L&\u0000\u0304\u0302\u0001\u0000"+
		"\u0000\u0000\u0304\u0305\u0001\u0000\u0000\u0000\u0305\u0306\u0001\u0000"+
		"\u0000\u0000\u0306\u0307\u00051\u0000\u0000\u0307\u0309\u0005\u0001\u0000"+
		"\u0000\u0308\u030a\u0005h\u0000\u0000\u0309\u0308\u0001\u0000\u0000\u0000"+
		"\u0309\u030a\u0001\u0000\u0000\u0000\u030a\u0315\u0001\u0000\u0000\u0000"+
		"\u030b\u030c\u0005\u0010\u0000\u0000\u030c\u030f\u0003v;\u0000\u030d\u030e"+
		"\u00051\u0000\u0000\u030e\u0310\u0005\u0001\u0000\u0000\u030f\u030d\u0001"+
		"\u0000\u0000\u0000\u030f\u0310\u0001\u0000\u0000\u0000\u0310\u0312\u0001"+
		"\u0000\u0000\u0000\u0311\u0313\u0005h\u0000\u0000\u0312\u0311\u0001\u0000"+
		"\u0000\u0000\u0312\u0313\u0001\u0000\u0000\u0000\u0313\u0315\u0001\u0000"+
		"\u0000\u0000\u0314\u02f0\u0001\u0000\u0000\u0000\u0314\u02fa\u0001\u0000"+
		"\u0000\u0000\u0314\u0300\u0001\u0000\u0000\u0000\u0314\u030b\u0001\u0000"+
		"\u0000\u0000\u0315u\u0001\u0000\u0000\u0000\u0316\u0322\u0005f\u0000\u0000"+
		"\u0317\u031c\u0003x<\u0000\u0318\u0319\u0005i\u0000\u0000\u0319\u031b"+
		"\u0003x<\u0000\u031a\u0318\u0001\u0000\u0000\u0000\u031b\u031e\u0001\u0000"+
		"\u0000\u0000\u031c\u031a\u0001\u0000\u0000\u0000\u031c\u031d\u0001\u0000"+
		"\u0000\u0000\u031d\u0320\u0001\u0000\u0000\u0000\u031e\u031c\u0001\u0000"+
		"\u0000\u0000\u031f\u0321\u0005i\u0000\u0000\u0320\u031f\u0001\u0000\u0000"+
		"\u0000\u0320\u0321\u0001\u0000\u0000\u0000\u0321\u0323\u0001\u0000\u0000"+
		"\u0000\u0322\u0317\u0001\u0000\u0000\u0000\u0322\u0323\u0001\u0000\u0000"+
		"\u0000\u0323\u0324\u0001\u0000\u0000\u0000\u0324\u0325\u0005g\u0000\u0000"+
		"\u0325w\u0001\u0000\u0000\u0000\u0326\u0329\u0003L&\u0000\u0327\u0328"+
		"\u00052\u0000\u0000\u0328\u032a\u0003L&\u0000\u0329\u0327\u0001\u0000"+
		"\u0000\u0000\u0329\u032a\u0001\u0000\u0000\u0000\u032ay\u0001\u0000\u0000"+
		"\u0000\u032b\u032c\u0006=\uffff\uffff\u0000\u032c\u032d\u0005\u0019\u0000"+
		"\u0000\u032d\u032f\u0003|>\u0000\u032e\u0330\u0003\u0082A\u0000\u032f"+
		"\u032e\u0001\u0000\u0000\u0000\u032f\u0330\u0001\u0000\u0000\u0000\u0330"+
		"\u033d\u0001\u0000\u0000\u0000\u0331\u0332\u0007\u0005\u0000\u0000\u0332"+
		"\u033d\u0003z=\u0011\u0333\u0335\u0005(\u0000\u0000\u0334\u0336\u0005"+
		"A\u0000\u0000\u0335\u0334\u0001\u0000\u0000\u0000\u0335\u0336\u0001\u0000"+
		"\u0000\u0000\u0336\u0338\u0001\u0000\u0000\u0000\u0337\u0339\u0003z=\u0000"+
		"\u0338\u0337\u0001\u0000\u0000\u0000\u0338\u0339\u0001\u0000\u0000\u0000"+
		"\u0339\u033d\u0001\u0000\u0000\u0000\u033a\u033d\u0003\\.\u0000\u033b"+
		"\u033d\u0003\u0080@\u0000\u033c\u032b\u0001\u0000\u0000\u0000\u033c\u0331"+
		"\u0001\u0000\u0000\u0000\u033c\u0333\u0001\u0000\u0000\u0000\u033c\u033a"+
		"\u0001\u0000\u0000\u0000\u033c\u033b\u0001\u0000\u0000\u0000\u033d\u0385"+
		"\u0001\u0000\u0000\u0000\u033e\u033f\n\u0010\u0000\u0000\u033f\u0340\u0005"+
		"Q\u0000\u0000\u0340\u0384\u0003z=\u0010\u0341\u0342\n\u000f\u0000\u0000"+
		"\u0342\u0343\u0007\u0006\u0000\u0000\u0343\u0384\u0003z=\u0010\u0344\u0345"+
		"\n\u000e\u0000\u0000\u0345\u0346\u0007\u0007\u0000\u0000\u0346\u0384\u0003"+
		"z=\u000f\u0347\u0348\n\r\u0000\u0000\u0348\u0349\u0007\b\u0000\u0000\u0349"+
		"\u0384\u0003z=\u000e\u034a\u034b\n\f\u0000\u0000\u034b\u034c\u0007\t\u0000"+
		"\u0000\u034c\u0384\u0003z=\r\u034d\u034e\n\u000b\u0000\u0000\u034e\u034f"+
		"\u0007\n\u0000\u0000\u034f\u0384\u0003z=\f\u0350\u0351\n\n\u0000\u0000"+
		"\u0351\u0352\u0005H\u0000\u0000\u0352\u0384\u0003z=\u000b\u0353\u0354"+
		"\n\t\u0000\u0000\u0354\u0355\u0005J\u0000\u0000\u0355\u0384\u0003z=\n"+
		"\u0356\u0357\n\b\u0000\u0000\u0357\u0358\u0005I\u0000\u0000\u0358\u0384"+
		"\u0003z=\t\u0359\u035a\n\u0007\u0000\u0000\u035a\u035b\u0005D\u0000\u0000"+
		"\u035b\u0384\u0003z=\b\u035c\u035d\n\u0006\u0000\u0000\u035d\u035e\u0007"+
		"\u000b\u0000\u0000\u035e\u0384\u0003z=\u0007\u035f\u0360\n\u0005\u0000"+
		"\u0000\u0360\u0361\u0005l\u0000\u0000\u0361\u0362\u0003z=\u0000\u0362"+
		"\u0363\u0005m\u0000\u0000\u0363\u0364\u0003z=\u0005\u0364\u0384\u0001"+
		"\u0000\u0000\u0000\u0365\u0366\n\u0004\u0000\u0000\u0366\u0367\u0003\u0086"+
		"C\u0000\u0367\u0368\u0003z=\u0004\u0368\u0384\u0001\u0000\u0000\u0000"+
		"\u0369\u036a\n\u001a\u0000\u0000\u036a\u036b\u0005j\u0000\u0000\u036b"+
		"\u0384\u0003~?\u0000\u036c\u036d\n\u0019\u0000\u0000\u036d\u036e\u0005"+
		"`\u0000\u0000\u036e\u0384\u0003~?\u0000\u036f\u0370\n\u0018\u0000\u0000"+
		"\u0370\u0371\u0005`\u0000\u0000\u0371\u0372\u0005d\u0000\u0000\u0372\u0373"+
		"\u0003z=\u0000\u0373\u0374\u0005e\u0000\u0000\u0374\u0384\u0001\u0000"+
		"\u0000\u0000\u0375\u0376\n\u0017\u0000\u0000\u0376\u0377\u0005d\u0000"+
		"\u0000\u0377\u0378\u0003z=\u0000\u0378\u0379\u0005e\u0000\u0000\u0379"+
		"\u0384\u0001\u0000\u0000\u0000\u037a\u037b\n\u0016\u0000\u0000\u037b\u0384"+
		"\u00030\u0018\u0000\u037c\u037d\n\u0014\u0000\u0000\u037d\u037e\u0005"+
		"`\u0000\u0000\u037e\u0384\u0003\u0082A\u0000\u037f\u0380\n\u0013\u0000"+
		"\u0000\u0380\u0384\u0003\u0082A\u0000\u0381\u0382\n\u0012\u0000\u0000"+
		"\u0382\u0384\u0007\f\u0000\u0000\u0383\u033e\u0001\u0000\u0000\u0000\u0383"+
		"\u0341\u0001\u0000\u0000\u0000\u0383\u0344\u0001\u0000\u0000\u0000\u0383"+
		"\u0347\u0001\u0000\u0000\u0000\u0383\u034a\u0001\u0000\u0000\u0000\u0383"+
		"\u034d\u0001\u0000\u0000\u0000\u0383\u0350\u0001\u0000\u0000\u0000\u0383"+
		"\u0353\u0001\u0000\u0000\u0000\u0383\u0356\u0001\u0000\u0000\u0000\u0383"+
		"\u0359\u0001\u0000\u0000\u0000\u0383\u035c\u0001\u0000\u0000\u0000\u0383"+
		"\u035f\u0001\u0000\u0000\u0000\u0383\u0365\u0001\u0000\u0000\u0000\u0383"+
		"\u0369\u0001\u0000\u0000\u0000\u0383\u036c\u0001\u0000\u0000\u0000\u0383"+
		"\u036f\u0001\u0000\u0000\u0000\u0383\u0375\u0001\u0000\u0000\u0000\u0383"+
		"\u037a\u0001\u0000\u0000\u0000\u0383\u037c\u0001\u0000\u0000\u0000\u0383"+
		"\u037f\u0001\u0000\u0000\u0000\u0383\u0381\u0001\u0000\u0000\u0000\u0384"+
		"\u0387\u0001\u0000\u0000\u0000\u0385\u0383\u0001\u0000\u0000\u0000\u0385"+
		"\u0386\u0001\u0000\u0000\u0000\u0386{\u0001\u0000\u0000\u0000\u0387\u0385"+
		"\u0001\u0000\u0000\u0000\u0388\u0389\u0006>\uffff\uffff\u0000\u0389\u038a"+
		"\u0005\u0019\u0000\u0000\u038a\u038c\u0003|>\u0000\u038b\u038d\u0003\u0082"+
		"A\u0000\u038c\u038b\u0001\u0000\u0000\u0000\u038c\u038d\u0001\u0000\u0000"+
		"\u0000\u038d\u0390\u0001\u0000\u0000\u0000\u038e\u0390\u0003\u0080@\u0000"+
		"\u038f\u0388\u0001\u0000\u0000\u0000\u038f\u038e\u0001\u0000\u0000\u0000"+
		"\u0390\u039b\u0001\u0000\u0000\u0000\u0391\u0392\n\u0004\u0000\u0000\u0392"+
		"\u0393\u0005j\u0000\u0000\u0393\u039a\u0003~?\u0000\u0394\u0395\n\u0003"+
		"\u0000\u0000\u0395\u0396\u0005d\u0000\u0000\u0396\u0397\u0003z=\u0000"+
		"\u0397\u0398\u0005e\u0000\u0000\u0398\u039a\u0001\u0000\u0000\u0000\u0399"+
		"\u0391\u0001\u0000\u0000\u0000\u0399\u0394\u0001\u0000\u0000\u0000\u039a"+
		"\u039d\u0001\u0000\u0000\u0000\u039b\u0399\u0001\u0000\u0000\u0000\u039b"+
		"\u039c\u0001\u0000\u0000\u0000\u039c}\u0001\u0000\u0000\u0000\u039d\u039b"+
		"\u0001\u0000\u0000\u0000\u039e\u03c7\u0003L&\u0000\u039f\u03c7\u00053"+
		"\u0000\u0000\u03a0\u03c7\u0005\u0006\u0000\u0000\u03a1\u03c7\u0005\u0007"+
		"\u0000\u0000\u03a2\u03c7\u0005\b\u0000\u0000\u03a3\u03c7\u0005\t\u0000"+
		"\u0000\u03a4\u03c7\u0005\n\u0000\u0000\u03a5\u03c7\u0005\u000b\u0000\u0000"+
		"\u03a6\u03c7\u0005\f\u0000\u0000\u03a7\u03c7\u0005\r\u0000\u0000\u03a8"+
		"\u03c7\u0005\u000e\u0000\u0000\u03a9\u03c7\u0005\u000f\u0000\u0000\u03aa"+
		"\u03c7\u0005\u0010\u0000\u0000\u03ab\u03c7\u0005\u0011\u0000\u0000\u03ac"+
		"\u03c7\u0005\u0012\u0000\u0000\u03ad\u03c7\u0005\u0013\u0000\u0000\u03ae"+
		"\u03c7\u0005\u0014\u0000\u0000\u03af\u03c7\u0005\u0015\u0000\u0000\u03b0"+
		"\u03c7\u0005\u0016\u0000\u0000\u03b1\u03c7\u0005\u0017\u0000\u0000\u03b2"+
		"\u03c7\u0005\u0018\u0000\u0000\u03b3\u03c7\u0005\u0019\u0000\u0000\u03b4"+
		"\u03c7\u0005\u001a\u0000\u0000\u03b5\u03c7\u0005\u001b\u0000\u0000\u03b6"+
		"\u03c7\u0005\u001c\u0000\u0000\u03b7\u03c7\u0005\u001d\u0000\u0000\u03b8"+
		"\u03c7\u0005\u001e\u0000\u0000\u03b9\u03c7\u0005\u001f\u0000\u0000\u03ba"+
		"\u03c7\u0005 \u0000\u0000\u03bb\u03c7\u0005!\u0000\u0000\u03bc\u03c7\u0005"+
		"\"\u0000\u0000\u03bd\u03c7\u0005#\u0000\u0000\u03be\u03c7\u0005$\u0000"+
		"\u0000\u03bf\u03c7\u0005%\u0000\u0000\u03c0\u03c7\u0005&\u0000\u0000\u03c1"+
		"\u03c7\u0005\'\u0000\u0000\u03c2\u03c7\u0005(\u0000\u0000\u03c3\u03c7"+
		"\u0005)\u0000\u0000\u03c4\u03c7\u0005*\u0000\u0000\u03c5\u03c7\u0005+"+
		"\u0000\u0000\u03c6\u039e\u0001\u0000\u0000\u0000\u03c6\u039f\u0001\u0000"+
		"\u0000\u0000\u03c6\u03a0\u0001\u0000\u0000\u0000\u03c6\u03a1\u0001\u0000"+
		"\u0000\u0000\u03c6\u03a2\u0001\u0000\u0000\u0000\u03c6\u03a3\u0001\u0000"+
		"\u0000\u0000\u03c6\u03a4\u0001\u0000\u0000\u0000\u03c6\u03a5\u0001\u0000"+
		"\u0000\u0000\u03c6\u03a6\u0001\u0000\u0000\u0000\u03c6\u03a7\u0001\u0000"+
		"\u0000\u0000\u03c6\u03a8\u0001\u0000\u0000\u0000\u03c6\u03a9\u0001\u0000"+
		"\u0000\u0000\u03c6\u03aa\u0001\u0000\u0000\u0000\u03c6\u03ab\u0001\u0000"+
		"\u0000\u0000\u03c6\u03ac\u0001\u0000\u0000\u0000\u03c6\u03ad\u0001\u0000"+
		"\u0000\u0000\u03c6\u03ae\u0001\u0000\u0000\u0000\u03c6\u03af\u0001\u0000"+
		"\u0000\u0000\u03c6\u03b0\u0001\u0000\u0000\u0000\u03c6\u03b1\u0001\u0000"+
		"\u0000\u0000\u03c6\u03b2\u0001\u0000\u0000\u0000\u03c6\u03b3\u0001\u0000"+
		"\u0000\u0000\u03c6\u03b4\u0001\u0000\u0000\u0000\u03c6\u03b5\u0001\u0000"+
		"\u0000\u0000\u03c6\u03b6\u0001\u0000\u0000\u0000\u03c6\u03b7\u0001\u0000"+
		"\u0000\u0000\u03c6\u03b8\u0001\u0000\u0000\u0000\u03c6\u03b9\u0001\u0000"+
		"\u0000\u0000\u03c6\u03ba\u0001\u0000\u0000\u0000\u03c6\u03bb\u0001\u0000"+
		"\u0000\u0000\u03c6\u03bc\u0001\u0000\u0000\u0000\u03c6\u03bd\u0001\u0000"+
		"\u0000\u0000\u03c6\u03be\u0001\u0000\u0000\u0000\u03c6\u03bf\u0001\u0000"+
		"\u0000\u0000\u03c6\u03c0\u0001\u0000\u0000\u0000\u03c6\u03c1\u0001\u0000"+
		"\u0000\u0000\u03c6\u03c2\u0001\u0000\u0000\u0000\u03c6\u03c3\u0001\u0000"+
		"\u0000\u0000\u03c6\u03c4\u0001\u0000\u0000\u0000\u03c6\u03c5\u0001\u0000"+
		"\u0000\u0000\u03c7\u007f\u0001\u0000\u0000\u0000\u03c8\u03dd\u0005\u001d"+
		"\u0000\u0000\u03c9\u03dd\u0005\u001b\u0000\u0000\u03ca\u03dd\u0003L&\u0000"+
		"\u03cb\u03dd\u0003.\u0017\u0000\u03cc\u03dd\u00030\u0018\u0000\u03cd\u03dd"+
		"\u00032\u0019\u0000\u03ce\u03dd\u00036\u001b\u0000\u03cf\u03dd\u0003Z"+
		"-\u0000\u03d0\u03dd\u0003d2\u0000\u03d1\u03d2\u0005b\u0000\u0000\u03d2"+
		"\u03d7\u0003z=\u0000\u03d3\u03d4\u0005i\u0000\u0000\u03d4\u03d6\u0003"+
		"z=\u0000\u03d5\u03d3\u0001\u0000\u0000\u0000\u03d6\u03d9\u0001\u0000\u0000"+
		"\u0000\u03d7\u03d5\u0001\u0000\u0000\u0000\u03d7\u03d8\u0001\u0000\u0000"+
		"\u0000\u03d8\u03da\u0001\u0000\u0000\u0000\u03d9\u03d7\u0001\u0000\u0000"+
		"\u0000\u03da\u03db\u0005c\u0000\u0000\u03db\u03dd\u0001\u0000\u0000\u0000"+
		"\u03dc\u03c8\u0001\u0000\u0000\u0000\u03dc\u03c9\u0001\u0000\u0000\u0000"+
		"\u03dc\u03ca\u0001\u0000\u0000\u0000\u03dc\u03cb\u0001\u0000\u0000\u0000"+
		"\u03dc\u03cc\u0001\u0000\u0000\u0000\u03dc\u03cd\u0001\u0000\u0000\u0000"+
		"\u03dc\u03ce\u0001\u0000\u0000\u0000\u03dc\u03cf\u0001\u0000\u0000\u0000"+
		"\u03dc\u03d0\u0001\u0000\u0000\u0000\u03dc\u03d1\u0001\u0000\u0000\u0000"+
		"\u03dd\u0081\u0001\u0000\u0000\u0000\u03de\u03ea\u0005b\u0000\u0000\u03df"+
		"\u03e4\u0003\u0084B\u0000\u03e0\u03e1\u0005i\u0000\u0000\u03e1\u03e3\u0003"+
		"\u0084B\u0000\u03e2\u03e0\u0001\u0000\u0000\u0000\u03e3\u03e6\u0001\u0000"+
		"\u0000\u0000\u03e4\u03e2\u0001\u0000\u0000\u0000\u03e4\u03e5\u0001\u0000"+
		"\u0000\u0000\u03e5\u03e8\u0001\u0000\u0000\u0000\u03e6\u03e4\u0001\u0000"+
		"\u0000\u0000\u03e7\u03e9\u0005i\u0000\u0000\u03e8\u03e7\u0001\u0000\u0000"+
		"\u0000\u03e8\u03e9\u0001\u0000\u0000\u0000\u03e9\u03eb\u0001\u0000\u0000"+
		"\u0000\u03ea\u03df\u0001\u0000\u0000\u0000\u03ea\u03eb\u0001\u0000\u0000"+
		"\u0000\u03eb\u03ec\u0001\u0000\u0000\u0000\u03ec\u03ed\u0005c\u0000\u0000"+
		"\u03ed\u0083\u0001\u0000\u0000\u0000\u03ee\u03f0\u0005k\u0000\u0000\u03ef"+
		"\u03ee\u0001\u0000\u0000\u0000\u03ef\u03f0\u0001\u0000\u0000\u0000\u03f0"+
		"\u03f1\u0001\u0000\u0000\u0000\u03f1\u03f2\u0003z=\u0000\u03f2\u0085\u0001"+
		"\u0000\u0000\u0000\u03f3\u03f4\u0007\r\u0000\u0000\u03f4\u0087\u0001\u0000"+
		"\u0000\u0000z\u008b\u0094\u00ab\u00ba\u00be\u00c8\u00ce\u00dc\u00e8\u00ef"+
		"\u00f2\u00fc\u0104\u010e\u011a\u011e\u013c\u0140\u0143\u0148\u014b\u0151"+
		"\u0154\u015a\u015e\u016d\u016f\u0176\u017b\u017f\u0184\u018e\u0192\u0194"+
		"\u01a0\u01b1\u01b7\u01bc\u01c1\u01cb\u01d0\u01d2\u01d4\u01d7\u01dc\u01e5"+
		"\u01e7\u01f2\u01fd\u0202\u0207\u020d\u0211\u0224\u022a\u022e\u0233\u0237"+
		"\u0240\u0246\u024a\u0251\u0255\u0258\u025e\u0264\u0268\u026b\u026e\u0272"+
		"\u027a\u0282\u0289\u028f\u0295\u0299\u02a1\u02a7\u02ab\u02af\u02b3\u02b6"+
		"\u02bb\u02c2\u02c7\u02c9\u02cf\u02d1\u02d5\u02e1\u02e5\u02e7\u02ee\u02f6"+
		"\u02f8\u02fe\u0304\u0309\u030f\u0312\u0314\u031c\u0320\u0322\u0329\u032f"+
		"\u0335\u0338\u033c\u0383\u0385\u038c\u038f\u0399\u039b\u03c6\u03d7\u03dc"+
		"\u03e4\u03e8\u03ea\u03ef";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}