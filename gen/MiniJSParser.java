// Generated from src/MiniJSParser.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class MiniJSParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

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
		RULE_prog = 0, RULE_block = 1, RULE_statement = 2, RULE_emptyStatementRule = 3, 
		RULE_labelledStatementRule = 4, RULE_expressionStatementRule = 5, RULE_eos = 6, 
		RULE_returnStatementRule = 7, RULE_throwStatementRule = 8, RULE_breakStatementRule = 9, 
		RULE_continueStatementRule = 10, RULE_debuggerStatementRule = 11, RULE_ifStatementRule = 12, 
		RULE_switchStatementRule = 13, RULE_caseBlock = 14, RULE_caseClause = 15, 
		RULE_defaultClause = 16, RULE_iterationStatement = 17, RULE_forInit = 18, 
		RULE_forEachTarget = 19, RULE_tryStatementRule = 20, RULE_catchClauseRule = 21, 
		RULE_finallyClauseRule = 22, RULE_literalRule = 23, RULE_moduleSource = 24, 
		RULE_templateLiteralRule = 25, RULE_templatePart = 26, RULE_spreadElementRule = 27, 
		RULE_arrayLiteral = 28, RULE_arraySlot = 29, RULE_arrayElement = 30, RULE_objectLiteral = 31, 
		RULE_propertyDefinition = 32, RULE_propertyName = 33, RULE_reservedWord = 34, 
		RULE_bindingPattern = 35, RULE_bindingSlot = 36, RULE_bindingDefault = 37, 
		RULE_bindingProperty = 38, RULE_objectRest = 39, RULE_variableStatement = 40, 
		RULE_variableDeclaration = 41, RULE_constDeclaration = 42, RULE_identifierRule = 43, 
		RULE_formalParameters = 44, RULE_parameter = 45, RULE_bindingElement = 46, 
		RULE_restParameterRule = 47, RULE_functionBody = 48, RULE_functionDeclarationRule = 49, 
		RULE_functionExpressionRule = 50, RULE_arrowFunction = 51, RULE_arrowParameters = 52, 
		RULE_methodDefinition = 53, RULE_classDeclarationRule = 54, RULE_classExpressionRule = 55, 
		RULE_classBodyRule = 56, RULE_classElement = 57, RULE_importStatement = 58, 
		RULE_importClause = 59, RULE_nameSpaceImport = 60, RULE_namedImports = 61, 
		RULE_importSpecifierRule = 62, RULE_exportStatement = 63, RULE_namedExports = 64, 
		RULE_exportSpecifierRule = 65, RULE_expression = 66, RULE_newCallee = 67, 
		RULE_memberName = 68, RULE_primaryExpression = 69, RULE_arguments = 70, 
		RULE_argument = 71, RULE_assignmentOperator = 72;
	private static String[] makeRuleNames() {
		return new String[] {
			"prog", "block", "statement", "emptyStatementRule", "labelledStatementRule", 
			"expressionStatementRule", "eos", "returnStatementRule", "throwStatementRule", 
			"breakStatementRule", "continueStatementRule", "debuggerStatementRule", 
			"ifStatementRule", "switchStatementRule", "caseBlock", "caseClause", 
			"defaultClause", "iterationStatement", "forInit", "forEachTarget", "tryStatementRule", 
			"catchClauseRule", "finallyClauseRule", "literalRule", "moduleSource", 
			"templateLiteralRule", "templatePart", "spreadElementRule", "arrayLiteral", 
			"arraySlot", "arrayElement", "objectLiteral", "propertyDefinition", "propertyName", 
			"reservedWord", "bindingPattern", "bindingSlot", "bindingDefault", "bindingProperty", 
			"objectRest", "variableStatement", "variableDeclaration", "constDeclaration", 
			"identifierRule", "formalParameters", "parameter", "bindingElement", 
			"restParameterRule", "functionBody", "functionDeclarationRule", "functionExpressionRule", 
			"arrowFunction", "arrowParameters", "methodDefinition", "classDeclarationRule", 
			"classExpressionRule", "classBodyRule", "classElement", "importStatement", 
			"importClause", "nameSpaceImport", "namedImports", "importSpecifierRule", 
			"exportStatement", "namedExports", "exportSpecifierRule", "expression", 
			"newCallee", "memberName", "primaryExpression", "arguments", "argument", 
			"assignmentOperator"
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
	public static class ProgContext extends ParserRuleContext {
		public ProgContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_prog; }
	 
		public ProgContext() { }
		public void copyFrom(ProgContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ProgContext {
		public TerminalNode EOF() { return getToken(MiniJSParser.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ProgContext ctx) { copyFrom(ctx); }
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

	public final ProgContext prog() throws RecognitionException {
		ProgContext _localctx = new ProgContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_prog);
		try {
			int _alt;
			_localctx = new ProgramContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(149);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(146);
					statement();
					}
					} 
				}
				setState(151);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			}
			setState(152);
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
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
	 
		public BlockContext() { }
		public void copyFrom(BlockContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BlockStatementContext extends BlockContext {
		public TerminalNode OPEN_BRACE() { return getToken(MiniJSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(MiniJSParser.CLOSE_BRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public BlockStatementContext(BlockContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterBlockStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitBlockStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitBlockStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_block);
		try {
			int _alt;
			_localctx = new BlockStatementContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(154);
			match(OPEN_BRACE);
			setState(158);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(155);
					statement();
					}
					} 
				}
				setState(160);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			}
			setState(161);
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
		public SwitchStatementRuleContext switchStatementRule() {
			return getRuleContext(SwitchStatementRuleContext.class,0);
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
		public ClassDeclarationRuleContext classDeclarationRule() {
			return getRuleContext(ClassDeclarationRuleContext.class,0);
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
		public TryStatementRuleContext tryStatementRule() {
			return getRuleContext(TryStatementRuleContext.class,0);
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
		public ContinueStatementRuleContext continueStatementRule() {
			return getRuleContext(ContinueStatementRuleContext.class,0);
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
		public IfStatementRuleContext ifStatementRule() {
			return getRuleContext(IfStatementRuleContext.class,0);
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
		public ExpressionStatementRuleContext expressionStatementRule() {
			return getRuleContext(ExpressionStatementRuleContext.class,0);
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
		public BreakStatementRuleContext breakStatementRule() {
			return getRuleContext(BreakStatementRuleContext.class,0);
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
		public DebuggerStatementRuleContext debuggerStatementRule() {
			return getRuleContext(DebuggerStatementRuleContext.class,0);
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
		public FunctionDeclarationRuleContext functionDeclarationRule() {
			return getRuleContext(FunctionDeclarationRuleContext.class,0);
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
		public EmptyStatementRuleContext emptyStatementRule() {
			return getRuleContext(EmptyStatementRuleContext.class,0);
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
		public LabelledStatementRuleContext labelledStatementRule() {
			return getRuleContext(LabelledStatementRuleContext.class,0);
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
		public ReturnStatementRuleContext returnStatementRule() {
			return getRuleContext(ReturnStatementRuleContext.class,0);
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
		public ThrowStatementRuleContext throwStatementRule() {
			return getRuleContext(ThrowStatementRuleContext.class,0);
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
			setState(181);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				_localctx = new BlockStmtContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(163);
				block();
				}
				break;
			case 2:
				_localctx = new VarStmtContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(164);
				variableStatement();
				}
				break;
			case 3:
				_localctx = new FuncDeclStmtContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(165);
				functionDeclarationRule();
				}
				break;
			case 4:
				_localctx = new ClassDeclStmtContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(166);
				classDeclarationRule();
				}
				break;
			case 5:
				_localctx = new ImportStmtContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(167);
				importStatement();
				}
				break;
			case 6:
				_localctx = new ExportStmtContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(168);
				exportStatement();
				}
				break;
			case 7:
				_localctx = new EmptyStmtContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(169);
				emptyStatementRule();
				}
				break;
			case 8:
				_localctx = new LabelledStmtContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(170);
				labelledStatementRule();
				}
				break;
			case 9:
				_localctx = new ExprStmtContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(171);
				expressionStatementRule();
				}
				break;
			case 10:
				_localctx = new IfStmtContext(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(172);
				ifStatementRule();
				}
				break;
			case 11:
				_localctx = new SwitchStmtContext(_localctx);
				enterOuterAlt(_localctx, 11);
				{
				setState(173);
				switchStatementRule();
				}
				break;
			case 12:
				_localctx = new IterStmtContext(_localctx);
				enterOuterAlt(_localctx, 12);
				{
				setState(174);
				iterationStatement();
				}
				break;
			case 13:
				_localctx = new ContinueStmtContext(_localctx);
				enterOuterAlt(_localctx, 13);
				{
				setState(175);
				continueStatementRule();
				}
				break;
			case 14:
				_localctx = new BreakStmtContext(_localctx);
				enterOuterAlt(_localctx, 14);
				{
				setState(176);
				breakStatementRule();
				}
				break;
			case 15:
				_localctx = new ReturnStmtContext(_localctx);
				enterOuterAlt(_localctx, 15);
				{
				setState(177);
				returnStatementRule();
				}
				break;
			case 16:
				_localctx = new ThrowStmtContext(_localctx);
				enterOuterAlt(_localctx, 16);
				{
				setState(178);
				throwStatementRule();
				}
				break;
			case 17:
				_localctx = new TryStmtContext(_localctx);
				enterOuterAlt(_localctx, 17);
				{
				setState(179);
				tryStatementRule();
				}
				break;
			case 18:
				_localctx = new DebuggerStmtContext(_localctx);
				enterOuterAlt(_localctx, 18);
				{
				setState(180);
				debuggerStatementRule();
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
	public static class EmptyStatementRuleContext extends ParserRuleContext {
		public EmptyStatementRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_emptyStatementRule; }
	 
		public EmptyStatementRuleContext() { }
		public void copyFrom(EmptyStatementRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EmptyStatementContext extends EmptyStatementRuleContext {
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public EmptyStatementContext(EmptyStatementRuleContext ctx) { copyFrom(ctx); }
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

	public final EmptyStatementRuleContext emptyStatementRule() throws RecognitionException {
		EmptyStatementRuleContext _localctx = new EmptyStatementRuleContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_emptyStatementRule);
		try {
			_localctx = new EmptyStatementContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(183);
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
	public static class LabelledStatementRuleContext extends ParserRuleContext {
		public LabelledStatementRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_labelledStatementRule; }
	 
		public LabelledStatementRuleContext() { }
		public void copyFrom(LabelledStatementRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LabeledStatementContext extends LabelledStatementRuleContext {
		public IdentifierRuleContext label;
		public StatementContext body;
		public TerminalNode COLON() { return getToken(MiniJSParser.COLON, 0); }
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public LabeledStatementContext(LabelledStatementRuleContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterLabeledStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitLabeledStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitLabeledStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LabelledStatementRuleContext labelledStatementRule() throws RecognitionException {
		LabelledStatementRuleContext _localctx = new LabelledStatementRuleContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_labelledStatementRule);
		try {
			_localctx = new LabeledStatementContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(185);
			((LabeledStatementContext)_localctx).label = identifierRule();
			setState(186);
			match(COLON);
			setState(187);
			((LabeledStatementContext)_localctx).body = statement();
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
	public static class ExpressionStatementRuleContext extends ParserRuleContext {
		public ExpressionStatementRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expressionStatementRule; }
	 
		public ExpressionStatementRuleContext() { }
		public void copyFrom(ExpressionStatementRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionStatementContext extends ExpressionStatementRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public ExpressionStatementContext(ExpressionStatementRuleContext ctx) { copyFrom(ctx); }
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

	public final ExpressionStatementRuleContext expressionStatementRule() throws RecognitionException {
		ExpressionStatementRuleContext _localctx = new ExpressionStatementRuleContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_expressionStatementRule);
		try {
			_localctx = new ExpressionStatementContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(189);
			if (!(
			        _input.LA(1) != OPEN_BRACE
			        && _input.LA(1) != FUNCTION
			        && _input.LA(1) != CLASS
			        && !(_input.LA(1) == ASYNC && _input.LA(2) == FUNCTION)
			      )) throw new FailedPredicateException(this, "\n        _input.LA(1) != OPEN_BRACE\n        && _input.LA(1) != FUNCTION\n        && _input.LA(1) != CLASS\n        && !(_input.LA(1) == ASYNC && _input.LA(2) == FUNCTION)\n      ");
			setState(190);
			expression(0);
			setState(191);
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
			setState(196);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(193);
				match(SEMI_COLON);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(194);
				match(EOF);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(195);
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
	public static class ReturnStatementRuleContext extends ParserRuleContext {
		public ReturnStatementRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnStatementRule; }
	 
		public ReturnStatementRuleContext() { }
		public void copyFrom(ReturnStatementRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ReturnStatementContext extends ReturnStatementRuleContext {
		public TerminalNode RETURN() { return getToken(MiniJSParser.RETURN, 0); }
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ReturnStatementContext(ReturnStatementRuleContext ctx) { copyFrom(ctx); }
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

	public final ReturnStatementRuleContext returnStatementRule() throws RecognitionException {
		ReturnStatementRuleContext _localctx = new ReturnStatementRuleContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_returnStatementRule);
		try {
			_localctx = new ReturnStatementContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(198);
			match(RETURN);
			setState(200);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				{
				setState(199);
				expression(0);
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
	public static class ThrowStatementRuleContext extends ParserRuleContext {
		public ThrowStatementRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_throwStatementRule; }
	 
		public ThrowStatementRuleContext() { }
		public void copyFrom(ThrowStatementRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThrowStatementContext extends ThrowStatementRuleContext {
		public TerminalNode THROW() { return getToken(MiniJSParser.THROW, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public ThrowStatementContext(ThrowStatementRuleContext ctx) { copyFrom(ctx); }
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

	public final ThrowStatementRuleContext throwStatementRule() throws RecognitionException {
		ThrowStatementRuleContext _localctx = new ThrowStatementRuleContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_throwStatementRule);
		try {
			_localctx = new ThrowStatementContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(204);
			match(THROW);
			setState(205);
			expression(0);
			setState(206);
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
	public static class BreakStatementRuleContext extends ParserRuleContext {
		public BreakStatementRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_breakStatementRule; }
	 
		public BreakStatementRuleContext() { }
		public void copyFrom(BreakStatementRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BreakStatementContext extends BreakStatementRuleContext {
		public IdentifierRuleContext label;
		public TerminalNode BREAK() { return getToken(MiniJSParser.BREAK, 0); }
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public BreakStatementContext(BreakStatementRuleContext ctx) { copyFrom(ctx); }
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

	public final BreakStatementRuleContext breakStatementRule() throws RecognitionException {
		BreakStatementRuleContext _localctx = new BreakStatementRuleContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_breakStatementRule);
		try {
			_localctx = new BreakStatementContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(208);
			match(BREAK);
			setState(210);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
			case 1:
				{
				setState(209);
				((BreakStatementContext)_localctx).label = identifierRule();
				}
				break;
			}
			setState(212);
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
	public static class ContinueStatementRuleContext extends ParserRuleContext {
		public ContinueStatementRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_continueStatementRule; }
	 
		public ContinueStatementRuleContext() { }
		public void copyFrom(ContinueStatementRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ContinueStatementContext extends ContinueStatementRuleContext {
		public IdentifierRuleContext label;
		public TerminalNode CONTINUE() { return getToken(MiniJSParser.CONTINUE, 0); }
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public ContinueStatementContext(ContinueStatementRuleContext ctx) { copyFrom(ctx); }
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

	public final ContinueStatementRuleContext continueStatementRule() throws RecognitionException {
		ContinueStatementRuleContext _localctx = new ContinueStatementRuleContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_continueStatementRule);
		try {
			_localctx = new ContinueStatementContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(214);
			match(CONTINUE);
			setState(216);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,6,_ctx) ) {
			case 1:
				{
				setState(215);
				((ContinueStatementContext)_localctx).label = identifierRule();
				}
				break;
			}
			setState(218);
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
	public static class DebuggerStatementRuleContext extends ParserRuleContext {
		public DebuggerStatementRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_debuggerStatementRule; }
	 
		public DebuggerStatementRuleContext() { }
		public void copyFrom(DebuggerStatementRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DebuggerStatementContext extends DebuggerStatementRuleContext {
		public TerminalNode DEBUGGER() { return getToken(MiniJSParser.DEBUGGER, 0); }
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public DebuggerStatementContext(DebuggerStatementRuleContext ctx) { copyFrom(ctx); }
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

	public final DebuggerStatementRuleContext debuggerStatementRule() throws RecognitionException {
		DebuggerStatementRuleContext _localctx = new DebuggerStatementRuleContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_debuggerStatementRule);
		try {
			_localctx = new DebuggerStatementContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(220);
			match(DEBUGGER);
			setState(221);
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
	public static class IfStatementRuleContext extends ParserRuleContext {
		public IfStatementRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStatementRule; }
	 
		public IfStatementRuleContext() { }
		public void copyFrom(IfStatementRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IfStatementContext extends IfStatementRuleContext {
		public ExpressionContext test;
		public StatementContext consequent;
		public StatementContext alternate;
		public TerminalNode IF() { return getToken(MiniJSParser.IF, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public TerminalNode ELSE() { return getToken(MiniJSParser.ELSE, 0); }
		public IfStatementContext(IfStatementRuleContext ctx) { copyFrom(ctx); }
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

	public final IfStatementRuleContext ifStatementRule() throws RecognitionException {
		IfStatementRuleContext _localctx = new IfStatementRuleContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_ifStatementRule);
		try {
			_localctx = new IfStatementContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(223);
			match(IF);
			setState(224);
			match(OPEN_PAREN);
			setState(225);
			((IfStatementContext)_localctx).test = expression(0);
			setState(226);
			match(CLOSE_PAREN);
			setState(227);
			((IfStatementContext)_localctx).consequent = statement();
			setState(230);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
			case 1:
				{
				setState(228);
				match(ELSE);
				setState(229);
				((IfStatementContext)_localctx).alternate = statement();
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
	public static class SwitchStatementRuleContext extends ParserRuleContext {
		public SwitchStatementRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_switchStatementRule; }
	 
		public SwitchStatementRuleContext() { }
		public void copyFrom(SwitchStatementRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SwitchStatementContext extends SwitchStatementRuleContext {
		public ExpressionContext discriminant;
		public TerminalNode SWITCH() { return getToken(MiniJSParser.SWITCH, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public CaseBlockContext caseBlock() {
			return getRuleContext(CaseBlockContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public SwitchStatementContext(SwitchStatementRuleContext ctx) { copyFrom(ctx); }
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

	public final SwitchStatementRuleContext switchStatementRule() throws RecognitionException {
		SwitchStatementRuleContext _localctx = new SwitchStatementRuleContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_switchStatementRule);
		try {
			_localctx = new SwitchStatementContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(232);
			match(SWITCH);
			setState(233);
			match(OPEN_PAREN);
			setState(234);
			((SwitchStatementContext)_localctx).discriminant = expression(0);
			setState(235);
			match(CLOSE_PAREN);
			setState(236);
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
		public CaseBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_caseBlock; }
	 
		public CaseBlockContext() { }
		public void copyFrom(CaseBlockContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SwitchCaseBlockContext extends CaseBlockContext {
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
		public SwitchCaseBlockContext(CaseBlockContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterSwitchCaseBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitSwitchCaseBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitSwitchCaseBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CaseBlockContext caseBlock() throws RecognitionException {
		CaseBlockContext _localctx = new CaseBlockContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_caseBlock);
		int _la;
		try {
			_localctx = new SwitchCaseBlockContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(238);
			match(OPEN_BRACE);
			setState(242);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CASE) {
				{
				{
				setState(239);
				caseClause();
				}
				}
				setState(244);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(252);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DEFAULT) {
				{
				setState(245);
				defaultClause();
				setState(249);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==CASE) {
					{
					{
					setState(246);
					caseClause();
					}
					}
					setState(251);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(254);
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
		public CaseClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_caseClause; }
	 
		public CaseClauseContext() { }
		public void copyFrom(CaseClauseContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SwitchCaseClauseContext extends CaseClauseContext {
		public ExpressionContext test;
		public TerminalNode CASE() { return getToken(MiniJSParser.CASE, 0); }
		public TerminalNode COLON() { return getToken(MiniJSParser.COLON, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public SwitchCaseClauseContext(CaseClauseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterSwitchCaseClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitSwitchCaseClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitSwitchCaseClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CaseClauseContext caseClause() throws RecognitionException {
		CaseClauseContext _localctx = new CaseClauseContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_caseClause);
		try {
			int _alt;
			_localctx = new SwitchCaseClauseContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(256);
			match(CASE);
			setState(257);
			((SwitchCaseClauseContext)_localctx).test = expression(0);
			setState(258);
			match(COLON);
			setState(262);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(259);
					statement();
					}
					} 
				}
				setState(264);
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
		public DefaultClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_defaultClause; }
	 
		public DefaultClauseContext() { }
		public void copyFrom(DefaultClauseContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SwitchDefaultClauseContext extends DefaultClauseContext {
		public TerminalNode DEFAULT() { return getToken(MiniJSParser.DEFAULT, 0); }
		public TerminalNode COLON() { return getToken(MiniJSParser.COLON, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public SwitchDefaultClauseContext(DefaultClauseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterSwitchDefaultClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitSwitchDefaultClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitSwitchDefaultClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DefaultClauseContext defaultClause() throws RecognitionException {
		DefaultClauseContext _localctx = new DefaultClauseContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_defaultClause);
		try {
			int _alt;
			_localctx = new SwitchDefaultClauseContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(265);
			match(DEFAULT);
			setState(266);
			match(COLON);
			setState(270);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(267);
					statement();
					}
					} 
				}
				setState(272);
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
	public static class ForAwaitOfStatementContext extends IterationStatementContext {
		public ForEachTargetContext left;
		public ExpressionContext right;
		public StatementContext body;
		public TerminalNode FOR() { return getToken(MiniJSParser.FOR, 0); }
		public TerminalNode AWAIT() { return getToken(MiniJSParser.AWAIT, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public TerminalNode OF() { return getToken(MiniJSParser.OF, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public ForEachTargetContext forEachTarget() {
			return getRuleContext(ForEachTargetContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public ForAwaitOfStatementContext(IterationStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterForAwaitOfStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitForAwaitOfStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitForAwaitOfStatement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class WhileStatementContext extends IterationStatementContext {
		public ExpressionContext test;
		public StatementContext body;
		public TerminalNode WHILE() { return getToken(MiniJSParser.WHILE, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public WhileStatementContext(IterationStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterWhileStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitWhileStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitWhileStatement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForStatementContext extends IterationStatementContext {
		public ExpressionContext test;
		public ExpressionContext update;
		public StatementContext body;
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
		public ForStatementContext(IterationStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterForStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitForStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitForStatement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DoWhileStatementContext extends IterationStatementContext {
		public StatementContext body;
		public ExpressionContext test;
		public TerminalNode DO() { return getToken(MiniJSParser.DO, 0); }
		public TerminalNode WHILE() { return getToken(MiniJSParser.WHILE, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public DoWhileStatementContext(IterationStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterDoWhileStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitDoWhileStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitDoWhileStatement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForInStatementContext extends IterationStatementContext {
		public ForEachTargetContext left;
		public ExpressionContext right;
		public StatementContext body;
		public TerminalNode FOR() { return getToken(MiniJSParser.FOR, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public TerminalNode IN() { return getToken(MiniJSParser.IN, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public ForEachTargetContext forEachTarget() {
			return getRuleContext(ForEachTargetContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public ForInStatementContext(IterationStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterForInStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitForInStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitForInStatement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForOfStatementContext extends IterationStatementContext {
		public ForEachTargetContext left;
		public ExpressionContext right;
		public StatementContext body;
		public TerminalNode FOR() { return getToken(MiniJSParser.FOR, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public TerminalNode OF() { return getToken(MiniJSParser.OF, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public ForEachTargetContext forEachTarget() {
			return getRuleContext(ForEachTargetContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public ForOfStatementContext(IterationStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterForOfStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitForOfStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitForOfStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IterationStatementContext iterationStatement() throws RecognitionException {
		IterationStatementContext _localctx = new IterationStatementContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_iterationStatement);
		try {
			setState(326);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
			case 1:
				_localctx = new DoWhileStatementContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(273);
				match(DO);
				setState(274);
				((DoWhileStatementContext)_localctx).body = statement();
				setState(275);
				match(WHILE);
				setState(276);
				match(OPEN_PAREN);
				setState(277);
				((DoWhileStatementContext)_localctx).test = expression(0);
				setState(278);
				match(CLOSE_PAREN);
				setState(280);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
				case 1:
					{
					setState(279);
					match(SEMI_COLON);
					}
					break;
				}
				}
				break;
			case 2:
				_localctx = new WhileStatementContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(282);
				match(WHILE);
				setState(283);
				match(OPEN_PAREN);
				setState(284);
				((WhileStatementContext)_localctx).test = expression(0);
				setState(285);
				match(CLOSE_PAREN);
				setState(286);
				((WhileStatementContext)_localctx).body = statement();
				}
				break;
			case 3:
				_localctx = new ForStatementContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(288);
				match(FOR);
				setState(289);
				match(OPEN_PAREN);
				setState(290);
				forInit();
				setState(292);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
				case 1:
					{
					setState(291);
					((ForStatementContext)_localctx).test = expression(0);
					}
					break;
				}
				setState(294);
				match(SEMI_COLON);
				setState(296);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,15,_ctx) ) {
				case 1:
					{
					setState(295);
					((ForStatementContext)_localctx).update = expression(0);
					}
					break;
				}
				setState(298);
				match(CLOSE_PAREN);
				setState(299);
				((ForStatementContext)_localctx).body = statement();
				}
				break;
			case 4:
				_localctx = new ForInStatementContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(301);
				match(FOR);
				setState(302);
				match(OPEN_PAREN);
				setState(303);
				((ForInStatementContext)_localctx).left = forEachTarget();
				setState(304);
				match(IN);
				setState(305);
				((ForInStatementContext)_localctx).right = expression(0);
				setState(306);
				match(CLOSE_PAREN);
				setState(307);
				((ForInStatementContext)_localctx).body = statement();
				}
				break;
			case 5:
				_localctx = new ForOfStatementContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(309);
				match(FOR);
				setState(310);
				match(OPEN_PAREN);
				setState(311);
				((ForOfStatementContext)_localctx).left = forEachTarget();
				setState(312);
				match(OF);
				setState(313);
				((ForOfStatementContext)_localctx).right = expression(0);
				setState(314);
				match(CLOSE_PAREN);
				setState(315);
				((ForOfStatementContext)_localctx).body = statement();
				}
				break;
			case 6:
				_localctx = new ForAwaitOfStatementContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(317);
				match(FOR);
				setState(318);
				match(AWAIT);
				setState(319);
				match(OPEN_PAREN);
				setState(320);
				((ForAwaitOfStatementContext)_localctx).left = forEachTarget();
				setState(321);
				match(OF);
				setState(322);
				((ForAwaitOfStatementContext)_localctx).right = expression(0);
				setState(323);
				match(CLOSE_PAREN);
				setState(324);
				((ForAwaitOfStatementContext)_localctx).body = statement();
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
		public ForInitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forInit; }
	 
		public ForInitContext() { }
		public void copyFrom(ForInitContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForInitExprContext extends ForInitContext {
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ForInitExprContext(ForInitContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterForInitExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitForInitExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitForInitExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForInitVarContext extends ForInitContext {
		public VariableStatementContext variableStatement() {
			return getRuleContext(VariableStatementContext.class,0);
		}
		public ForInitVarContext(ForInitContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterForInitVar(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitForInitVar(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitForInitVar(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForInitContext forInit() throws RecognitionException {
		ForInitContext _localctx = new ForInitContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_forInit);
		try {
			setState(333);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,18,_ctx) ) {
			case 1:
				_localctx = new ForInitVarContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(328);
				variableStatement();
				}
				break;
			case 2:
				_localctx = new ForInitExprContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(330);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
				case 1:
					{
					setState(329);
					expression(0);
					}
					break;
				}
				setState(332);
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
	public static class ForEachTargetContext extends ParserRuleContext {
		public ForEachTargetContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forEachTarget; }
	 
		public ForEachTargetContext() { }
		public void copyFrom(ForEachTargetContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForEachVarDeclContext extends ForEachTargetContext {
		public Token kind;
		public TerminalNode VAR() { return getToken(MiniJSParser.VAR, 0); }
		public TerminalNode LET() { return getToken(MiniJSParser.LET, 0); }
		public TerminalNode CONST() { return getToken(MiniJSParser.CONST, 0); }
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public BindingPatternContext bindingPattern() {
			return getRuleContext(BindingPatternContext.class,0);
		}
		public ForEachVarDeclContext(ForEachTargetContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterForEachVarDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitForEachVarDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitForEachVarDecl(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForEachExprContext extends ForEachTargetContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ForEachExprContext(ForEachTargetContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterForEachExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitForEachExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitForEachExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForEachTargetContext forEachTarget() throws RecognitionException {
		ForEachTargetContext _localctx = new ForEachTargetContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_forEachTarget);
		int _la;
		try {
			setState(341);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,20,_ctx) ) {
			case 1:
				_localctx = new ForEachVarDeclContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(335);
				((ForEachVarDeclContext)_localctx).kind = _input.LT(1);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 2207613191168L) != 0)) ) {
					((ForEachVarDeclContext)_localctx).kind = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(338);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
				case 1:
					{
					setState(336);
					identifierRule();
					}
					break;
				case 2:
					{
					setState(337);
					bindingPattern();
					}
					break;
				}
				}
				break;
			case 2:
				_localctx = new ForEachExprContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(340);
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
	public static class TryStatementRuleContext extends ParserRuleContext {
		public TryStatementRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tryStatementRule; }
	 
		public TryStatementRuleContext() { }
		public void copyFrom(TryStatementRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TryStatementContext extends TryStatementRuleContext {
		public TerminalNode TRY() { return getToken(MiniJSParser.TRY, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public CatchClauseRuleContext catchClauseRule() {
			return getRuleContext(CatchClauseRuleContext.class,0);
		}
		public FinallyClauseRuleContext finallyClauseRule() {
			return getRuleContext(FinallyClauseRuleContext.class,0);
		}
		public TryStatementContext(TryStatementRuleContext ctx) { copyFrom(ctx); }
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

	public final TryStatementRuleContext tryStatementRule() throws RecognitionException {
		TryStatementRuleContext _localctx = new TryStatementRuleContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_tryStatementRule);
		try {
			_localctx = new TryStatementContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(343);
			match(TRY);
			setState(344);
			block();
			setState(350);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CATCH:
				{
				setState(345);
				catchClauseRule();
				setState(347);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,21,_ctx) ) {
				case 1:
					{
					setState(346);
					finallyClauseRule();
					}
					break;
				}
				}
				break;
			case FINALLY:
				{
				setState(349);
				finallyClauseRule();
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
	public static class CatchClauseRuleContext extends ParserRuleContext {
		public CatchClauseRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_catchClauseRule; }
	 
		public CatchClauseRuleContext() { }
		public void copyFrom(CatchClauseRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CatchClauseContext extends CatchClauseRuleContext {
		public TerminalNode CATCH() { return getToken(MiniJSParser.CATCH, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public BindingPatternContext bindingPattern() {
			return getRuleContext(BindingPatternContext.class,0);
		}
		public CatchClauseContext(CatchClauseRuleContext ctx) { copyFrom(ctx); }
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

	public final CatchClauseRuleContext catchClauseRule() throws RecognitionException {
		CatchClauseRuleContext _localctx = new CatchClauseRuleContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_catchClauseRule);
		int _la;
		try {
			_localctx = new CatchClauseContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(352);
			match(CATCH);
			setState(360);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==OPEN_PAREN) {
				{
				setState(353);
				match(OPEN_PAREN);
				setState(356);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,23,_ctx) ) {
				case 1:
					{
					setState(354);
					identifierRule();
					}
					break;
				case 2:
					{
					setState(355);
					bindingPattern();
					}
					break;
				}
				setState(358);
				match(CLOSE_PAREN);
				}
			}

			setState(362);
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
	public static class FinallyClauseRuleContext extends ParserRuleContext {
		public FinallyClauseRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_finallyClauseRule; }
	 
		public FinallyClauseRuleContext() { }
		public void copyFrom(FinallyClauseRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FinallyClauseContext extends FinallyClauseRuleContext {
		public TerminalNode FINALLY() { return getToken(MiniJSParser.FINALLY, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public FinallyClauseContext(FinallyClauseRuleContext ctx) { copyFrom(ctx); }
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

	public final FinallyClauseRuleContext finallyClauseRule() throws RecognitionException {
		FinallyClauseRuleContext _localctx = new FinallyClauseRuleContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_finallyClauseRule);
		try {
			_localctx = new FinallyClauseContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(364);
			match(FINALLY);
			setState(365);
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
	public static class LiteralRuleContext extends ParserRuleContext {
		public LiteralRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_literalRule; }
	 
		public LiteralRuleContext() { }
		public void copyFrom(LiteralRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LiteralContext extends LiteralRuleContext {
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
		public LiteralContext(LiteralRuleContext ctx) { copyFrom(ctx); }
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

	public final LiteralRuleContext literalRule() throws RecognitionException {
		LiteralRuleContext _localctx = new LiteralRuleContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_literalRule);
		int _la;
		try {
			_localctx = new LiteralContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(367);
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
	public static class ModuleSourceContext extends ParserRuleContext {
		public ModuleSourceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_moduleSource; }
	 
		public ModuleSourceContext() { }
		public void copyFrom(ModuleSourceContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ModuleSourceLiteralContext extends ModuleSourceContext {
		public TerminalNode STRING() { return getToken(MiniJSParser.STRING, 0); }
		public ModuleSourceLiteralContext(ModuleSourceContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterModuleSourceLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitModuleSourceLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitModuleSourceLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ModuleSourceContext moduleSource() throws RecognitionException {
		ModuleSourceContext _localctx = new ModuleSourceContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_moduleSource);
		try {
			_localctx = new ModuleSourceLiteralContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(369);
			match(STRING);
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
	public static class TemplateLiteralRuleContext extends ParserRuleContext {
		public TemplateLiteralRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_templateLiteralRule; }
	 
		public TemplateLiteralRuleContext() { }
		public void copyFrom(TemplateLiteralRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TemplateLiteralContext extends TemplateLiteralRuleContext {
		public TerminalNode TEMPLATE_START() { return getToken(MiniJSParser.TEMPLATE_START, 0); }
		public TerminalNode TEMPLATE_END() { return getToken(MiniJSParser.TEMPLATE_END, 0); }
		public List<TemplatePartContext> templatePart() {
			return getRuleContexts(TemplatePartContext.class);
		}
		public TemplatePartContext templatePart(int i) {
			return getRuleContext(TemplatePartContext.class,i);
		}
		public TemplateLiteralContext(TemplateLiteralRuleContext ctx) { copyFrom(ctx); }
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

	public final TemplateLiteralRuleContext templateLiteralRule() throws RecognitionException {
		TemplateLiteralRuleContext _localctx = new TemplateLiteralRuleContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_templateLiteralRule);
		int _la;
		try {
			_localctx = new TemplateLiteralContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(371);
			match(TEMPLATE_START);
			setState(375);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==TEMPLATE_CHUNK || _la==TEMPLATE_EXPR_START) {
				{
				{
				setState(372);
				templatePart();
				}
				}
				setState(377);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(378);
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
	public static class TemplatePartContext extends ParserRuleContext {
		public TemplatePartContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_templatePart; }
	 
		public TemplatePartContext() { }
		public void copyFrom(TemplatePartContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TemplateExprPartContext extends TemplatePartContext {
		public TerminalNode TEMPLATE_EXPR_START() { return getToken(MiniJSParser.TEMPLATE_EXPR_START, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_BRACE() { return getToken(MiniJSParser.CLOSE_BRACE, 0); }
		public TemplateExprPartContext(TemplatePartContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterTemplateExprPart(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitTemplateExprPart(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitTemplateExprPart(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TemplateChunkPartContext extends TemplatePartContext {
		public TerminalNode TEMPLATE_CHUNK() { return getToken(MiniJSParser.TEMPLATE_CHUNK, 0); }
		public TemplateChunkPartContext(TemplatePartContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterTemplateChunkPart(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitTemplateChunkPart(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitTemplateChunkPart(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplatePartContext templatePart() throws RecognitionException {
		TemplatePartContext _localctx = new TemplatePartContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_templatePart);
		try {
			setState(385);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TEMPLATE_CHUNK:
				_localctx = new TemplateChunkPartContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(380);
				match(TEMPLATE_CHUNK);
				}
				break;
			case TEMPLATE_EXPR_START:
				_localctx = new TemplateExprPartContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(381);
				match(TEMPLATE_EXPR_START);
				setState(382);
				expression(0);
				setState(383);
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
	public static class SpreadElementRuleContext extends ParserRuleContext {
		public SpreadElementRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_spreadElementRule; }
	 
		public SpreadElementRuleContext() { }
		public void copyFrom(SpreadElementRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SpreadElementContext extends SpreadElementRuleContext {
		public TerminalNode ELLIPSIS() { return getToken(MiniJSParser.ELLIPSIS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public SpreadElementContext(SpreadElementRuleContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterSpreadElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitSpreadElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitSpreadElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SpreadElementRuleContext spreadElementRule() throws RecognitionException {
		SpreadElementRuleContext _localctx = new SpreadElementRuleContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_spreadElementRule);
		try {
			_localctx = new SpreadElementContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(387);
			match(ELLIPSIS);
			setState(388);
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
	public static class ArrayLiteralContext extends ParserRuleContext {
		public ArrayLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayLiteral; }
	 
		public ArrayLiteralContext() { }
		public void copyFrom(ArrayLiteralContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayExpressionContext extends ArrayLiteralContext {
		public TerminalNode OPEN_BRACKET() { return getToken(MiniJSParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(MiniJSParser.CLOSE_BRACKET, 0); }
		public List<ArraySlotContext> arraySlot() {
			return getRuleContexts(ArraySlotContext.class);
		}
		public ArraySlotContext arraySlot(int i) {
			return getRuleContext(ArraySlotContext.class,i);
		}
		public ArrayElementContext arrayElement() {
			return getRuleContext(ArrayElementContext.class,0);
		}
		public ArrayExpressionContext(ArrayLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterArrayExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitArrayExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitArrayExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayLiteralContext arrayLiteral() throws RecognitionException {
		ArrayLiteralContext _localctx = new ArrayLiteralContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_arrayLiteral);
		try {
			int _alt;
			_localctx = new ArrayExpressionContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(390);
			match(OPEN_BRACKET);
			setState(394);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,27,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(391);
					arraySlot();
					}
					} 
				}
				setState(396);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,27,_ctx);
			}
			setState(398);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,28,_ctx) ) {
			case 1:
				{
				setState(397);
				arrayElement();
				}
				break;
			}
			setState(400);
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
	public static class ArraySlotContext extends ParserRuleContext {
		public ArraySlotContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arraySlot; }
	 
		public ArraySlotContext() { }
		public void copyFrom(ArraySlotContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayElementSlotContext extends ArraySlotContext {
		public TerminalNode COMMA() { return getToken(MiniJSParser.COMMA, 0); }
		public ArrayElementContext arrayElement() {
			return getRuleContext(ArrayElementContext.class,0);
		}
		public ArrayElementSlotContext(ArraySlotContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterArrayElementSlot(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitArrayElementSlot(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitArrayElementSlot(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArraySlotContext arraySlot() throws RecognitionException {
		ArraySlotContext _localctx = new ArraySlotContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_arraySlot);
		try {
			_localctx = new ArrayElementSlotContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(403);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,29,_ctx) ) {
			case 1:
				{
				setState(402);
				arrayElement();
				}
				break;
			}
			setState(405);
			match(COMMA);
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
		public ArrayElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayElement; }
	 
		public ArrayElementContext() { }
		public void copyFrom(ArrayElementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NormalArrayElemContext extends ArrayElementContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public NormalArrayElemContext(ArrayElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterNormalArrayElem(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitNormalArrayElem(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitNormalArrayElem(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SpreadArrayElemContext extends ArrayElementContext {
		public SpreadElementRuleContext spreadElementRule() {
			return getRuleContext(SpreadElementRuleContext.class,0);
		}
		public SpreadArrayElemContext(ArrayElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterSpreadArrayElem(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitSpreadArrayElem(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitSpreadArrayElem(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayElementContext arrayElement() throws RecognitionException {
		ArrayElementContext _localctx = new ArrayElementContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_arrayElement);
		try {
			setState(409);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,30,_ctx) ) {
			case 1:
				_localctx = new SpreadArrayElemContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(407);
				spreadElementRule();
				}
				break;
			case 2:
				_localctx = new NormalArrayElemContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(408);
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
	public static class ObjectLiteralContext extends ParserRuleContext {
		public ObjectLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectLiteral; }
	 
		public ObjectLiteralContext() { }
		public void copyFrom(ObjectLiteralContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectExpressionContext extends ObjectLiteralContext {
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
		public ObjectExpressionContext(ObjectLiteralContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterObjectExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitObjectExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitObjectExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectLiteralContext objectLiteral() throws RecognitionException {
		ObjectLiteralContext _localctx = new ObjectLiteralContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_objectLiteral);
		int _la;
		try {
			int _alt;
			_localctx = new ObjectExpressionContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(411);
			match(OPEN_BRACE);
			setState(423);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,33,_ctx) ) {
			case 1:
				{
				setState(412);
				propertyDefinition();
				setState(417);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,31,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(413);
						match(COMMA);
						setState(414);
						propertyDefinition();
						}
						} 
					}
					setState(419);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,31,_ctx);
				}
				setState(421);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(420);
					match(COMMA);
					}
				}

				}
				break;
			}
			setState(425);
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
		public PropertyDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propertyDefinition; }
	 
		public PropertyDefinitionContext() { }
		public void copyFrom(PropertyDefinitionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ShorthandPropertyContext extends PropertyDefinitionContext {
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public ShorthandPropertyContext(PropertyDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterShorthandProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitShorthandProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitShorthandProperty(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SpreadPropertyContext extends PropertyDefinitionContext {
		public SpreadElementRuleContext spreadElementRule() {
			return getRuleContext(SpreadElementRuleContext.class,0);
		}
		public SpreadPropertyContext(PropertyDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterSpreadProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitSpreadProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitSpreadProperty(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MethodPropertyContext extends PropertyDefinitionContext {
		public MethodDefinitionContext methodDefinition() {
			return getRuleContext(MethodDefinitionContext.class,0);
		}
		public MethodPropertyContext(PropertyDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterMethodProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitMethodProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitMethodProperty(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class KeyValuePropertyContext extends PropertyDefinitionContext {
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public TerminalNode COLON() { return getToken(MiniJSParser.COLON, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public KeyValuePropertyContext(PropertyDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterKeyValueProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitKeyValueProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitKeyValueProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyDefinitionContext propertyDefinition() throws RecognitionException {
		PropertyDefinitionContext _localctx = new PropertyDefinitionContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_propertyDefinition);
		try {
			setState(434);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,34,_ctx) ) {
			case 1:
				_localctx = new KeyValuePropertyContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(427);
				propertyName();
				setState(428);
				match(COLON);
				setState(429);
				expression(0);
				}
				break;
			case 2:
				_localctx = new MethodPropertyContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(431);
				methodDefinition();
				}
				break;
			case 3:
				_localctx = new ShorthandPropertyContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(432);
				identifierRule();
				}
				break;
			case 4:
				_localctx = new SpreadPropertyContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(433);
				spreadElementRule();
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
		public PropertyNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propertyName; }
	 
		public PropertyNameContext() { }
		public void copyFrom(PropertyNameContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierPropertyNameContext extends PropertyNameContext {
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public IdentifierPropertyNameContext(PropertyNameContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterIdentifierPropertyName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitIdentifierPropertyName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitIdentifierPropertyName(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LiteralPropertyNameContext extends PropertyNameContext {
		public TerminalNode STRING() { return getToken(MiniJSParser.STRING, 0); }
		public TerminalNode INTEGER() { return getToken(MiniJSParser.INTEGER, 0); }
		public TerminalNode FLOAT() { return getToken(MiniJSParser.FLOAT, 0); }
		public TerminalNode HEX_NUMBER() { return getToken(MiniJSParser.HEX_NUMBER, 0); }
		public TerminalNode OCTAL_NUMBER() { return getToken(MiniJSParser.OCTAL_NUMBER, 0); }
		public TerminalNode BINARY_NUMBER() { return getToken(MiniJSParser.BINARY_NUMBER, 0); }
		public TerminalNode BIGINT() { return getToken(MiniJSParser.BIGINT, 0); }
		public TerminalNode BOOLEAN() { return getToken(MiniJSParser.BOOLEAN, 0); }
		public TerminalNode NULL() { return getToken(MiniJSParser.NULL, 0); }
		public LiteralPropertyNameContext(PropertyNameContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterLiteralPropertyName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitLiteralPropertyName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitLiteralPropertyName(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ReservedPropertyNameContext extends PropertyNameContext {
		public ReservedWordContext reservedWord() {
			return getRuleContext(ReservedWordContext.class,0);
		}
		public ReservedPropertyNameContext(PropertyNameContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterReservedPropertyName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitReservedPropertyName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitReservedPropertyName(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ComputedPropertyNameContext extends PropertyNameContext {
		public TerminalNode OPEN_BRACKET() { return getToken(MiniJSParser.OPEN_BRACKET, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(MiniJSParser.CLOSE_BRACKET, 0); }
		public ComputedPropertyNameContext(PropertyNameContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterComputedPropertyName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitComputedPropertyName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitComputedPropertyName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyNameContext propertyName() throws RecognitionException {
		PropertyNameContext _localctx = new PropertyNameContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_propertyName);
		int _la;
		try {
			setState(443);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,35,_ctx) ) {
			case 1:
				_localctx = new IdentifierPropertyNameContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(436);
				identifierRule();
				}
				break;
			case 2:
				_localctx = new ReservedPropertyNameContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(437);
				reservedWord();
				}
				break;
			case 3:
				_localctx = new LiteralPropertyNameContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(438);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 13194139533314L) != 0) || ((((_la - 110)) & ~0x3f) == 0 && ((1L << (_la - 110)) & 663L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			case 4:
				_localctx = new ComputedPropertyNameContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(439);
				match(OPEN_BRACKET);
				setState(440);
				expression(0);
				setState(441);
				match(CLOSE_BRACKET);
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
		enterRule(_localctx, 68, RULE_reservedWord);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(445);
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
		public BindingPatternContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bindingPattern; }
	 
		public BindingPatternContext() { }
		public void copyFrom(BindingPatternContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayPatternContext extends BindingPatternContext {
		public TerminalNode OPEN_BRACKET() { return getToken(MiniJSParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(MiniJSParser.CLOSE_BRACKET, 0); }
		public List<BindingSlotContext> bindingSlot() {
			return getRuleContexts(BindingSlotContext.class);
		}
		public BindingSlotContext bindingSlot(int i) {
			return getRuleContext(BindingSlotContext.class,i);
		}
		public BindingDefaultContext bindingDefault() {
			return getRuleContext(BindingDefaultContext.class,0);
		}
		public RestParameterRuleContext restParameterRule() {
			return getRuleContext(RestParameterRuleContext.class,0);
		}
		public ArrayPatternContext(BindingPatternContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterArrayPattern(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitArrayPattern(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitArrayPattern(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectPatternContext extends BindingPatternContext {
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
		public List<TerminalNode> COMMA() { return getTokens(MiniJSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MiniJSParser.COMMA, i);
		}
		public ObjectPatternContext(BindingPatternContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterObjectPattern(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitObjectPattern(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitObjectPattern(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BindingPatternContext bindingPattern() throws RecognitionException {
		BindingPatternContext _localctx = new BindingPatternContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_bindingPattern);
		int _la;
		try {
			int _alt;
			setState(478);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case OPEN_BRACKET:
				_localctx = new ArrayPatternContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(447);
				match(OPEN_BRACKET);
				setState(451);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,36,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(448);
						bindingSlot();
						}
						} 
					}
					setState(453);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,36,_ctx);
				}
				setState(456);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,37,_ctx) ) {
				case 1:
					{
					setState(454);
					bindingDefault();
					}
					break;
				case 2:
					{
					setState(455);
					restParameterRule();
					}
					break;
				}
				setState(458);
				match(CLOSE_BRACKET);
				}
				break;
			case OPEN_BRACE:
				_localctx = new ObjectPatternContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(459);
				match(OPEN_BRACE);
				setState(475);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,41,_ctx) ) {
				case 1:
					{
					setState(460);
					objectRest();
					}
					break;
				case 2:
					{
					setState(461);
					bindingProperty();
					setState(466);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,38,_ctx);
					while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1 ) {
							{
							{
							setState(462);
							match(COMMA);
							setState(463);
							bindingProperty();
							}
							} 
						}
						setState(468);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,38,_ctx);
					}
					setState(473);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==COMMA) {
						{
						setState(469);
						match(COMMA);
						setState(471);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (_la==ELLIPSIS) {
							{
							setState(470);
							objectRest();
							}
						}

						}
					}

					}
					break;
				}
				setState(477);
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
	public static class BindingSlotContext extends ParserRuleContext {
		public BindingSlotContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bindingSlot; }
	 
		public BindingSlotContext() { }
		public void copyFrom(BindingSlotContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BindingElementSlotContext extends BindingSlotContext {
		public TerminalNode COMMA() { return getToken(MiniJSParser.COMMA, 0); }
		public BindingDefaultContext bindingDefault() {
			return getRuleContext(BindingDefaultContext.class,0);
		}
		public BindingElementSlotContext(BindingSlotContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterBindingElementSlot(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitBindingElementSlot(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitBindingElementSlot(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BindingSlotContext bindingSlot() throws RecognitionException {
		BindingSlotContext _localctx = new BindingSlotContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_bindingSlot);
		try {
			_localctx = new BindingElementSlotContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(481);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,43,_ctx) ) {
			case 1:
				{
				setState(480);
				bindingDefault();
				}
				break;
			}
			setState(483);
			match(COMMA);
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
		public BindingDefaultContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bindingDefault; }
	 
		public BindingDefaultContext() { }
		public void copyFrom(BindingDefaultContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BindingDefaultElemContext extends BindingDefaultContext {
		public BindingElementContext bindingElement() {
			return getRuleContext(BindingElementContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(MiniJSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public BindingDefaultElemContext(BindingDefaultContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterBindingDefaultElem(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitBindingDefaultElem(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitBindingDefaultElem(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BindingDefaultContext bindingDefault() throws RecognitionException {
		BindingDefaultContext _localctx = new BindingDefaultContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_bindingDefault);
		int _la;
		try {
			_localctx = new BindingDefaultElemContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(485);
			bindingElement();
			setState(488);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASSIGN) {
				{
				setState(486);
				match(ASSIGN);
				setState(487);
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
		public BindingPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bindingProperty; }
	 
		public BindingPropertyContext() { }
		public void copyFrom(BindingPropertyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ShorthandBindingPropertyContext extends BindingPropertyContext {
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(MiniJSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ShorthandBindingPropertyContext(BindingPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterShorthandBindingProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitShorthandBindingProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitShorthandBindingProperty(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class KeyValueBindingPropertyContext extends BindingPropertyContext {
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public TerminalNode COLON() { return getToken(MiniJSParser.COLON, 0); }
		public BindingDefaultContext bindingDefault() {
			return getRuleContext(BindingDefaultContext.class,0);
		}
		public KeyValueBindingPropertyContext(BindingPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterKeyValueBindingProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitKeyValueBindingProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitKeyValueBindingProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BindingPropertyContext bindingProperty() throws RecognitionException {
		BindingPropertyContext _localctx = new BindingPropertyContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_bindingProperty);
		int _la;
		try {
			setState(499);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,46,_ctx) ) {
			case 1:
				_localctx = new KeyValueBindingPropertyContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(490);
				propertyName();
				setState(491);
				match(COLON);
				setState(492);
				bindingDefault();
				}
				break;
			case 2:
				_localctx = new ShorthandBindingPropertyContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(494);
				identifierRule();
				setState(497);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ASSIGN) {
					{
					setState(495);
					match(ASSIGN);
					setState(496);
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
		public ObjectRestContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectRest; }
	 
		public ObjectRestContext() { }
		public void copyFrom(ObjectRestContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectRestElemContext extends ObjectRestContext {
		public TerminalNode ELLIPSIS() { return getToken(MiniJSParser.ELLIPSIS, 0); }
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public ObjectRestElemContext(ObjectRestContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterObjectRestElem(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitObjectRestElem(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitObjectRestElem(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectRestContext objectRest() throws RecognitionException {
		ObjectRestContext _localctx = new ObjectRestContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_objectRest);
		try {
			_localctx = new ObjectRestElemContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(501);
			match(ELLIPSIS);
			setState(502);
			identifierRule();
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
		public VariableStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableStatement; }
	 
		public VariableStatementContext() { }
		public void copyFrom(VariableStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VarLetDeclarationContext extends VariableStatementContext {
		public Token kind;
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
		public VarLetDeclarationContext(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterVarLetDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitVarLetDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitVarLetDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ConstVariableDeclarationContext extends VariableStatementContext {
		public Token kind;
		public List<ConstDeclarationContext> constDeclaration() {
			return getRuleContexts(ConstDeclarationContext.class);
		}
		public ConstDeclarationContext constDeclaration(int i) {
			return getRuleContext(ConstDeclarationContext.class,i);
		}
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public TerminalNode CONST() { return getToken(MiniJSParser.CONST, 0); }
		public List<TerminalNode> COMMA() { return getTokens(MiniJSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MiniJSParser.COMMA, i);
		}
		public ConstVariableDeclarationContext(VariableStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterConstVariableDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitConstVariableDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitConstVariableDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableStatementContext variableStatement() throws RecognitionException {
		VariableStatementContext _localctx = new VariableStatementContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_variableStatement);
		int _la;
		try {
			int _alt;
			setState(526);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case VAR:
			case LET:
				_localctx = new VarLetDeclarationContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(504);
				((VarLetDeclarationContext)_localctx).kind = _input.LT(1);
				_la = _input.LA(1);
				if ( !(_la==VAR || _la==LET) ) {
					((VarLetDeclarationContext)_localctx).kind = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(505);
				variableDeclaration();
				setState(510);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,47,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(506);
						match(COMMA);
						setState(507);
						variableDeclaration();
						}
						} 
					}
					setState(512);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,47,_ctx);
				}
				setState(513);
				eos();
				}
				break;
			case CONST:
				_localctx = new ConstVariableDeclarationContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(515);
				((ConstVariableDeclarationContext)_localctx).kind = match(CONST);
				setState(516);
				constDeclaration();
				setState(521);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,48,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(517);
						match(COMMA);
						setState(518);
						constDeclaration();
						}
						} 
					}
					setState(523);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,48,_ctx);
				}
				setState(524);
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
		public VariableDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDeclaration; }
	 
		public VariableDeclarationContext() { }
		public void copyFrom(VariableDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdVariableDeclaratorContext extends VariableDeclarationContext {
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(MiniJSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public IdVariableDeclaratorContext(VariableDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterIdVariableDeclarator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitIdVariableDeclarator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitIdVariableDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PatternVariableDeclaratorContext extends VariableDeclarationContext {
		public BindingPatternContext bindingPattern() {
			return getRuleContext(BindingPatternContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(MiniJSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public PatternVariableDeclaratorContext(VariableDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterPatternVariableDeclarator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitPatternVariableDeclarator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitPatternVariableDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDeclarationContext variableDeclaration() throws RecognitionException {
		VariableDeclarationContext _localctx = new VariableDeclarationContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_variableDeclaration);
		try {
			setState(537);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,51,_ctx) ) {
			case 1:
				_localctx = new IdVariableDeclaratorContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(528);
				identifierRule();
				setState(531);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,50,_ctx) ) {
				case 1:
					{
					setState(529);
					match(ASSIGN);
					setState(530);
					expression(0);
					}
					break;
				}
				}
				break;
			case 2:
				_localctx = new PatternVariableDeclaratorContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(533);
				bindingPattern();
				setState(534);
				match(ASSIGN);
				setState(535);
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
	public static class ConstDeclarationContext extends ParserRuleContext {
		public ConstDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constDeclaration; }
	 
		public ConstDeclarationContext() { }
		public void copyFrom(ConstDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ConstVariableDeclaratorContext extends ConstDeclarationContext {
		public TerminalNode ASSIGN() { return getToken(MiniJSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public BindingPatternContext bindingPattern() {
			return getRuleContext(BindingPatternContext.class,0);
		}
		public ConstVariableDeclaratorContext(ConstDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterConstVariableDeclarator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitConstVariableDeclarator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitConstVariableDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConstDeclarationContext constDeclaration() throws RecognitionException {
		ConstDeclarationContext _localctx = new ConstDeclarationContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_constDeclaration);
		try {
			_localctx = new ConstVariableDeclaratorContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(541);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,52,_ctx) ) {
			case 1:
				{
				setState(539);
				identifierRule();
				}
				break;
			case 2:
				{
				setState(540);
				bindingPattern();
				}
				break;
			}
			setState(543);
			match(ASSIGN);
			setState(544);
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
	public static class IdentifierRuleContext extends ParserRuleContext {
		public IdentifierRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_identifierRule; }
	 
		public IdentifierRuleContext() { }
		public void copyFrom(IdentifierRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierContext extends IdentifierRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(MiniJSParser.IDENTIFIER, 0); }
		public TerminalNode ASYNC() { return getToken(MiniJSParser.ASYNC, 0); }
		public TerminalNode OF() { return getToken(MiniJSParser.OF, 0); }
		public TerminalNode STATIC() { return getToken(MiniJSParser.STATIC, 0); }
		public TerminalNode GET() { return getToken(MiniJSParser.GET, 0); }
		public TerminalNode SET() { return getToken(MiniJSParser.SET, 0); }
		public TerminalNode FROM() { return getToken(MiniJSParser.FROM, 0); }
		public TerminalNode AS() { return getToken(MiniJSParser.AS, 0); }
		public IdentifierContext(IdentifierRuleContext ctx) { copyFrom(ctx); }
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

	public final IdentifierRuleContext identifierRule() throws RecognitionException {
		IdentifierRuleContext _localctx = new IdentifierRuleContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_identifierRule);
		try {
			setState(555);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,53,_ctx) ) {
			case 1:
				_localctx = new IdentifierContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(546);
				match(IDENTIFIER);
				}
				break;
			case 2:
				_localctx = new IdentifierContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(547);
				if (!(_input.LA(2) != FUNCTION)) throw new FailedPredicateException(this, "_input.LA(2) != FUNCTION");
				setState(548);
				match(ASYNC);
				}
				break;
			case 3:
				_localctx = new IdentifierContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(549);
				match(OF);
				}
				break;
			case 4:
				_localctx = new IdentifierContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(550);
				match(STATIC);
				}
				break;
			case 5:
				_localctx = new IdentifierContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(551);
				match(GET);
				}
				break;
			case 6:
				_localctx = new IdentifierContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(552);
				match(SET);
				}
				break;
			case 7:
				_localctx = new IdentifierContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(553);
				match(FROM);
				}
				break;
			case 8:
				_localctx = new IdentifierContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(554);
				match(AS);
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
	public static class FormalParametersContext extends ParserRuleContext {
		public FormalParametersContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_formalParameters; }
	 
		public FormalParametersContext() { }
		public void copyFrom(FormalParametersContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class RestOnlyFormalParamsContext extends FormalParametersContext {
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public RestParameterRuleContext restParameterRule() {
			return getRuleContext(RestParameterRuleContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public RestOnlyFormalParamsContext(FormalParametersContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterRestOnlyFormalParams(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitRestOnlyFormalParams(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitRestOnlyFormalParams(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EmptyFormalParamsContext extends FormalParametersContext {
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public EmptyFormalParamsContext(FormalParametersContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterEmptyFormalParams(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitEmptyFormalParams(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitEmptyFormalParams(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ListFormalParamsContext extends FormalParametersContext {
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public List<TerminalNode> COMMA() { return getTokens(MiniJSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MiniJSParser.COMMA, i);
		}
		public RestParameterRuleContext restParameterRule() {
			return getRuleContext(RestParameterRuleContext.class,0);
		}
		public ListFormalParamsContext(FormalParametersContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterListFormalParams(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitListFormalParams(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitListFormalParams(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FormalParametersContext formalParameters() throws RecognitionException {
		FormalParametersContext _localctx = new FormalParametersContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_formalParameters);
		try {
			int _alt;
			setState(579);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,56,_ctx) ) {
			case 1:
				_localctx = new EmptyFormalParamsContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(557);
				match(OPEN_PAREN);
				setState(558);
				match(CLOSE_PAREN);
				}
				break;
			case 2:
				_localctx = new RestOnlyFormalParamsContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(559);
				match(OPEN_PAREN);
				setState(560);
				restParameterRule();
				setState(561);
				match(CLOSE_PAREN);
				}
				break;
			case 3:
				_localctx = new ListFormalParamsContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(563);
				match(OPEN_PAREN);
				setState(564);
				parameter();
				setState(569);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,54,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(565);
						match(COMMA);
						setState(566);
						parameter();
						}
						} 
					}
					setState(571);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,54,_ctx);
				}
				setState(575);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,55,_ctx) ) {
				case 1:
					{
					setState(572);
					match(COMMA);
					setState(573);
					restParameterRule();
					}
					break;
				case 2:
					{
					setState(574);
					match(COMMA);
					}
					break;
				}
				setState(577);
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
		public ParameterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameter; }
	 
		public ParameterContext() { }
		public void copyFrom(ParameterContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FormalParameterContext extends ParameterContext {
		public BindingDefaultContext bindingDefault() {
			return getRuleContext(BindingDefaultContext.class,0);
		}
		public FormalParameterContext(ParameterContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterFormalParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitFormalParameter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitFormalParameter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterContext parameter() throws RecognitionException {
		ParameterContext _localctx = new ParameterContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_parameter);
		try {
			_localctx = new FormalParameterContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(581);
			bindingDefault();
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
		public BindingElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bindingElement; }
	 
		public BindingElementContext() { }
		public void copyFrom(BindingElementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdBindingElementContext extends BindingElementContext {
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public IdBindingElementContext(BindingElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterIdBindingElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitIdBindingElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitIdBindingElement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PatternBindingElementContext extends BindingElementContext {
		public BindingPatternContext bindingPattern() {
			return getRuleContext(BindingPatternContext.class,0);
		}
		public PatternBindingElementContext(BindingElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterPatternBindingElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitPatternBindingElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitPatternBindingElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BindingElementContext bindingElement() throws RecognitionException {
		BindingElementContext _localctx = new BindingElementContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_bindingElement);
		try {
			setState(585);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,57,_ctx) ) {
			case 1:
				_localctx = new IdBindingElementContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(583);
				identifierRule();
				}
				break;
			case 2:
				_localctx = new PatternBindingElementContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(584);
				bindingPattern();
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
	public static class RestParameterRuleContext extends ParserRuleContext {
		public RestParameterRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_restParameterRule; }
	 
		public RestParameterRuleContext() { }
		public void copyFrom(RestParameterRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class RestElementContext extends RestParameterRuleContext {
		public TerminalNode ELLIPSIS() { return getToken(MiniJSParser.ELLIPSIS, 0); }
		public BindingElementContext bindingElement() {
			return getRuleContext(BindingElementContext.class,0);
		}
		public RestElementContext(RestParameterRuleContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterRestElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitRestElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitRestElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RestParameterRuleContext restParameterRule() throws RecognitionException {
		RestParameterRuleContext _localctx = new RestParameterRuleContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_restParameterRule);
		try {
			_localctx = new RestElementContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(587);
			match(ELLIPSIS);
			setState(588);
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
		public FunctionBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionBody; }
	 
		public FunctionBodyContext() { }
		public void copyFrom(FunctionBodyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionBlockBodyContext extends FunctionBodyContext {
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public FunctionBlockBodyContext(FunctionBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterFunctionBlockBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitFunctionBlockBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitFunctionBlockBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionBodyContext functionBody() throws RecognitionException {
		FunctionBodyContext _localctx = new FunctionBodyContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_functionBody);
		try {
			_localctx = new FunctionBlockBodyContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(590);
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
	public static class FunctionDeclarationRuleContext extends ParserRuleContext {
		public FunctionDeclarationRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionDeclarationRule; }
	 
		public FunctionDeclarationRuleContext() { }
		public void copyFrom(FunctionDeclarationRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDeclarationContext extends FunctionDeclarationRuleContext {
		public TerminalNode FUNCTION() { return getToken(MiniJSParser.FUNCTION, 0); }
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public FormalParametersContext formalParameters() {
			return getRuleContext(FormalParametersContext.class,0);
		}
		public FunctionBodyContext functionBody() {
			return getRuleContext(FunctionBodyContext.class,0);
		}
		public TerminalNode ASYNC() { return getToken(MiniJSParser.ASYNC, 0); }
		public TerminalNode MULTIPLY() { return getToken(MiniJSParser.MULTIPLY, 0); }
		public FunctionDeclarationContext(FunctionDeclarationRuleContext ctx) { copyFrom(ctx); }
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

	public final FunctionDeclarationRuleContext functionDeclarationRule() throws RecognitionException {
		FunctionDeclarationRuleContext _localctx = new FunctionDeclarationRuleContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_functionDeclarationRule);
		int _la;
		try {
			_localctx = new FunctionDeclarationContext(_localctx);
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
			switch ( getInterpreter().adaptivePredict(_input,59,_ctx) ) {
			case 1:
				{
				setState(596);
				match(MULTIPLY);
				}
				break;
			}
			setState(599);
			identifierRule();
			setState(600);
			formalParameters();
			setState(601);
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
	public static class FunctionExpressionRuleContext extends ParserRuleContext {
		public FunctionExpressionRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionExpressionRule; }
	 
		public FunctionExpressionRuleContext() { }
		public void copyFrom(FunctionExpressionRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionExpressionContext extends FunctionExpressionRuleContext {
		public TerminalNode FUNCTION() { return getToken(MiniJSParser.FUNCTION, 0); }
		public FormalParametersContext formalParameters() {
			return getRuleContext(FormalParametersContext.class,0);
		}
		public FunctionBodyContext functionBody() {
			return getRuleContext(FunctionBodyContext.class,0);
		}
		public TerminalNode ASYNC() { return getToken(MiniJSParser.ASYNC, 0); }
		public TerminalNode MULTIPLY() { return getToken(MiniJSParser.MULTIPLY, 0); }
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public FunctionExpressionContext(FunctionExpressionRuleContext ctx) { copyFrom(ctx); }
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

	public final FunctionExpressionRuleContext functionExpressionRule() throws RecognitionException {
		FunctionExpressionRuleContext _localctx = new FunctionExpressionRuleContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_functionExpressionRule);
		int _la;
		try {
			_localctx = new FunctionExpressionContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(604);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASYNC) {
				{
				setState(603);
				match(ASYNC);
				}
			}

			setState(606);
			match(FUNCTION);
			setState(608);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,61,_ctx) ) {
			case 1:
				{
				setState(607);
				match(MULTIPLY);
				}
				break;
			}
			setState(611);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,62,_ctx) ) {
			case 1:
				{
				setState(610);
				identifierRule();
				}
				break;
			}
			setState(613);
			formalParameters();
			setState(614);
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
		public ArrowFunctionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrowFunction; }
	 
		public ArrowFunctionContext() { }
		public void copyFrom(ArrowFunctionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrowFunctionExpressionContext extends ArrowFunctionContext {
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
		public ArrowFunctionExpressionContext(ArrowFunctionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterArrowFunctionExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitArrowFunctionExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitArrowFunctionExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrowFunctionContext arrowFunction() throws RecognitionException {
		ArrowFunctionContext _localctx = new ArrowFunctionContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_arrowFunction);
		try {
			_localctx = new ArrowFunctionExpressionContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(616);
			if (!(_input.LA(1) != ASYNC || _input.LA(2) != FUNCTION)) throw new FailedPredicateException(this, "_input.LA(1) != ASYNC || _input.LA(2) != FUNCTION");
			setState(618);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,63,_ctx) ) {
			case 1:
				{
				setState(617);
				match(ASYNC);
				}
				break;
			}
			setState(620);
			arrowParameters();
			setState(621);
			match(ARROW);
			setState(624);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,64,_ctx) ) {
			case 1:
				{
				setState(622);
				functionBody();
				}
				break;
			case 2:
				{
				setState(623);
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
		public ArrowParametersContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrowParameters; }
	 
		public ArrowParametersContext() { }
		public void copyFrom(ArrowParametersContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SingleIdArrowParamContext extends ArrowParametersContext {
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public SingleIdArrowParamContext(ArrowParametersContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterSingleIdArrowParam(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitSingleIdArrowParam(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitSingleIdArrowParam(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ParenArrowParamsContext extends ArrowParametersContext {
		public FormalParametersContext formalParameters() {
			return getRuleContext(FormalParametersContext.class,0);
		}
		public ParenArrowParamsContext(ArrowParametersContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterParenArrowParams(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitParenArrowParams(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitParenArrowParams(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrowParametersContext arrowParameters() throws RecognitionException {
		ArrowParametersContext _localctx = new ArrowParametersContext(_ctx, getState());
		enterRule(_localctx, 104, RULE_arrowParameters);
		try {
			setState(628);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,65,_ctx) ) {
			case 1:
				_localctx = new ParenArrowParamsContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(626);
				formalParameters();
				}
				break;
			case 2:
				_localctx = new SingleIdArrowParamContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(627);
				identifierRule();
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
	public static class MethodDefinitionContext extends ParserRuleContext {
		public MethodDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodDefinition; }
	 
		public MethodDefinitionContext() { }
		public void copyFrom(MethodDefinitionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class GetterMethodDefContext extends MethodDefinitionContext {
		public TerminalNode GET() { return getToken(MiniJSParser.GET, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public FunctionBodyContext functionBody() {
			return getRuleContext(FunctionBodyContext.class,0);
		}
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public TerminalNode PRIVATE_IDENTIFIER() { return getToken(MiniJSParser.PRIVATE_IDENTIFIER, 0); }
		public GetterMethodDefContext(MethodDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterGetterMethodDef(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitGetterMethodDef(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitGetterMethodDef(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SetterMethodDefContext extends MethodDefinitionContext {
		public TerminalNode SET() { return getToken(MiniJSParser.SET, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(MiniJSParser.OPEN_PAREN, 0); }
		public BindingElementContext bindingElement() {
			return getRuleContext(BindingElementContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(MiniJSParser.CLOSE_PAREN, 0); }
		public FunctionBodyContext functionBody() {
			return getRuleContext(FunctionBodyContext.class,0);
		}
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public TerminalNode PRIVATE_IDENTIFIER() { return getToken(MiniJSParser.PRIVATE_IDENTIFIER, 0); }
		public SetterMethodDefContext(MethodDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterSetterMethodDef(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitSetterMethodDef(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitSetterMethodDef(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class RegularMethodDefContext extends MethodDefinitionContext {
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
		public RegularMethodDefContext(MethodDefinitionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterRegularMethodDef(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitRegularMethodDef(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitRegularMethodDef(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodDefinitionContext methodDefinition() throws RecognitionException {
		MethodDefinitionContext _localctx = new MethodDefinitionContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_methodDefinition);
		try {
			setState(661);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,71,_ctx) ) {
			case 1:
				_localctx = new RegularMethodDefContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(631);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,66,_ctx) ) {
				case 1:
					{
					setState(630);
					match(ASYNC);
					}
					break;
				}
				setState(634);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,67,_ctx) ) {
				case 1:
					{
					setState(633);
					match(MULTIPLY);
					}
					break;
				}
				setState(638);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,68,_ctx) ) {
				case 1:
					{
					setState(636);
					propertyName();
					}
					break;
				case 2:
					{
					setState(637);
					match(PRIVATE_IDENTIFIER);
					}
					break;
				}
				setState(640);
				formalParameters();
				setState(641);
				functionBody();
				}
				break;
			case 2:
				_localctx = new GetterMethodDefContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(643);
				match(GET);
				setState(646);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,69,_ctx) ) {
				case 1:
					{
					setState(644);
					propertyName();
					}
					break;
				case 2:
					{
					setState(645);
					match(PRIVATE_IDENTIFIER);
					}
					break;
				}
				setState(648);
				match(OPEN_PAREN);
				setState(649);
				match(CLOSE_PAREN);
				setState(650);
				functionBody();
				}
				break;
			case 3:
				_localctx = new SetterMethodDefContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(651);
				match(SET);
				setState(654);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,70,_ctx) ) {
				case 1:
					{
					setState(652);
					propertyName();
					}
					break;
				case 2:
					{
					setState(653);
					match(PRIVATE_IDENTIFIER);
					}
					break;
				}
				setState(656);
				match(OPEN_PAREN);
				setState(657);
				bindingElement();
				setState(658);
				match(CLOSE_PAREN);
				setState(659);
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
	public static class ClassDeclarationRuleContext extends ParserRuleContext {
		public ClassDeclarationRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classDeclarationRule; }
	 
		public ClassDeclarationRuleContext() { }
		public void copyFrom(ClassDeclarationRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassDeclarationContext extends ClassDeclarationRuleContext {
		public ExpressionContext superClass;
		public TerminalNode CLASS() { return getToken(MiniJSParser.CLASS, 0); }
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public ClassBodyRuleContext classBodyRule() {
			return getRuleContext(ClassBodyRuleContext.class,0);
		}
		public TerminalNode EXTENDS() { return getToken(MiniJSParser.EXTENDS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ClassDeclarationContext(ClassDeclarationRuleContext ctx) { copyFrom(ctx); }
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

	public final ClassDeclarationRuleContext classDeclarationRule() throws RecognitionException {
		ClassDeclarationRuleContext _localctx = new ClassDeclarationRuleContext(_ctx, getState());
		enterRule(_localctx, 108, RULE_classDeclarationRule);
		int _la;
		try {
			_localctx = new ClassDeclarationContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(663);
			match(CLASS);
			setState(664);
			identifierRule();
			setState(667);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXTENDS) {
				{
				setState(665);
				match(EXTENDS);
				setState(666);
				((ClassDeclarationContext)_localctx).superClass = expression(0);
				}
			}

			setState(669);
			classBodyRule();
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
	public static class ClassExpressionRuleContext extends ParserRuleContext {
		public ClassExpressionRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classExpressionRule; }
	 
		public ClassExpressionRuleContext() { }
		public void copyFrom(ClassExpressionRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassExpressionContext extends ClassExpressionRuleContext {
		public ExpressionContext superClass;
		public TerminalNode CLASS() { return getToken(MiniJSParser.CLASS, 0); }
		public ClassBodyRuleContext classBodyRule() {
			return getRuleContext(ClassBodyRuleContext.class,0);
		}
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public TerminalNode EXTENDS() { return getToken(MiniJSParser.EXTENDS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ClassExpressionContext(ClassExpressionRuleContext ctx) { copyFrom(ctx); }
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

	public final ClassExpressionRuleContext classExpressionRule() throws RecognitionException {
		ClassExpressionRuleContext _localctx = new ClassExpressionRuleContext(_ctx, getState());
		enterRule(_localctx, 110, RULE_classExpressionRule);
		int _la;
		try {
			_localctx = new ClassExpressionContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(671);
			match(CLASS);
			setState(673);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,73,_ctx) ) {
			case 1:
				{
				setState(672);
				identifierRule();
				}
				break;
			}
			setState(677);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXTENDS) {
				{
				setState(675);
				match(EXTENDS);
				setState(676);
				((ClassExpressionContext)_localctx).superClass = expression(0);
				}
			}

			setState(679);
			classBodyRule();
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
	public static class ClassBodyRuleContext extends ParserRuleContext {
		public ClassBodyRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classBodyRule; }
	 
		public ClassBodyRuleContext() { }
		public void copyFrom(ClassBodyRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassBodyContext extends ClassBodyRuleContext {
		public TerminalNode OPEN_BRACE() { return getToken(MiniJSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(MiniJSParser.CLOSE_BRACE, 0); }
		public List<ClassElementContext> classElement() {
			return getRuleContexts(ClassElementContext.class);
		}
		public ClassElementContext classElement(int i) {
			return getRuleContext(ClassElementContext.class,i);
		}
		public ClassBodyContext(ClassBodyRuleContext ctx) { copyFrom(ctx); }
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

	public final ClassBodyRuleContext classBodyRule() throws RecognitionException {
		ClassBodyRuleContext _localctx = new ClassBodyRuleContext(_ctx, getState());
		enterRule(_localctx, 112, RULE_classBodyRule);
		try {
			int _alt;
			_localctx = new ClassBodyContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(681);
			match(OPEN_BRACE);
			setState(685);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,75,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(682);
					classElement();
					}
					} 
				}
				setState(687);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,75,_ctx);
			}
			setState(688);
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
		public ClassElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classElement; }
	 
		public ClassElementContext() { }
		public void copyFrom(ClassElementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassEmptyElemContext extends ClassElementContext {
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public ClassEmptyElemContext(ClassElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterClassEmptyElem(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitClassEmptyElem(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitClassEmptyElem(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassFieldElemContext extends ClassElementContext {
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public TerminalNode PRIVATE_IDENTIFIER() { return getToken(MiniJSParser.PRIVATE_IDENTIFIER, 0); }
		public TerminalNode STATIC() { return getToken(MiniJSParser.STATIC, 0); }
		public TerminalNode ASSIGN() { return getToken(MiniJSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public ClassFieldElemContext(ClassElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterClassFieldElem(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitClassFieldElem(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitClassFieldElem(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassMethodElemContext extends ClassElementContext {
		public MethodDefinitionContext methodDefinition() {
			return getRuleContext(MethodDefinitionContext.class,0);
		}
		public TerminalNode STATIC() { return getToken(MiniJSParser.STATIC, 0); }
		public ClassMethodElemContext(ClassElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterClassMethodElem(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitClassMethodElem(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitClassMethodElem(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassStaticBlockElemContext extends ClassElementContext {
		public TerminalNode STATIC() { return getToken(MiniJSParser.STATIC, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public ClassStaticBlockElemContext(ClassElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterClassStaticBlockElem(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitClassStaticBlockElem(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitClassStaticBlockElem(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassElementContext classElement() throws RecognitionException {
		ClassElementContext _localctx = new ClassElementContext(_ctx, getState());
		enterRule(_localctx, 114, RULE_classElement);
		try {
			setState(711);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,81,_ctx) ) {
			case 1:
				_localctx = new ClassMethodElemContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(691);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,76,_ctx) ) {
				case 1:
					{
					setState(690);
					match(STATIC);
					}
					break;
				}
				setState(693);
				methodDefinition();
				}
				break;
			case 2:
				_localctx = new ClassFieldElemContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(695);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,77,_ctx) ) {
				case 1:
					{
					setState(694);
					match(STATIC);
					}
					break;
				}
				setState(699);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,78,_ctx) ) {
				case 1:
					{
					setState(697);
					propertyName();
					}
					break;
				case 2:
					{
					setState(698);
					match(PRIVATE_IDENTIFIER);
					}
					break;
				}
				setState(703);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,79,_ctx) ) {
				case 1:
					{
					setState(701);
					match(ASSIGN);
					setState(702);
					expression(0);
					}
					break;
				}
				setState(706);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,80,_ctx) ) {
				case 1:
					{
					setState(705);
					match(SEMI_COLON);
					}
					break;
				}
				}
				break;
			case 3:
				_localctx = new ClassStaticBlockElemContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(708);
				match(STATIC);
				setState(709);
				block();
				}
				break;
			case 4:
				_localctx = new ClassEmptyElemContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(710);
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
		public ImportStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importStatement; }
	 
		public ImportStatementContext() { }
		public void copyFrom(ImportStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImportDeclarationContext extends ImportStatementContext {
		public ModuleSourceContext source;
		public TerminalNode IMPORT() { return getToken(MiniJSParser.IMPORT, 0); }
		public ImportClauseContext importClause() {
			return getRuleContext(ImportClauseContext.class,0);
		}
		public TerminalNode FROM() { return getToken(MiniJSParser.FROM, 0); }
		public ModuleSourceContext moduleSource() {
			return getRuleContext(ModuleSourceContext.class,0);
		}
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public ImportDeclarationContext(ImportStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterImportDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitImportDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitImportDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SideEffectImportDeclarationContext extends ImportStatementContext {
		public ModuleSourceContext source;
		public TerminalNode IMPORT() { return getToken(MiniJSParser.IMPORT, 0); }
		public ModuleSourceContext moduleSource() {
			return getRuleContext(ModuleSourceContext.class,0);
		}
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public SideEffectImportDeclarationContext(ImportStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterSideEffectImportDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitSideEffectImportDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitSideEffectImportDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportStatementContext importStatement() throws RecognitionException {
		ImportStatementContext _localctx = new ImportStatementContext(_ctx, getState());
		enterRule(_localctx, 116, RULE_importStatement);
		try {
			setState(725);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,84,_ctx) ) {
			case 1:
				_localctx = new ImportDeclarationContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(713);
				match(IMPORT);
				setState(714);
				importClause();
				setState(715);
				match(FROM);
				setState(716);
				((ImportDeclarationContext)_localctx).source = moduleSource();
				setState(718);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,82,_ctx) ) {
				case 1:
					{
					setState(717);
					match(SEMI_COLON);
					}
					break;
				}
				}
				break;
			case 2:
				_localctx = new SideEffectImportDeclarationContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(720);
				match(IMPORT);
				setState(721);
				((SideEffectImportDeclarationContext)_localctx).source = moduleSource();
				setState(723);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,83,_ctx) ) {
				case 1:
					{
					setState(722);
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
		public ImportClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importClause; }
	 
		public ImportClauseContext() { }
		public void copyFrom(ImportClauseContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NamespaceOnlyImportClauseContext extends ImportClauseContext {
		public NameSpaceImportContext nameSpaceImport() {
			return getRuleContext(NameSpaceImportContext.class,0);
		}
		public NamespaceOnlyImportClauseContext(ImportClauseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterNamespaceOnlyImportClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitNamespaceOnlyImportClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitNamespaceOnlyImportClause(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NamedOnlyImportClauseContext extends ImportClauseContext {
		public NamedImportsContext namedImports() {
			return getRuleContext(NamedImportsContext.class,0);
		}
		public NamedOnlyImportClauseContext(ImportClauseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterNamedOnlyImportClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitNamedOnlyImportClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitNamedOnlyImportClause(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DefaultImportClauseContext extends ImportClauseContext {
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(MiniJSParser.COMMA, 0); }
		public NameSpaceImportContext nameSpaceImport() {
			return getRuleContext(NameSpaceImportContext.class,0);
		}
		public NamedImportsContext namedImports() {
			return getRuleContext(NamedImportsContext.class,0);
		}
		public DefaultImportClauseContext(ImportClauseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterDefaultImportClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitDefaultImportClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitDefaultImportClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportClauseContext importClause() throws RecognitionException {
		ImportClauseContext _localctx = new ImportClauseContext(_ctx, getState());
		enterRule(_localctx, 118, RULE_importClause);
		int _la;
		try {
			setState(737);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,87,_ctx) ) {
			case 1:
				_localctx = new DefaultImportClauseContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(727);
				identifierRule();
				setState(733);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(728);
					match(COMMA);
					setState(731);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case MULTIPLY:
						{
						setState(729);
						nameSpaceImport();
						}
						break;
					case OPEN_BRACE:
						{
						setState(730);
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
			case 2:
				_localctx = new NamespaceOnlyImportClauseContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(735);
				nameSpaceImport();
				}
				break;
			case 3:
				_localctx = new NamedOnlyImportClauseContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(736);
				namedImports();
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
	public static class NameSpaceImportContext extends ParserRuleContext {
		public NameSpaceImportContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_nameSpaceImport; }
	 
		public NameSpaceImportContext() { }
		public void copyFrom(NameSpaceImportContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImportNamespaceSpecifierContext extends NameSpaceImportContext {
		public TerminalNode MULTIPLY() { return getToken(MiniJSParser.MULTIPLY, 0); }
		public TerminalNode AS() { return getToken(MiniJSParser.AS, 0); }
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public ImportNamespaceSpecifierContext(NameSpaceImportContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterImportNamespaceSpecifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitImportNamespaceSpecifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitImportNamespaceSpecifier(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NameSpaceImportContext nameSpaceImport() throws RecognitionException {
		NameSpaceImportContext _localctx = new NameSpaceImportContext(_ctx, getState());
		enterRule(_localctx, 120, RULE_nameSpaceImport);
		try {
			_localctx = new ImportNamespaceSpecifierContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(739);
			match(MULTIPLY);
			setState(740);
			match(AS);
			setState(741);
			identifierRule();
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
		public NamedImportsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_namedImports; }
	 
		public NamedImportsContext() { }
		public void copyFrom(NamedImportsContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NamedImportsListContext extends NamedImportsContext {
		public TerminalNode OPEN_BRACE() { return getToken(MiniJSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(MiniJSParser.CLOSE_BRACE, 0); }
		public List<ImportSpecifierRuleContext> importSpecifierRule() {
			return getRuleContexts(ImportSpecifierRuleContext.class);
		}
		public ImportSpecifierRuleContext importSpecifierRule(int i) {
			return getRuleContext(ImportSpecifierRuleContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(MiniJSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MiniJSParser.COMMA, i);
		}
		public NamedImportsListContext(NamedImportsContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterNamedImportsList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitNamedImportsList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitNamedImportsList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NamedImportsContext namedImports() throws RecognitionException {
		NamedImportsContext _localctx = new NamedImportsContext(_ctx, getState());
		enterRule(_localctx, 122, RULE_namedImports);
		int _la;
		try {
			int _alt;
			_localctx = new NamedImportsListContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(743);
			match(OPEN_BRACE);
			setState(755);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,90,_ctx) ) {
			case 1:
				{
				setState(744);
				importSpecifierRule();
				setState(749);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,88,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(745);
						match(COMMA);
						setState(746);
						importSpecifierRule();
						}
						} 
					}
					setState(751);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,88,_ctx);
				}
				setState(753);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(752);
					match(COMMA);
					}
				}

				}
				break;
			}
			setState(757);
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
	public static class ImportSpecifierRuleContext extends ParserRuleContext {
		public ImportSpecifierRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importSpecifierRule; }
	 
		public ImportSpecifierRuleContext() { }
		public void copyFrom(ImportSpecifierRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImportSpecifierContext extends ImportSpecifierRuleContext {
		public IdentifierRuleContext imported;
		public IdentifierRuleContext local;
		public List<IdentifierRuleContext> identifierRule() {
			return getRuleContexts(IdentifierRuleContext.class);
		}
		public IdentifierRuleContext identifierRule(int i) {
			return getRuleContext(IdentifierRuleContext.class,i);
		}
		public TerminalNode AS() { return getToken(MiniJSParser.AS, 0); }
		public ImportSpecifierContext(ImportSpecifierRuleContext ctx) { copyFrom(ctx); }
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

	public final ImportSpecifierRuleContext importSpecifierRule() throws RecognitionException {
		ImportSpecifierRuleContext _localctx = new ImportSpecifierRuleContext(_ctx, getState());
		enterRule(_localctx, 124, RULE_importSpecifierRule);
		int _la;
		try {
			_localctx = new ImportSpecifierContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(759);
			((ImportSpecifierContext)_localctx).imported = identifierRule();
			setState(762);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==AS) {
				{
				setState(760);
				match(AS);
				setState(761);
				((ImportSpecifierContext)_localctx).local = identifierRule();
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
		public ExportStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exportStatement; }
	 
		public ExportStatementContext() { }
		public void copyFrom(ExportStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExportDefaultDeclarationContext extends ExportStatementContext {
		public TerminalNode EXPORT() { return getToken(MiniJSParser.EXPORT, 0); }
		public TerminalNode DEFAULT() { return getToken(MiniJSParser.DEFAULT, 0); }
		public FunctionDeclarationRuleContext functionDeclarationRule() {
			return getRuleContext(FunctionDeclarationRuleContext.class,0);
		}
		public ClassDeclarationRuleContext classDeclarationRule() {
			return getRuleContext(ClassDeclarationRuleContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public ExportDefaultDeclarationContext(ExportStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterExportDefaultDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitExportDefaultDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitExportDefaultDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExportNamedListDeclarationContext extends ExportStatementContext {
		public ModuleSourceContext source;
		public TerminalNode EXPORT() { return getToken(MiniJSParser.EXPORT, 0); }
		public NamedExportsContext namedExports() {
			return getRuleContext(NamedExportsContext.class,0);
		}
		public TerminalNode FROM() { return getToken(MiniJSParser.FROM, 0); }
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public ModuleSourceContext moduleSource() {
			return getRuleContext(ModuleSourceContext.class,0);
		}
		public ExportNamedListDeclarationContext(ExportStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterExportNamedListDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitExportNamedListDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitExportNamedListDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExportDeclDeclarationContext extends ExportStatementContext {
		public TerminalNode EXPORT() { return getToken(MiniJSParser.EXPORT, 0); }
		public VariableStatementContext variableStatement() {
			return getRuleContext(VariableStatementContext.class,0);
		}
		public FunctionDeclarationRuleContext functionDeclarationRule() {
			return getRuleContext(FunctionDeclarationRuleContext.class,0);
		}
		public ClassDeclarationRuleContext classDeclarationRule() {
			return getRuleContext(ClassDeclarationRuleContext.class,0);
		}
		public ExportDeclDeclarationContext(ExportStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterExportDeclDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitExportDeclDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitExportDeclDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExportAllDeclarationContext extends ExportStatementContext {
		public IdentifierRuleContext exported;
		public ModuleSourceContext source;
		public TerminalNode EXPORT() { return getToken(MiniJSParser.EXPORT, 0); }
		public TerminalNode MULTIPLY() { return getToken(MiniJSParser.MULTIPLY, 0); }
		public TerminalNode FROM() { return getToken(MiniJSParser.FROM, 0); }
		public ModuleSourceContext moduleSource() {
			return getRuleContext(ModuleSourceContext.class,0);
		}
		public TerminalNode AS() { return getToken(MiniJSParser.AS, 0); }
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public ExportAllDeclarationContext(ExportStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterExportAllDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitExportAllDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitExportAllDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExportStatementContext exportStatement() throws RecognitionException {
		ExportStatementContext _localctx = new ExportStatementContext(_ctx, getState());
		enterRule(_localctx, 126, RULE_exportStatement);
		int _la;
		try {
			setState(800);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,99,_ctx) ) {
			case 1:
				_localctx = new ExportDefaultDeclarationContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(764);
				match(EXPORT);
				setState(765);
				match(DEFAULT);
				setState(772);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,93,_ctx) ) {
				case 1:
					{
					setState(766);
					functionDeclarationRule();
					}
					break;
				case 2:
					{
					setState(767);
					classDeclarationRule();
					}
					break;
				case 3:
					{
					setState(768);
					expression(0);
					setState(770);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,92,_ctx) ) {
					case 1:
						{
						setState(769);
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
				_localctx = new ExportDeclDeclarationContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(774);
				match(EXPORT);
				setState(778);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case CONST:
				case VAR:
				case LET:
					{
					setState(775);
					variableStatement();
					}
					break;
				case FUNCTION:
				case ASYNC:
					{
					setState(776);
					functionDeclarationRule();
					}
					break;
				case CLASS:
					{
					setState(777);
					classDeclarationRule();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				break;
			case 3:
				_localctx = new ExportAllDeclarationContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(780);
				match(EXPORT);
				setState(781);
				match(MULTIPLY);
				setState(784);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==AS) {
					{
					setState(782);
					match(AS);
					setState(783);
					((ExportAllDeclarationContext)_localctx).exported = identifierRule();
					}
				}

				setState(786);
				match(FROM);
				setState(787);
				((ExportAllDeclarationContext)_localctx).source = moduleSource();
				setState(789);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,96,_ctx) ) {
				case 1:
					{
					setState(788);
					match(SEMI_COLON);
					}
					break;
				}
				}
				break;
			case 4:
				_localctx = new ExportNamedListDeclarationContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(791);
				match(EXPORT);
				setState(792);
				namedExports();
				setState(795);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,97,_ctx) ) {
				case 1:
					{
					setState(793);
					match(FROM);
					setState(794);
					((ExportNamedListDeclarationContext)_localctx).source = moduleSource();
					}
					break;
				}
				setState(798);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,98,_ctx) ) {
				case 1:
					{
					setState(797);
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
		public NamedExportsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_namedExports; }
	 
		public NamedExportsContext() { }
		public void copyFrom(NamedExportsContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NamedExportsListContext extends NamedExportsContext {
		public TerminalNode OPEN_BRACE() { return getToken(MiniJSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(MiniJSParser.CLOSE_BRACE, 0); }
		public List<ExportSpecifierRuleContext> exportSpecifierRule() {
			return getRuleContexts(ExportSpecifierRuleContext.class);
		}
		public ExportSpecifierRuleContext exportSpecifierRule(int i) {
			return getRuleContext(ExportSpecifierRuleContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(MiniJSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MiniJSParser.COMMA, i);
		}
		public NamedExportsListContext(NamedExportsContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterNamedExportsList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitNamedExportsList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitNamedExportsList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NamedExportsContext namedExports() throws RecognitionException {
		NamedExportsContext _localctx = new NamedExportsContext(_ctx, getState());
		enterRule(_localctx, 128, RULE_namedExports);
		int _la;
		try {
			int _alt;
			_localctx = new NamedExportsListContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(802);
			match(OPEN_BRACE);
			setState(814);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,102,_ctx) ) {
			case 1:
				{
				setState(803);
				exportSpecifierRule();
				setState(808);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,100,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(804);
						match(COMMA);
						setState(805);
						exportSpecifierRule();
						}
						} 
					}
					setState(810);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,100,_ctx);
				}
				setState(812);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(811);
					match(COMMA);
					}
				}

				}
				break;
			}
			setState(816);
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
	public static class ExportSpecifierRuleContext extends ParserRuleContext {
		public ExportSpecifierRuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exportSpecifierRule; }
	 
		public ExportSpecifierRuleContext() { }
		public void copyFrom(ExportSpecifierRuleContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExportSpecifierContext extends ExportSpecifierRuleContext {
		public IdentifierRuleContext local;
		public IdentifierRuleContext exported;
		public List<IdentifierRuleContext> identifierRule() {
			return getRuleContexts(IdentifierRuleContext.class);
		}
		public IdentifierRuleContext identifierRule(int i) {
			return getRuleContext(IdentifierRuleContext.class,i);
		}
		public TerminalNode AS() { return getToken(MiniJSParser.AS, 0); }
		public ExportSpecifierContext(ExportSpecifierRuleContext ctx) { copyFrom(ctx); }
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

	public final ExportSpecifierRuleContext exportSpecifierRule() throws RecognitionException {
		ExportSpecifierRuleContext _localctx = new ExportSpecifierRuleContext(_ctx, getState());
		enterRule(_localctx, 130, RULE_exportSpecifierRule);
		int _la;
		try {
			_localctx = new ExportSpecifierContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(818);
			((ExportSpecifierContext)_localctx).local = identifierRule();
			setState(821);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==AS) {
				{
				setState(819);
				match(AS);
				setState(820);
				((ExportSpecifierContext)_localctx).exported = identifierRule();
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
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
	 
		public ExpressionContext() { }
		public void copyFrom(ExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class YieldExpressionContext extends ExpressionContext {
		public ExpressionContext arg;
		public TerminalNode YIELD() { return getToken(MiniJSParser.YIELD, 0); }
		public TerminalNode MULTIPLY() { return getToken(MiniJSParser.MULTIPLY, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public YieldExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterYieldExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitYieldExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitYieldExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DotMemberExpressionContext extends ExpressionContext {
		public ExpressionContext obj;
		public TerminalNode DOT() { return getToken(MiniJSParser.DOT, 0); }
		public MemberNameContext memberName() {
			return getRuleContext(MemberNameContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public DotMemberExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterDotMemberExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitDotMemberExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitDotMemberExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NewExpressionContext extends ExpressionContext {
		public TerminalNode NEW() { return getToken(MiniJSParser.NEW, 0); }
		public NewCalleeContext newCallee() {
			return getRuleContext(NewCalleeContext.class,0);
		}
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public NewExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterNewExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitNewExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitNewExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ConditionalExpressionContext extends ExpressionContext {
		public ExpressionContext test;
		public ExpressionContext consequent;
		public ExpressionContext alternate;
		public TerminalNode QUESTION() { return getToken(MiniJSParser.QUESTION, 0); }
		public TerminalNode COLON() { return getToken(MiniJSParser.COLON, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public ConditionalExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterConditionalExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitConditionalExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitConditionalExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OptionalDotMemberExpressionContext extends ExpressionContext {
		public ExpressionContext obj;
		public TerminalNode OPTIONAL_CHAINING() { return getToken(MiniJSParser.OPTIONAL_CHAINING, 0); }
		public MemberNameContext memberName() {
			return getRuleContext(MemberNameContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public OptionalDotMemberExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterOptionalDotMemberExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitOptionalDotMemberExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitOptionalDotMemberExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OptionalBracketMemberExpressionContext extends ExpressionContext {
		public ExpressionContext obj;
		public ExpressionContext prop;
		public TerminalNode OPTIONAL_CHAINING() { return getToken(MiniJSParser.OPTIONAL_CHAINING, 0); }
		public TerminalNode OPEN_BRACKET() { return getToken(MiniJSParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(MiniJSParser.CLOSE_BRACKET, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public OptionalBracketMemberExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterOptionalBracketMemberExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitOptionalBracketMemberExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitOptionalBracketMemberExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PostfixUpdateExpressionContext extends ExpressionContext {
		public ExpressionContext arg;
		public Token op;
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode INCREMENT() { return getToken(MiniJSParser.INCREMENT, 0); }
		public TerminalNode DECREMENT() { return getToken(MiniJSParser.DECREMENT, 0); }
		public PostfixUpdateExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterPostfixUpdateExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitPostfixUpdateExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitPostfixUpdateExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LogicalExpressionContext extends ExpressionContext {
		public ExpressionContext left;
		public Token op;
		public ExpressionContext right;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode AND() { return getToken(MiniJSParser.AND, 0); }
		public TerminalNode OR() { return getToken(MiniJSParser.OR, 0); }
		public TerminalNode NULLISH_COALESCING() { return getToken(MiniJSParser.NULLISH_COALESCING, 0); }
		public LogicalExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterLogicalExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitLogicalExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitLogicalExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OptionalCallExpressionContext extends ExpressionContext {
		public ExpressionContext callee;
		public TerminalNode OPTIONAL_CHAINING() { return getToken(MiniJSParser.OPTIONAL_CHAINING, 0); }
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public OptionalCallExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterOptionalCallExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitOptionalCallExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitOptionalCallExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BinaryExpressionContext extends ExpressionContext {
		public ExpressionContext left;
		public Token op;
		public ExpressionContext right;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode EXPONENTIATION() { return getToken(MiniJSParser.EXPONENTIATION, 0); }
		public TerminalNode MULTIPLY() { return getToken(MiniJSParser.MULTIPLY, 0); }
		public TerminalNode DIVIDE() { return getToken(MiniJSParser.DIVIDE, 0); }
		public TerminalNode MOD() { return getToken(MiniJSParser.MOD, 0); }
		public TerminalNode PLUS() { return getToken(MiniJSParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(MiniJSParser.MINUS, 0); }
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
		public BinaryExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterBinaryExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitBinaryExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitBinaryExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentExpressionContext extends ExpressionContext {
		public ExpressionContext left;
		public ExpressionContext right;
		public AssignmentOperatorContext assignmentOperator() {
			return getRuleContext(AssignmentOperatorContext.class,0);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public AssignmentExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterAssignmentExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitAssignmentExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitAssignmentExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TaggedTemplateExpressionContext extends ExpressionContext {
		public ExpressionContext tag;
		public TemplateLiteralRuleContext quasi;
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TemplateLiteralRuleContext templateLiteralRule() {
			return getRuleContext(TemplateLiteralRuleContext.class,0);
		}
		public TaggedTemplateExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterTaggedTemplateExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitTaggedTemplateExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitTaggedTemplateExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PrefixExpressionContext extends ExpressionContext {
		public Token op;
		public ExpressionContext arg;
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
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
		public PrefixExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterPrefixExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitPrefixExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitPrefixExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BracketMemberExpressionContext extends ExpressionContext {
		public ExpressionContext obj;
		public ExpressionContext prop;
		public TerminalNode OPEN_BRACKET() { return getToken(MiniJSParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(MiniJSParser.CLOSE_BRACKET, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public BracketMemberExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterBracketMemberExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitBracketMemberExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitBracketMemberExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrowExprContext extends ExpressionContext {
		public ArrowFunctionContext arrowFunction() {
			return getRuleContext(ArrowFunctionContext.class,0);
		}
		public ArrowExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterArrowExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitArrowExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitArrowExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PrimaryExprContext extends ExpressionContext {
		public PrimaryExpressionContext primaryExpression() {
			return getRuleContext(PrimaryExpressionContext.class,0);
		}
		public PrimaryExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterPrimaryExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitPrimaryExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitPrimaryExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CallExpressionContext extends ExpressionContext {
		public ExpressionContext callee;
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public CallExpressionContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterCallExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitCallExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitCallExpression(this);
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
		int _startState = 132;
		enterRecursionRule(_localctx, 132, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(841);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,107,_ctx) ) {
			case 1:
				{
				_localctx = new NewExpressionContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(824);
				match(NEW);
				setState(825);
				newCallee(0);
				setState(827);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,104,_ctx) ) {
				case 1:
					{
					setState(826);
					arguments();
					}
					break;
				}
				}
				break;
			case 2:
				{
				_localctx = new PrefixExpressionContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(829);
				((PrefixExpressionContext)_localctx).op = _input.LT(1);
				_la = _input.LA(1);
				if ( !(((((_la - 13)) & ~0x3f) == 0 && ((1L << (_la - 13)) & 5047418078479515649L) != 0)) ) {
					((PrefixExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(830);
				((PrefixExpressionContext)_localctx).arg = expression(17);
				}
				break;
			case 3:
				{
				_localctx = new YieldExpressionContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(831);
				match(YIELD);
				setState(833);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,105,_ctx) ) {
				case 1:
					{
					setState(832);
					match(MULTIPLY);
					}
					break;
				}
				setState(836);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,106,_ctx) ) {
				case 1:
					{
					setState(835);
					((YieldExpressionContext)_localctx).arg = expression(0);
					}
					break;
				}
				}
				break;
			case 4:
				{
				_localctx = new ArrowExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(838);
				if (!(_input.LA(1) != FUNCTION && (_input.LA(1) != ASYNC || _input.LA(2) != FUNCTION))) throw new FailedPredicateException(this, "_input.LA(1) != FUNCTION && (_input.LA(1) != ASYNC || _input.LA(2) != FUNCTION)");
				setState(839);
				arrowFunction();
				}
				break;
			case 5:
				{
				_localctx = new PrimaryExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(840);
				primaryExpression();
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(914);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,109,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(912);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,108,_ctx) ) {
					case 1:
						{
						_localctx = new BinaryExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((BinaryExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(843);
						if (!(precpred(_ctx, 16))) throw new FailedPredicateException(this, "precpred(_ctx, 16)");
						setState(844);
						((BinaryExpressionContext)_localctx).op = match(EXPONENTIATION);
						setState(845);
						((BinaryExpressionContext)_localctx).right = expression(16);
						}
						break;
					case 2:
						{
						_localctx = new BinaryExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((BinaryExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(846);
						if (!(precpred(_ctx, 15))) throw new FailedPredicateException(this, "precpred(_ctx, 15)");
						setState(847);
						((BinaryExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 65)) & ~0x3f) == 0 && ((1L << (_la - 65)) & 7L) != 0)) ) {
							((BinaryExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(848);
						((BinaryExpressionContext)_localctx).right = expression(16);
						}
						break;
					case 3:
						{
						_localctx = new BinaryExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((BinaryExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(849);
						if (!(precpred(_ctx, 14))) throw new FailedPredicateException(this, "precpred(_ctx, 14)");
						setState(850);
						((BinaryExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==PLUS || _la==MINUS) ) {
							((BinaryExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(851);
						((BinaryExpressionContext)_localctx).right = expression(15);
						}
						break;
					case 4:
						{
						_localctx = new BinaryExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((BinaryExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(852);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(853);
						((BinaryExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 76)) & ~0x3f) == 0 && ((1L << (_la - 76)) & 7L) != 0)) ) {
							((BinaryExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(854);
						((BinaryExpressionContext)_localctx).right = expression(14);
						}
						break;
					case 5:
						{
						_localctx = new BinaryExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((BinaryExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(855);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(856);
						((BinaryExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 8646911284576518144L) != 0)) ) {
							((BinaryExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(857);
						((BinaryExpressionContext)_localctx).right = expression(13);
						}
						break;
					case 6:
						{
						_localctx = new BinaryExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((BinaryExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(858);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(859);
						((BinaryExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 486388759756013568L) != 0)) ) {
							((BinaryExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(860);
						((BinaryExpressionContext)_localctx).right = expression(12);
						}
						break;
					case 7:
						{
						_localctx = new BinaryExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((BinaryExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(861);
						if (!(precpred(_ctx, 10))) throw new FailedPredicateException(this, "precpred(_ctx, 10)");
						setState(862);
						((BinaryExpressionContext)_localctx).op = match(BIT_AND);
						setState(863);
						((BinaryExpressionContext)_localctx).right = expression(11);
						}
						break;
					case 8:
						{
						_localctx = new BinaryExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((BinaryExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(864);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(865);
						((BinaryExpressionContext)_localctx).op = match(BIT_XOR);
						setState(866);
						((BinaryExpressionContext)_localctx).right = expression(10);
						}
						break;
					case 9:
						{
						_localctx = new BinaryExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((BinaryExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(867);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(868);
						((BinaryExpressionContext)_localctx).op = match(BIT_OR);
						setState(869);
						((BinaryExpressionContext)_localctx).right = expression(9);
						}
						break;
					case 10:
						{
						_localctx = new LogicalExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((LogicalExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(870);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(871);
						((LogicalExpressionContext)_localctx).op = match(AND);
						setState(872);
						((LogicalExpressionContext)_localctx).right = expression(8);
						}
						break;
					case 11:
						{
						_localctx = new LogicalExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((LogicalExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(873);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(874);
						((LogicalExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==OR || _la==NULLISH_COALESCING) ) {
							((LogicalExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(875);
						((LogicalExpressionContext)_localctx).right = expression(7);
						}
						break;
					case 12:
						{
						_localctx = new ConditionalExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((ConditionalExpressionContext)_localctx).test = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(876);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(877);
						match(QUESTION);
						setState(878);
						((ConditionalExpressionContext)_localctx).consequent = expression(0);
						setState(879);
						match(COLON);
						setState(880);
						((ConditionalExpressionContext)_localctx).alternate = expression(5);
						}
						break;
					case 13:
						{
						_localctx = new AssignmentExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((AssignmentExpressionContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(882);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(883);
						assignmentOperator();
						setState(884);
						((AssignmentExpressionContext)_localctx).right = expression(4);
						}
						break;
					case 14:
						{
						_localctx = new DotMemberExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((DotMemberExpressionContext)_localctx).obj = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(886);
						if (!(precpred(_ctx, 26))) throw new FailedPredicateException(this, "precpred(_ctx, 26)");
						setState(887);
						match(DOT);
						setState(888);
						memberName();
						}
						break;
					case 15:
						{
						_localctx = new OptionalDotMemberExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((OptionalDotMemberExpressionContext)_localctx).obj = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(889);
						if (!(precpred(_ctx, 25))) throw new FailedPredicateException(this, "precpred(_ctx, 25)");
						setState(890);
						match(OPTIONAL_CHAINING);
						setState(891);
						memberName();
						}
						break;
					case 16:
						{
						_localctx = new OptionalBracketMemberExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((OptionalBracketMemberExpressionContext)_localctx).obj = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(892);
						if (!(precpred(_ctx, 24))) throw new FailedPredicateException(this, "precpred(_ctx, 24)");
						setState(893);
						match(OPTIONAL_CHAINING);
						setState(894);
						match(OPEN_BRACKET);
						setState(895);
						((OptionalBracketMemberExpressionContext)_localctx).prop = expression(0);
						setState(896);
						match(CLOSE_BRACKET);
						}
						break;
					case 17:
						{
						_localctx = new BracketMemberExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((BracketMemberExpressionContext)_localctx).obj = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(898);
						if (!(precpred(_ctx, 23))) throw new FailedPredicateException(this, "precpred(_ctx, 23)");
						setState(899);
						match(OPEN_BRACKET);
						setState(900);
						((BracketMemberExpressionContext)_localctx).prop = expression(0);
						setState(901);
						match(CLOSE_BRACKET);
						}
						break;
					case 18:
						{
						_localctx = new TaggedTemplateExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((TaggedTemplateExpressionContext)_localctx).tag = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(903);
						if (!(precpred(_ctx, 22))) throw new FailedPredicateException(this, "precpred(_ctx, 22)");
						setState(904);
						((TaggedTemplateExpressionContext)_localctx).quasi = templateLiteralRule();
						}
						break;
					case 19:
						{
						_localctx = new OptionalCallExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((OptionalCallExpressionContext)_localctx).callee = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(905);
						if (!(precpred(_ctx, 20))) throw new FailedPredicateException(this, "precpred(_ctx, 20)");
						setState(906);
						match(OPTIONAL_CHAINING);
						setState(907);
						arguments();
						}
						break;
					case 20:
						{
						_localctx = new CallExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((CallExpressionContext)_localctx).callee = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(908);
						if (!(precpred(_ctx, 19))) throw new FailedPredicateException(this, "precpred(_ctx, 19)");
						setState(909);
						arguments();
						}
						break;
					case 21:
						{
						_localctx = new PostfixUpdateExpressionContext(new ExpressionContext(_parentctx, _parentState));
						((PostfixUpdateExpressionContext)_localctx).arg = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(910);
						if (!(precpred(_ctx, 18))) throw new FailedPredicateException(this, "precpred(_ctx, 18)");
						setState(911);
						((PostfixUpdateExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==INCREMENT || _la==DECREMENT) ) {
							((PostfixUpdateExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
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
				setState(916);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,109,_ctx);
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
		public NewCalleeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_newCallee; }
	 
		public NewCalleeContext() { }
		public void copyFrom(NewCalleeContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NewCalleeBracketContext extends NewCalleeContext {
		public NewCalleeContext newCallee() {
			return getRuleContext(NewCalleeContext.class,0);
		}
		public TerminalNode OPEN_BRACKET() { return getToken(MiniJSParser.OPEN_BRACKET, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(MiniJSParser.CLOSE_BRACKET, 0); }
		public NewCalleeBracketContext(NewCalleeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterNewCalleeBracket(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitNewCalleeBracket(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitNewCalleeBracket(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NewCalleePrimaryContext extends NewCalleeContext {
		public PrimaryExpressionContext primaryExpression() {
			return getRuleContext(PrimaryExpressionContext.class,0);
		}
		public NewCalleePrimaryContext(NewCalleeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterNewCalleePrimary(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitNewCalleePrimary(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitNewCalleePrimary(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NewCalleeNestedNewContext extends NewCalleeContext {
		public TerminalNode NEW() { return getToken(MiniJSParser.NEW, 0); }
		public NewCalleeContext newCallee() {
			return getRuleContext(NewCalleeContext.class,0);
		}
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public NewCalleeNestedNewContext(NewCalleeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterNewCalleeNestedNew(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitNewCalleeNestedNew(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitNewCalleeNestedNew(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NewCalleeDotContext extends NewCalleeContext {
		public NewCalleeContext newCallee() {
			return getRuleContext(NewCalleeContext.class,0);
		}
		public TerminalNode DOT() { return getToken(MiniJSParser.DOT, 0); }
		public MemberNameContext memberName() {
			return getRuleContext(MemberNameContext.class,0);
		}
		public NewCalleeDotContext(NewCalleeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterNewCalleeDot(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitNewCalleeDot(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitNewCalleeDot(this);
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
		int _startState = 134;
		enterRecursionRule(_localctx, 134, RULE_newCallee, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(924);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,111,_ctx) ) {
			case 1:
				{
				_localctx = new NewCalleeNestedNewContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(918);
				match(NEW);
				setState(919);
				newCallee(0);
				setState(921);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,110,_ctx) ) {
				case 1:
					{
					setState(920);
					arguments();
					}
					break;
				}
				}
				break;
			case 2:
				{
				_localctx = new NewCalleePrimaryContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(923);
				primaryExpression();
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(936);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,113,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(934);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,112,_ctx) ) {
					case 1:
						{
						_localctx = new NewCalleeDotContext(new NewCalleeContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_newCallee);
						setState(926);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(927);
						match(DOT);
						setState(928);
						memberName();
						}
						break;
					case 2:
						{
						_localctx = new NewCalleeBracketContext(new NewCalleeContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_newCallee);
						setState(929);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(930);
						match(OPEN_BRACKET);
						setState(931);
						expression(0);
						setState(932);
						match(CLOSE_BRACKET);
						}
						break;
					}
					} 
				}
				setState(938);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,113,_ctx);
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
		public MemberNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_memberName; }
	 
		public MemberNameContext() { }
		public void copyFrom(MemberNameContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class KeywordMemberNameContext extends MemberNameContext {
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
		public KeywordMemberNameContext(MemberNameContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterKeywordMemberName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitKeywordMemberName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitKeywordMemberName(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PrivateMemberNameContext extends MemberNameContext {
		public TerminalNode PRIVATE_IDENTIFIER() { return getToken(MiniJSParser.PRIVATE_IDENTIFIER, 0); }
		public PrivateMemberNameContext(MemberNameContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterPrivateMemberName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitPrivateMemberName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitPrivateMemberName(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdentMemberNameContext extends MemberNameContext {
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public IdentMemberNameContext(MemberNameContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterIdentMemberName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitIdentMemberName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitIdentMemberName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MemberNameContext memberName() throws RecognitionException {
		MemberNameContext _localctx = new MemberNameContext(_ctx, getState());
		enterRule(_localctx, 136, RULE_memberName);
		int _la;
		try {
			setState(942);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,114,_ctx) ) {
			case 1:
				_localctx = new IdentMemberNameContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(939);
				identifierRule();
				}
				break;
			case 2:
				_localctx = new PrivateMemberNameContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(940);
				match(PRIVATE_IDENTIFIER);
				}
				break;
			case 3:
				_localctx = new KeywordMemberNameContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(941);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 17592186044352L) != 0)) ) {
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
		public PrimaryExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primaryExpression; }
	 
		public PrimaryExpressionContext() { }
		public void copyFrom(PrimaryExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdentPrimaryExprContext extends PrimaryExpressionContext {
		public IdentifierRuleContext identifierRule() {
			return getRuleContext(IdentifierRuleContext.class,0);
		}
		public IdentPrimaryExprContext(PrimaryExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterIdentPrimaryExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitIdentPrimaryExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitIdentPrimaryExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThisExpressionContext extends PrimaryExpressionContext {
		public TerminalNode THIS() { return getToken(MiniJSParser.THIS, 0); }
		public ThisExpressionContext(PrimaryExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterThisExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitThisExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitThisExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayPrimaryExprContext extends PrimaryExpressionContext {
		public ArrayLiteralContext arrayLiteral() {
			return getRuleContext(ArrayLiteralContext.class,0);
		}
		public ArrayPrimaryExprContext(PrimaryExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterArrayPrimaryExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitArrayPrimaryExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitArrayPrimaryExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassPrimaryExprContext extends PrimaryExpressionContext {
		public ClassExpressionRuleContext classExpressionRule() {
			return getRuleContext(ClassExpressionRuleContext.class,0);
		}
		public ClassPrimaryExprContext(PrimaryExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterClassPrimaryExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitClassPrimaryExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitClassPrimaryExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ParenOrSequenceExprContext extends PrimaryExpressionContext {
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
		public ParenOrSequenceExprContext(PrimaryExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterParenOrSequenceExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitParenOrSequenceExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitParenOrSequenceExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LiteralPrimaryExprContext extends PrimaryExpressionContext {
		public LiteralRuleContext literalRule() {
			return getRuleContext(LiteralRuleContext.class,0);
		}
		public LiteralPrimaryExprContext(PrimaryExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterLiteralPrimaryExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitLiteralPrimaryExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitLiteralPrimaryExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TemplatePrimaryExprContext extends PrimaryExpressionContext {
		public TemplateLiteralRuleContext templateLiteralRule() {
			return getRuleContext(TemplateLiteralRuleContext.class,0);
		}
		public TemplatePrimaryExprContext(PrimaryExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterTemplatePrimaryExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitTemplatePrimaryExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitTemplatePrimaryExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FuncPrimaryExprContext extends PrimaryExpressionContext {
		public FunctionExpressionRuleContext functionExpressionRule() {
			return getRuleContext(FunctionExpressionRuleContext.class,0);
		}
		public FuncPrimaryExprContext(PrimaryExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterFuncPrimaryExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitFuncPrimaryExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitFuncPrimaryExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectPrimaryExprContext extends PrimaryExpressionContext {
		public ObjectLiteralContext objectLiteral() {
			return getRuleContext(ObjectLiteralContext.class,0);
		}
		public ObjectPrimaryExprContext(PrimaryExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterObjectPrimaryExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitObjectPrimaryExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitObjectPrimaryExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SuperExpressionContext extends PrimaryExpressionContext {
		public TerminalNode SUPER() { return getToken(MiniJSParser.SUPER, 0); }
		public SuperExpressionContext(PrimaryExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterSuperExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitSuperExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitSuperExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrimaryExpressionContext primaryExpression() throws RecognitionException {
		PrimaryExpressionContext _localctx = new PrimaryExpressionContext(_ctx, getState());
		enterRule(_localctx, 138, RULE_primaryExpression);
		int _la;
		try {
			setState(964);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,116,_ctx) ) {
			case 1:
				_localctx = new ThisExpressionContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(944);
				match(THIS);
				}
				break;
			case 2:
				_localctx = new SuperExpressionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(945);
				match(SUPER);
				}
				break;
			case 3:
				_localctx = new IdentPrimaryExprContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(946);
				identifierRule();
				}
				break;
			case 4:
				_localctx = new LiteralPrimaryExprContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(947);
				literalRule();
				}
				break;
			case 5:
				_localctx = new TemplatePrimaryExprContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(948);
				templateLiteralRule();
				}
				break;
			case 6:
				_localctx = new ArrayPrimaryExprContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(949);
				arrayLiteral();
				}
				break;
			case 7:
				_localctx = new ObjectPrimaryExprContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(950);
				objectLiteral();
				}
				break;
			case 8:
				_localctx = new FuncPrimaryExprContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(951);
				functionExpressionRule();
				}
				break;
			case 9:
				_localctx = new ClassPrimaryExprContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(952);
				classExpressionRule();
				}
				break;
			case 10:
				_localctx = new ParenOrSequenceExprContext(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(953);
				match(OPEN_PAREN);
				setState(954);
				expression(0);
				setState(959);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(955);
					match(COMMA);
					setState(956);
					expression(0);
					}
					}
					setState(961);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(962);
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
		public ArgumentsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arguments; }
	 
		public ArgumentsContext() { }
		public void copyFrom(ArgumentsContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentsListContext extends ArgumentsContext {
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
		public ArgumentsListContext(ArgumentsContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterArgumentsList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitArgumentsList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitArgumentsList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentsContext arguments() throws RecognitionException {
		ArgumentsContext _localctx = new ArgumentsContext(_ctx, getState());
		enterRule(_localctx, 140, RULE_arguments);
		int _la;
		try {
			int _alt;
			_localctx = new ArgumentsListContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(966);
			match(OPEN_PAREN);
			setState(978);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,119,_ctx) ) {
			case 1:
				{
				setState(967);
				argument();
				setState(972);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,117,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(968);
						match(COMMA);
						setState(969);
						argument();
						}
						} 
					}
					setState(974);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,117,_ctx);
				}
				setState(976);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(975);
					match(COMMA);
					}
				}

				}
				break;
			}
			setState(980);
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
		public ArgumentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argument; }
	 
		public ArgumentContext() { }
		public void copyFrom(ArgumentContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SpreadArgumentContext extends ArgumentContext {
		public SpreadElementRuleContext spreadElementRule() {
			return getRuleContext(SpreadElementRuleContext.class,0);
		}
		public SpreadArgumentContext(ArgumentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterSpreadArgument(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitSpreadArgument(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitSpreadArgument(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NormalArgumentContext extends ArgumentContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public NormalArgumentContext(ArgumentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterNormalArgument(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitNormalArgument(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitNormalArgument(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentContext argument() throws RecognitionException {
		ArgumentContext _localctx = new ArgumentContext(_ctx, getState());
		enterRule(_localctx, 142, RULE_argument);
		try {
			setState(984);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,120,_ctx) ) {
			case 1:
				_localctx = new SpreadArgumentContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(982);
				spreadElementRule();
				}
				break;
			case 2:
				_localctx = new NormalArgumentContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(983);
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
		enterRule(_localctx, 144, RULE_assignmentOperator);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(986);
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
			return expressionStatementRule_sempred((ExpressionStatementRuleContext)_localctx, predIndex);
		case 6:
			return eos_sempred((EosContext)_localctx, predIndex);
		case 43:
			return identifierRule_sempred((IdentifierRuleContext)_localctx, predIndex);
		case 51:
			return arrowFunction_sempred((ArrowFunctionContext)_localctx, predIndex);
		case 66:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		case 67:
			return newCallee_sempred((NewCalleeContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expressionStatementRule_sempred(ExpressionStatementRuleContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return 
		        _input.LA(1) != OPEN_BRACE
		        && _input.LA(1) != FUNCTION
		        && _input.LA(1) != CLASS
		        && !(_input.LA(1) == ASYNC && _input.LA(2) == FUNCTION)
		      ;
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
	private boolean identifierRule_sempred(IdentifierRuleContext _localctx, int predIndex) {
		switch (predIndex) {
		case 2:
			return _input.LA(2) != FUNCTION;
		}
		return true;
	}
	private boolean arrowFunction_sempred(ArrowFunctionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 3:
			return _input.LA(1) != ASYNC || _input.LA(2) != FUNCTION;
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 4:
			return _input.LA(1) != FUNCTION && (_input.LA(1) != ASYNC || _input.LA(2) != FUNCTION);
		case 5:
			return precpred(_ctx, 16);
		case 6:
			return precpred(_ctx, 15);
		case 7:
			return precpred(_ctx, 14);
		case 8:
			return precpred(_ctx, 13);
		case 9:
			return precpred(_ctx, 12);
		case 10:
			return precpred(_ctx, 11);
		case 11:
			return precpred(_ctx, 10);
		case 12:
			return precpred(_ctx, 9);
		case 13:
			return precpred(_ctx, 8);
		case 14:
			return precpred(_ctx, 7);
		case 15:
			return precpred(_ctx, 6);
		case 16:
			return precpred(_ctx, 5);
		case 17:
			return precpred(_ctx, 4);
		case 18:
			return precpred(_ctx, 26);
		case 19:
			return precpred(_ctx, 25);
		case 20:
			return precpred(_ctx, 24);
		case 21:
			return precpred(_ctx, 23);
		case 22:
			return precpred(_ctx, 22);
		case 23:
			return precpred(_ctx, 20);
		case 24:
			return precpred(_ctx, 19);
		case 25:
			return precpred(_ctx, 18);
		}
		return true;
	}
	private boolean newCallee_sempred(NewCalleeContext _localctx, int predIndex) {
		switch (predIndex) {
		case 26:
			return precpred(_ctx, 4);
		case 27:
			return precpred(_ctx, 3);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0085\u03dd\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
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
		"@\u0002A\u0007A\u0002B\u0007B\u0002C\u0007C\u0002D\u0007D\u0002E\u0007"+
		"E\u0002F\u0007F\u0002G\u0007G\u0002H\u0007H\u0001\u0000\u0005\u0000\u0094"+
		"\b\u0000\n\u0000\f\u0000\u0097\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001"+
		"\u0001\u0001\u0005\u0001\u009d\b\u0001\n\u0001\f\u0001\u00a0\t\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0003\u0002\u00b6\b\u0002\u0001\u0003\u0001\u0003\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006\u00c5"+
		"\b\u0006\u0001\u0007\u0001\u0007\u0003\u0007\u00c9\b\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0003\t\u00d3"+
		"\b\t\u0001\t\u0001\t\u0001\n\u0001\n\u0003\n\u00d9\b\n\u0001\n\u0001\n"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0003\f\u00e7\b\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\u000e\u0001\u000e\u0005\u000e\u00f1\b\u000e\n\u000e\f"+
		"\u000e\u00f4\t\u000e\u0001\u000e\u0001\u000e\u0005\u000e\u00f8\b\u000e"+
		"\n\u000e\f\u000e\u00fb\t\u000e\u0003\u000e\u00fd\b\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0005\u000f\u0105"+
		"\b\u000f\n\u000f\f\u000f\u0108\t\u000f\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0005\u0010\u010d\b\u0010\n\u0010\f\u0010\u0110\t\u0010\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0003"+
		"\u0011\u0119\b\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0003"+
		"\u0011\u0125\b\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u0129\b\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u0147\b\u0011"+
		"\u0001\u0012\u0001\u0012\u0003\u0012\u014b\b\u0012\u0001\u0012\u0003\u0012"+
		"\u014e\b\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0003\u0013\u0153\b"+
		"\u0013\u0001\u0013\u0003\u0013\u0156\b\u0013\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0014\u0003\u0014\u015c\b\u0014\u0001\u0014\u0003\u0014\u015f"+
		"\b\u0014\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u0165"+
		"\b\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u0169\b\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0017\u0001\u0017"+
		"\u0001\u0018\u0001\u0018\u0001\u0019\u0001\u0019\u0005\u0019\u0176\b\u0019"+
		"\n\u0019\f\u0019\u0179\t\u0019\u0001\u0019\u0001\u0019\u0001\u001a\u0001"+
		"\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0003\u001a\u0182\b\u001a\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001c\u0001\u001c\u0005\u001c\u0189"+
		"\b\u001c\n\u001c\f\u001c\u018c\t\u001c\u0001\u001c\u0003\u001c\u018f\b"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001d\u0003\u001d\u0194\b\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001e\u0001\u001e\u0003\u001e\u019a\b\u001e\u0001"+
		"\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0005\u001f\u01a0\b\u001f\n"+
		"\u001f\f\u001f\u01a3\t\u001f\u0001\u001f\u0003\u001f\u01a6\b\u001f\u0003"+
		"\u001f\u01a8\b\u001f\u0001\u001f\u0001\u001f\u0001 \u0001 \u0001 \u0001"+
		" \u0001 \u0001 \u0001 \u0003 \u01b3\b \u0001!\u0001!\u0001!\u0001!\u0001"+
		"!\u0001!\u0001!\u0003!\u01bc\b!\u0001\"\u0001\"\u0001#\u0001#\u0005#\u01c2"+
		"\b#\n#\f#\u01c5\t#\u0001#\u0001#\u0003#\u01c9\b#\u0001#\u0001#\u0001#"+
		"\u0001#\u0001#\u0001#\u0005#\u01d1\b#\n#\f#\u01d4\t#\u0001#\u0001#\u0003"+
		"#\u01d8\b#\u0003#\u01da\b#\u0003#\u01dc\b#\u0001#\u0003#\u01df\b#\u0001"+
		"$\u0003$\u01e2\b$\u0001$\u0001$\u0001%\u0001%\u0001%\u0003%\u01e9\b%\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0003&\u01f2\b&\u0003&\u01f4"+
		"\b&\u0001\'\u0001\'\u0001\'\u0001(\u0001(\u0001(\u0001(\u0005(\u01fd\b"+
		"(\n(\f(\u0200\t(\u0001(\u0001(\u0001(\u0001(\u0001(\u0001(\u0005(\u0208"+
		"\b(\n(\f(\u020b\t(\u0001(\u0001(\u0003(\u020f\b(\u0001)\u0001)\u0001)"+
		"\u0003)\u0214\b)\u0001)\u0001)\u0001)\u0001)\u0003)\u021a\b)\u0001*\u0001"+
		"*\u0003*\u021e\b*\u0001*\u0001*\u0001*\u0001+\u0001+\u0001+\u0001+\u0001"+
		"+\u0001+\u0001+\u0001+\u0001+\u0003+\u022c\b+\u0001,\u0001,\u0001,\u0001"+
		",\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0005,\u0238\b,\n,\f,\u023b"+
		"\t,\u0001,\u0001,\u0001,\u0003,\u0240\b,\u0001,\u0001,\u0003,\u0244\b"+
		",\u0001-\u0001-\u0001.\u0001.\u0003.\u024a\b.\u0001/\u0001/\u0001/\u0001"+
		"0\u00010\u00011\u00031\u0252\b1\u00011\u00011\u00031\u0256\b1\u00011\u0001"+
		"1\u00011\u00011\u00012\u00032\u025d\b2\u00012\u00012\u00032\u0261\b2\u0001"+
		"2\u00032\u0264\b2\u00012\u00012\u00012\u00013\u00013\u00033\u026b\b3\u0001"+
		"3\u00013\u00013\u00013\u00033\u0271\b3\u00014\u00014\u00034\u0275\b4\u0001"+
		"5\u00035\u0278\b5\u00015\u00035\u027b\b5\u00015\u00015\u00035\u027f\b"+
		"5\u00015\u00015\u00015\u00015\u00015\u00015\u00035\u0287\b5\u00015\u0001"+
		"5\u00015\u00015\u00015\u00015\u00035\u028f\b5\u00015\u00015\u00015\u0001"+
		"5\u00015\u00035\u0296\b5\u00016\u00016\u00016\u00016\u00036\u029c\b6\u0001"+
		"6\u00016\u00017\u00017\u00037\u02a2\b7\u00017\u00017\u00037\u02a6\b7\u0001"+
		"7\u00017\u00018\u00018\u00058\u02ac\b8\n8\f8\u02af\t8\u00018\u00018\u0001"+
		"9\u00039\u02b4\b9\u00019\u00019\u00039\u02b8\b9\u00019\u00019\u00039\u02bc"+
		"\b9\u00019\u00019\u00039\u02c0\b9\u00019\u00039\u02c3\b9\u00019\u0001"+
		"9\u00019\u00039\u02c8\b9\u0001:\u0001:\u0001:\u0001:\u0001:\u0003:\u02cf"+
		"\b:\u0001:\u0001:\u0001:\u0003:\u02d4\b:\u0003:\u02d6\b:\u0001;\u0001"+
		";\u0001;\u0001;\u0003;\u02dc\b;\u0003;\u02de\b;\u0001;\u0001;\u0003;\u02e2"+
		"\b;\u0001<\u0001<\u0001<\u0001<\u0001=\u0001=\u0001=\u0001=\u0005=\u02ec"+
		"\b=\n=\f=\u02ef\t=\u0001=\u0003=\u02f2\b=\u0003=\u02f4\b=\u0001=\u0001"+
		"=\u0001>\u0001>\u0001>\u0003>\u02fb\b>\u0001?\u0001?\u0001?\u0001?\u0001"+
		"?\u0001?\u0003?\u0303\b?\u0003?\u0305\b?\u0001?\u0001?\u0001?\u0001?\u0003"+
		"?\u030b\b?\u0001?\u0001?\u0001?\u0001?\u0003?\u0311\b?\u0001?\u0001?\u0001"+
		"?\u0003?\u0316\b?\u0001?\u0001?\u0001?\u0001?\u0003?\u031c\b?\u0001?\u0003"+
		"?\u031f\b?\u0003?\u0321\b?\u0001@\u0001@\u0001@\u0001@\u0005@\u0327\b"+
		"@\n@\f@\u032a\t@\u0001@\u0003@\u032d\b@\u0003@\u032f\b@\u0001@\u0001@"+
		"\u0001A\u0001A\u0001A\u0003A\u0336\bA\u0001B\u0001B\u0001B\u0001B\u0003"+
		"B\u033c\bB\u0001B\u0001B\u0001B\u0001B\u0003B\u0342\bB\u0001B\u0003B\u0345"+
		"\bB\u0001B\u0001B\u0001B\u0003B\u034a\bB\u0001B\u0001B\u0001B\u0001B\u0001"+
		"B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001"+
		"B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001"+
		"B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001"+
		"B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001"+
		"B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001"+
		"B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001"+
		"B\u0001B\u0001B\u0001B\u0001B\u0005B\u0391\bB\nB\fB\u0394\tB\u0001C\u0001"+
		"C\u0001C\u0001C\u0003C\u039a\bC\u0001C\u0003C\u039d\bC\u0001C\u0001C\u0001"+
		"C\u0001C\u0001C\u0001C\u0001C\u0001C\u0005C\u03a7\bC\nC\fC\u03aa\tC\u0001"+
		"D\u0001D\u0001D\u0003D\u03af\bD\u0001E\u0001E\u0001E\u0001E\u0001E\u0001"+
		"E\u0001E\u0001E\u0001E\u0001E\u0001E\u0001E\u0001E\u0005E\u03be\bE\nE"+
		"\fE\u03c1\tE\u0001E\u0001E\u0003E\u03c5\bE\u0001F\u0001F\u0001F\u0001"+
		"F\u0005F\u03cb\bF\nF\fF\u03ce\tF\u0001F\u0003F\u03d1\bF\u0003F\u03d3\b"+
		"F\u0001F\u0001F\u0001G\u0001G\u0003G\u03d9\bG\u0001H\u0001H\u0001H\u0000"+
		"\u0002\u0084\u0086I\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014"+
		"\u0016\u0018\u001a\u001c\u001e \"$&(*,.02468:<>@BDFHJLNPRTVXZ\\^`bdfh"+
		"jlnprtvxz|~\u0080\u0082\u0084\u0086\u0088\u008a\u008c\u008e\u0090\u0000"+
		"\u000f\u0003\u0000\n\n!!))\u0007\u0000\u0001\u0001*+nprruuww{{\u0006\u0000"+
		"\u0001\u0001*+nprruuww\u0001\u0000\u0006)\u0002\u0000!!))\b\u0000\r\r"+
		"  \"\"$$88?@FGKK\u0001\u0000AC\u0001\u0000?@\u0001\u0000LN\u0002\u0000"+
		"\u0017\u0018;>\u0002\u0000679:\u0002\u0000EE^^\u0001\u0000FG\u0001\u0000"+
		"\u0006+\u0004\u000055OPR]__\u0456\u0000\u0095\u0001\u0000\u0000\u0000"+
		"\u0002\u009a\u0001\u0000\u0000\u0000\u0004\u00b5\u0001\u0000\u0000\u0000"+
		"\u0006\u00b7\u0001\u0000\u0000\u0000\b\u00b9\u0001\u0000\u0000\u0000\n"+
		"\u00bd\u0001\u0000\u0000\u0000\f\u00c4\u0001\u0000\u0000\u0000\u000e\u00c6"+
		"\u0001\u0000\u0000\u0000\u0010\u00cc\u0001\u0000\u0000\u0000\u0012\u00d0"+
		"\u0001\u0000\u0000\u0000\u0014\u00d6\u0001\u0000\u0000\u0000\u0016\u00dc"+
		"\u0001\u0000\u0000\u0000\u0018\u00df\u0001\u0000\u0000\u0000\u001a\u00e8"+
		"\u0001\u0000\u0000\u0000\u001c\u00ee\u0001\u0000\u0000\u0000\u001e\u0100"+
		"\u0001\u0000\u0000\u0000 \u0109\u0001\u0000\u0000\u0000\"\u0146\u0001"+
		"\u0000\u0000\u0000$\u014d\u0001\u0000\u0000\u0000&\u0155\u0001\u0000\u0000"+
		"\u0000(\u0157\u0001\u0000\u0000\u0000*\u0160\u0001\u0000\u0000\u0000,"+
		"\u016c\u0001\u0000\u0000\u0000.\u016f\u0001\u0000\u0000\u00000\u0171\u0001"+
		"\u0000\u0000\u00002\u0173\u0001\u0000\u0000\u00004\u0181\u0001\u0000\u0000"+
		"\u00006\u0183\u0001\u0000\u0000\u00008\u0186\u0001\u0000\u0000\u0000:"+
		"\u0193\u0001\u0000\u0000\u0000<\u0199\u0001\u0000\u0000\u0000>\u019b\u0001"+
		"\u0000\u0000\u0000@\u01b2\u0001\u0000\u0000\u0000B\u01bb\u0001\u0000\u0000"+
		"\u0000D\u01bd\u0001\u0000\u0000\u0000F\u01de\u0001\u0000\u0000\u0000H"+
		"\u01e1\u0001\u0000\u0000\u0000J\u01e5\u0001\u0000\u0000\u0000L\u01f3\u0001"+
		"\u0000\u0000\u0000N\u01f5\u0001\u0000\u0000\u0000P\u020e\u0001\u0000\u0000"+
		"\u0000R\u0219\u0001\u0000\u0000\u0000T\u021d\u0001\u0000\u0000\u0000V"+
		"\u022b\u0001\u0000\u0000\u0000X\u0243\u0001\u0000\u0000\u0000Z\u0245\u0001"+
		"\u0000\u0000\u0000\\\u0249\u0001\u0000\u0000\u0000^\u024b\u0001\u0000"+
		"\u0000\u0000`\u024e\u0001\u0000\u0000\u0000b\u0251\u0001\u0000\u0000\u0000"+
		"d\u025c\u0001\u0000\u0000\u0000f\u0268\u0001\u0000\u0000\u0000h\u0274"+
		"\u0001\u0000\u0000\u0000j\u0295\u0001\u0000\u0000\u0000l\u0297\u0001\u0000"+
		"\u0000\u0000n\u029f\u0001\u0000\u0000\u0000p\u02a9\u0001\u0000\u0000\u0000"+
		"r\u02c7\u0001\u0000\u0000\u0000t\u02d5\u0001\u0000\u0000\u0000v\u02e1"+
		"\u0001\u0000\u0000\u0000x\u02e3\u0001\u0000\u0000\u0000z\u02e7\u0001\u0000"+
		"\u0000\u0000|\u02f7\u0001\u0000\u0000\u0000~\u0320\u0001\u0000\u0000\u0000"+
		"\u0080\u0322\u0001\u0000\u0000\u0000\u0082\u0332\u0001\u0000\u0000\u0000"+
		"\u0084\u0349\u0001\u0000\u0000\u0000\u0086\u039c\u0001\u0000\u0000\u0000"+
		"\u0088\u03ae\u0001\u0000\u0000\u0000\u008a\u03c4\u0001\u0000\u0000\u0000"+
		"\u008c\u03c6\u0001\u0000\u0000\u0000\u008e\u03d8\u0001\u0000\u0000\u0000"+
		"\u0090\u03da\u0001\u0000\u0000\u0000\u0092\u0094\u0003\u0004\u0002\u0000"+
		"\u0093\u0092\u0001\u0000\u0000\u0000\u0094\u0097\u0001\u0000\u0000\u0000"+
		"\u0095\u0093\u0001\u0000\u0000\u0000\u0095\u0096\u0001\u0000\u0000\u0000"+
		"\u0096\u0098\u0001\u0000\u0000\u0000\u0097\u0095\u0001\u0000\u0000\u0000"+
		"\u0098\u0099\u0005\u0000\u0000\u0001\u0099\u0001\u0001\u0000\u0000\u0000"+
		"\u009a\u009e\u0005f\u0000\u0000\u009b\u009d\u0003\u0004\u0002\u0000\u009c"+
		"\u009b\u0001\u0000\u0000\u0000\u009d\u00a0\u0001\u0000\u0000\u0000\u009e"+
		"\u009c\u0001\u0000\u0000\u0000\u009e\u009f\u0001\u0000\u0000\u0000\u009f"+
		"\u00a1\u0001\u0000\u0000\u0000\u00a0\u009e\u0001\u0000\u0000\u0000\u00a1"+
		"\u00a2\u0005g\u0000\u0000\u00a2\u0003\u0001\u0000\u0000\u0000\u00a3\u00b6"+
		"\u0003\u0002\u0001\u0000\u00a4\u00b6\u0003P(\u0000\u00a5\u00b6\u0003b"+
		"1\u0000\u00a6\u00b6\u0003l6\u0000\u00a7\u00b6\u0003t:\u0000\u00a8\u00b6"+
		"\u0003~?\u0000\u00a9\u00b6\u0003\u0006\u0003\u0000\u00aa\u00b6\u0003\b"+
		"\u0004\u0000\u00ab\u00b6\u0003\n\u0005\u0000\u00ac\u00b6\u0003\u0018\f"+
		"\u0000\u00ad\u00b6\u0003\u001a\r\u0000\u00ae\u00b6\u0003\"\u0011\u0000"+
		"\u00af\u00b6\u0003\u0014\n\u0000\u00b0\u00b6\u0003\u0012\t\u0000\u00b1"+
		"\u00b6\u0003\u000e\u0007\u0000\u00b2\u00b6\u0003\u0010\b\u0000\u00b3\u00b6"+
		"\u0003(\u0014\u0000\u00b4\u00b6\u0003\u0016\u000b\u0000\u00b5\u00a3\u0001"+
		"\u0000\u0000\u0000\u00b5\u00a4\u0001\u0000\u0000\u0000\u00b5\u00a5\u0001"+
		"\u0000\u0000\u0000\u00b5\u00a6\u0001\u0000\u0000\u0000\u00b5\u00a7\u0001"+
		"\u0000\u0000\u0000\u00b5\u00a8\u0001\u0000\u0000\u0000\u00b5\u00a9\u0001"+
		"\u0000\u0000\u0000\u00b5\u00aa\u0001\u0000\u0000\u0000\u00b5\u00ab\u0001"+
		"\u0000\u0000\u0000\u00b5\u00ac\u0001\u0000\u0000\u0000\u00b5\u00ad\u0001"+
		"\u0000\u0000\u0000\u00b5\u00ae\u0001\u0000\u0000\u0000\u00b5\u00af\u0001"+
		"\u0000\u0000\u0000\u00b5\u00b0\u0001\u0000\u0000\u0000\u00b5\u00b1\u0001"+
		"\u0000\u0000\u0000\u00b5\u00b2\u0001\u0000\u0000\u0000\u00b5\u00b3\u0001"+
		"\u0000\u0000\u0000\u00b5\u00b4\u0001\u0000\u0000\u0000\u00b6\u0005\u0001"+
		"\u0000\u0000\u0000\u00b7\u00b8\u0005h\u0000\u0000\u00b8\u0007\u0001\u0000"+
		"\u0000\u0000\u00b9\u00ba\u0003V+\u0000\u00ba\u00bb\u0005m\u0000\u0000"+
		"\u00bb\u00bc\u0003\u0004\u0002\u0000\u00bc\t\u0001\u0000\u0000\u0000\u00bd"+
		"\u00be\u0004\u0005\u0000\u0000\u00be\u00bf\u0003\u0084B\u0000\u00bf\u00c0"+
		"\u0003\f\u0006\u0000\u00c0\u000b\u0001\u0000\u0000\u0000\u00c1\u00c5\u0005"+
		"h\u0000\u0000\u00c2\u00c5\u0005\u0000\u0000\u0001\u00c3\u00c5\u0004\u0006"+
		"\u0001\u0000\u00c4\u00c1\u0001\u0000\u0000\u0000\u00c4\u00c2\u0001\u0000"+
		"\u0000\u0000\u00c4\u00c3\u0001\u0000\u0000\u0000\u00c5\r\u0001\u0000\u0000"+
		"\u0000\u00c6\u00c8\u0005\u001a\u0000\u0000\u00c7\u00c9\u0003\u0084B\u0000"+
		"\u00c8\u00c7\u0001\u0000\u0000\u0000\u00c8\u00c9\u0001\u0000\u0000\u0000"+
		"\u00c9\u00ca\u0001\u0000\u0000\u0000\u00ca\u00cb\u0003\f\u0006\u0000\u00cb"+
		"\u000f\u0001\u0000\u0000\u0000\u00cc\u00cd\u0005\u001e\u0000\u0000\u00cd"+
		"\u00ce\u0003\u0084B\u0000\u00ce\u00cf\u0003\f\u0006\u0000\u00cf\u0011"+
		"\u0001\u0000\u0000\u0000\u00d0\u00d2\u0005\u0006\u0000\u0000\u00d1\u00d3"+
		"\u0003V+\u0000\u00d2\u00d1\u0001\u0000\u0000\u0000\u00d2\u00d3\u0001\u0000"+
		"\u0000\u0000\u00d3\u00d4\u0001\u0000\u0000\u0000\u00d4\u00d5\u0003\f\u0006"+
		"\u0000\u00d5\u0013\u0001\u0000\u0000\u0000\u00d6\u00d8\u0005\u000b\u0000"+
		"\u0000\u00d7\u00d9\u0003V+\u0000\u00d8\u00d7\u0001\u0000\u0000\u0000\u00d8"+
		"\u00d9\u0001\u0000\u0000\u0000\u00d9\u00da\u0001\u0000\u0000\u0000\u00da"+
		"\u00db\u0003\f\u0006\u0000\u00db\u0015\u0001\u0000\u0000\u0000\u00dc\u00dd"+
		"\u0005%\u0000\u0000\u00dd\u00de\u0003\f\u0006\u0000\u00de\u0017\u0001"+
		"\u0000\u0000\u0000\u00df\u00e0\u0005\u0015\u0000\u0000\u00e0\u00e1\u0005"+
		"b\u0000\u0000\u00e1\u00e2\u0003\u0084B\u0000\u00e2\u00e3\u0005c\u0000"+
		"\u0000\u00e3\u00e6\u0003\u0004\u0002\u0000\u00e4\u00e5\u0005\u000f\u0000"+
		"\u0000\u00e5\u00e7\u0003\u0004\u0002\u0000\u00e6\u00e4\u0001\u0000\u0000"+
		"\u0000\u00e6\u00e7\u0001\u0000\u0000\u0000\u00e7\u0019\u0001\u0000\u0000"+
		"\u0000\u00e8\u00e9\u0005\u001c\u0000\u0000\u00e9\u00ea\u0005b\u0000\u0000"+
		"\u00ea\u00eb\u0003\u0084B\u0000\u00eb\u00ec\u0005c\u0000\u0000\u00ec\u00ed"+
		"\u0003\u001c\u000e\u0000\u00ed\u001b\u0001\u0000\u0000\u0000\u00ee\u00f2"+
		"\u0005f\u0000\u0000\u00ef\u00f1\u0003\u001e\u000f\u0000\u00f0\u00ef\u0001"+
		"\u0000\u0000\u0000\u00f1\u00f4\u0001\u0000\u0000\u0000\u00f2\u00f0\u0001"+
		"\u0000\u0000\u0000\u00f2\u00f3\u0001\u0000\u0000\u0000\u00f3\u00fc\u0001"+
		"\u0000\u0000\u0000\u00f4\u00f2\u0001\u0000\u0000\u0000\u00f5\u00f9\u0003"+
		" \u0010\u0000\u00f6\u00f8\u0003\u001e\u000f\u0000\u00f7\u00f6\u0001\u0000"+
		"\u0000\u0000\u00f8\u00fb\u0001\u0000\u0000\u0000\u00f9\u00f7\u0001\u0000"+
		"\u0000\u0000\u00f9\u00fa\u0001\u0000\u0000\u0000\u00fa\u00fd\u0001\u0000"+
		"\u0000\u0000\u00fb\u00f9\u0001\u0000\u0000\u0000\u00fc\u00f5\u0001\u0000"+
		"\u0000\u0000\u00fc\u00fd\u0001\u0000\u0000\u0000\u00fd\u00fe\u0001\u0000"+
		"\u0000\u0000\u00fe\u00ff\u0005g\u0000\u0000\u00ff\u001d\u0001\u0000\u0000"+
		"\u0000\u0100\u0101\u0005\u0007\u0000\u0000\u0101\u0102\u0003\u0084B\u0000"+
		"\u0102\u0106\u0005m\u0000\u0000\u0103\u0105\u0003\u0004\u0002\u0000\u0104"+
		"\u0103\u0001\u0000\u0000\u0000\u0105\u0108\u0001\u0000\u0000\u0000\u0106"+
		"\u0104\u0001\u0000\u0000\u0000\u0106\u0107\u0001\u0000\u0000\u0000\u0107"+
		"\u001f\u0001\u0000\u0000\u0000\u0108\u0106\u0001\u0000\u0000\u0000\u0109"+
		"\u010a\u0005\f\u0000\u0000\u010a\u010e\u0005m\u0000\u0000\u010b\u010d"+
		"\u0003\u0004\u0002\u0000\u010c\u010b\u0001\u0000\u0000\u0000\u010d\u0110"+
		"\u0001\u0000\u0000\u0000\u010e\u010c\u0001\u0000\u0000\u0000\u010e\u010f"+
		"\u0001\u0000\u0000\u0000\u010f!\u0001\u0000\u0000\u0000\u0110\u010e\u0001"+
		"\u0000\u0000\u0000\u0111\u0112\u0005\u000e\u0000\u0000\u0112\u0113\u0003"+
		"\u0004\u0002\u0000\u0113\u0114\u0005#\u0000\u0000\u0114\u0115\u0005b\u0000"+
		"\u0000\u0115\u0116\u0003\u0084B\u0000\u0116\u0118\u0005c\u0000\u0000\u0117"+
		"\u0119\u0005h\u0000\u0000\u0118\u0117\u0001\u0000\u0000\u0000\u0118\u0119"+
		"\u0001\u0000\u0000\u0000\u0119\u0147\u0001\u0000\u0000\u0000\u011a\u011b"+
		"\u0005#\u0000\u0000\u011b\u011c\u0005b\u0000\u0000\u011c\u011d\u0003\u0084"+
		"B\u0000\u011d\u011e\u0005c\u0000\u0000\u011e\u011f\u0003\u0004\u0002\u0000"+
		"\u011f\u0147\u0001\u0000\u0000\u0000\u0120\u0121\u0005\u0013\u0000\u0000"+
		"\u0121\u0122\u0005b\u0000\u0000\u0122\u0124\u0003$\u0012\u0000\u0123\u0125"+
		"\u0003\u0084B\u0000\u0124\u0123\u0001\u0000\u0000\u0000\u0124\u0125\u0001"+
		"\u0000\u0000\u0000\u0125\u0126\u0001\u0000\u0000\u0000\u0126\u0128\u0005"+
		"h\u0000\u0000\u0127\u0129\u0003\u0084B\u0000\u0128\u0127\u0001\u0000\u0000"+
		"\u0000\u0128\u0129\u0001\u0000\u0000\u0000\u0129\u012a\u0001\u0000\u0000"+
		"\u0000\u012a\u012b\u0005c\u0000\u0000\u012b\u012c\u0003\u0004\u0002\u0000"+
		"\u012c\u0147\u0001\u0000\u0000\u0000\u012d\u012e\u0005\u0013\u0000\u0000"+
		"\u012e\u012f\u0005b\u0000\u0000\u012f\u0130\u0003&\u0013\u0000\u0130\u0131"+
		"\u0005\u0017\u0000\u0000\u0131\u0132\u0003\u0084B\u0000\u0132\u0133\u0005"+
		"c\u0000\u0000\u0133\u0134\u0003\u0004\u0002\u0000\u0134\u0147\u0001\u0000"+
		"\u0000\u0000\u0135\u0136\u0005\u0013\u0000\u0000\u0136\u0137\u0005b\u0000"+
		"\u0000\u0137\u0138\u0003&\u0013\u0000\u0138\u0139\u0005-\u0000\u0000\u0139"+
		"\u013a\u0003\u0084B\u0000\u013a\u013b\u0005c\u0000\u0000\u013b\u013c\u0003"+
		"\u0004\u0002\u0000\u013c\u0147\u0001\u0000\u0000\u0000\u013d\u013e\u0005"+
		"\u0013\u0000\u0000\u013e\u013f\u0005$\u0000\u0000\u013f\u0140\u0005b\u0000"+
		"\u0000\u0140\u0141\u0003&\u0013\u0000\u0141\u0142\u0005-\u0000\u0000\u0142"+
		"\u0143\u0003\u0084B\u0000\u0143\u0144\u0005c\u0000\u0000\u0144\u0145\u0003"+
		"\u0004\u0002\u0000\u0145\u0147\u0001\u0000\u0000\u0000\u0146\u0111\u0001"+
		"\u0000\u0000\u0000\u0146\u011a\u0001\u0000\u0000\u0000\u0146\u0120\u0001"+
		"\u0000\u0000\u0000\u0146\u012d\u0001\u0000\u0000\u0000\u0146\u0135\u0001"+
		"\u0000\u0000\u0000\u0146\u013d\u0001\u0000\u0000\u0000\u0147#\u0001\u0000"+
		"\u0000\u0000\u0148\u014e\u0003P(\u0000\u0149\u014b\u0003\u0084B\u0000"+
		"\u014a\u0149\u0001\u0000\u0000\u0000\u014a\u014b\u0001\u0000\u0000\u0000"+
		"\u014b\u014c\u0001\u0000\u0000\u0000\u014c\u014e\u0005h\u0000\u0000\u014d"+
		"\u0148\u0001\u0000\u0000\u0000\u014d\u014a\u0001\u0000\u0000\u0000\u014e"+
		"%\u0001\u0000\u0000\u0000\u014f\u0152\u0007\u0000\u0000\u0000\u0150\u0153"+
		"\u0003V+\u0000\u0151\u0153\u0003F#\u0000\u0152\u0150\u0001\u0000\u0000"+
		"\u0000\u0152\u0151\u0001\u0000\u0000\u0000\u0153\u0156\u0001\u0000\u0000"+
		"\u0000\u0154\u0156\u0003\u0084B\u0000\u0155\u014f\u0001\u0000\u0000\u0000"+
		"\u0155\u0154\u0001\u0000\u0000\u0000\u0156\'\u0001\u0000\u0000\u0000\u0157"+
		"\u0158\u0005\u001f\u0000\u0000\u0158\u015e\u0003\u0002\u0001\u0000\u0159"+
		"\u015b\u0003*\u0015\u0000\u015a\u015c\u0003,\u0016\u0000\u015b\u015a\u0001"+
		"\u0000\u0000\u0000\u015b\u015c\u0001\u0000\u0000\u0000\u015c\u015f\u0001"+
		"\u0000\u0000\u0000\u015d\u015f\u0003,\u0016\u0000\u015e\u0159\u0001\u0000"+
		"\u0000\u0000\u015e\u015d\u0001\u0000\u0000\u0000\u015f)\u0001\u0000\u0000"+
		"\u0000\u0160\u0168\u0005\b\u0000\u0000\u0161\u0164\u0005b\u0000\u0000"+
		"\u0162\u0165\u0003V+\u0000\u0163\u0165\u0003F#\u0000\u0164\u0162\u0001"+
		"\u0000\u0000\u0000\u0164\u0163\u0001\u0000\u0000\u0000\u0165\u0166\u0001"+
		"\u0000\u0000\u0000\u0166\u0167\u0005c\u0000\u0000\u0167\u0169\u0001\u0000"+
		"\u0000\u0000\u0168\u0161\u0001\u0000\u0000\u0000\u0168\u0169\u0001\u0000"+
		"\u0000\u0000\u0169\u016a\u0001\u0000\u0000\u0000\u016a\u016b\u0003\u0002"+
		"\u0001\u0000\u016b+\u0001\u0000\u0000\u0000\u016c\u016d\u0005\u0012\u0000"+
		"\u0000\u016d\u016e\u0003\u0002\u0001\u0000\u016e-\u0001\u0000\u0000\u0000"+
		"\u016f\u0170\u0007\u0001\u0000\u0000\u0170/\u0001\u0000\u0000\u0000\u0171"+
		"\u0172\u0005\u0001\u0000\u0000\u01721\u0001\u0000\u0000\u0000\u0173\u0177"+
		"\u0005|\u0000\u0000\u0174\u0176\u00034\u001a\u0000\u0175\u0174\u0001\u0000"+
		"\u0000\u0000\u0176\u0179\u0001\u0000\u0000\u0000\u0177\u0175\u0001\u0000"+
		"\u0000\u0000\u0177\u0178\u0001\u0000\u0000\u0000\u0178\u017a\u0001\u0000"+
		"\u0000\u0000\u0179\u0177\u0001\u0000\u0000\u0000\u017a\u017b\u0005\u0080"+
		"\u0000\u0000\u017b3\u0001\u0000\u0000\u0000\u017c\u0182\u0005\u0005\u0000"+
		"\u0000\u017d\u017e\u0005\u007f\u0000\u0000\u017e\u017f\u0003\u0084B\u0000"+
		"\u017f\u0180\u0005g\u0000\u0000\u0180\u0182\u0001\u0000\u0000\u0000\u0181"+
		"\u017c\u0001\u0000\u0000\u0000\u0181\u017d\u0001\u0000\u0000\u0000\u0182"+
		"5\u0001\u0000\u0000\u0000\u0183\u0184\u0005k\u0000\u0000\u0184\u0185\u0003"+
		"\u0084B\u0000\u01857\u0001\u0000\u0000\u0000\u0186\u018a\u0005d\u0000"+
		"\u0000\u0187\u0189\u0003:\u001d\u0000\u0188\u0187\u0001\u0000\u0000\u0000"+
		"\u0189\u018c\u0001\u0000\u0000\u0000\u018a\u0188\u0001\u0000\u0000\u0000"+
		"\u018a\u018b\u0001\u0000\u0000\u0000\u018b\u018e\u0001\u0000\u0000\u0000"+
		"\u018c\u018a\u0001\u0000\u0000\u0000\u018d\u018f\u0003<\u001e\u0000\u018e"+
		"\u018d\u0001\u0000\u0000\u0000\u018e\u018f\u0001\u0000\u0000\u0000\u018f"+
		"\u0190\u0001\u0000\u0000\u0000\u0190\u0191\u0005e\u0000\u0000\u01919\u0001"+
		"\u0000\u0000\u0000\u0192\u0194\u0003<\u001e\u0000\u0193\u0192\u0001\u0000"+
		"\u0000\u0000\u0193\u0194\u0001\u0000\u0000\u0000\u0194\u0195\u0001\u0000"+
		"\u0000\u0000\u0195\u0196\u0005i\u0000\u0000\u0196;\u0001\u0000\u0000\u0000"+
		"\u0197\u019a\u00036\u001b\u0000\u0198\u019a\u0003\u0084B\u0000\u0199\u0197"+
		"\u0001\u0000\u0000\u0000\u0199\u0198\u0001\u0000\u0000\u0000\u019a=\u0001"+
		"\u0000\u0000\u0000\u019b\u01a7\u0005f\u0000\u0000\u019c\u01a1\u0003@ "+
		"\u0000\u019d\u019e\u0005i\u0000\u0000\u019e\u01a0\u0003@ \u0000\u019f"+
		"\u019d\u0001\u0000\u0000\u0000\u01a0\u01a3\u0001\u0000\u0000\u0000\u01a1"+
		"\u019f\u0001\u0000\u0000\u0000\u01a1\u01a2\u0001\u0000\u0000\u0000\u01a2"+
		"\u01a5\u0001\u0000\u0000\u0000\u01a3\u01a1\u0001\u0000\u0000\u0000\u01a4"+
		"\u01a6\u0005i\u0000\u0000\u01a5\u01a4\u0001\u0000\u0000\u0000\u01a5\u01a6"+
		"\u0001\u0000\u0000\u0000\u01a6\u01a8\u0001\u0000\u0000\u0000\u01a7\u019c"+
		"\u0001\u0000\u0000\u0000\u01a7\u01a8\u0001\u0000\u0000\u0000\u01a8\u01a9"+
		"\u0001\u0000\u0000\u0000\u01a9\u01aa\u0005g\u0000\u0000\u01aa?\u0001\u0000"+
		"\u0000\u0000\u01ab\u01ac\u0003B!\u0000\u01ac\u01ad\u0005m\u0000\u0000"+
		"\u01ad\u01ae\u0003\u0084B\u0000\u01ae\u01b3\u0001\u0000\u0000\u0000\u01af"+
		"\u01b3\u0003j5\u0000\u01b0\u01b3\u0003V+\u0000\u01b1\u01b3\u00036\u001b"+
		"\u0000\u01b2\u01ab\u0001\u0000\u0000\u0000\u01b2\u01af\u0001\u0000\u0000"+
		"\u0000\u01b2\u01b0\u0001\u0000\u0000\u0000\u01b2\u01b1\u0001\u0000\u0000"+
		"\u0000\u01b3A\u0001\u0000\u0000\u0000\u01b4\u01bc\u0003V+\u0000\u01b5"+
		"\u01bc\u0003D\"\u0000\u01b6\u01bc\u0007\u0002\u0000\u0000\u01b7\u01b8"+
		"\u0005d\u0000\u0000\u01b8\u01b9\u0003\u0084B\u0000\u01b9\u01ba\u0005e"+
		"\u0000\u0000\u01ba\u01bc\u0001\u0000\u0000\u0000\u01bb\u01b4\u0001\u0000"+
		"\u0000\u0000\u01bb\u01b5\u0001\u0000\u0000\u0000\u01bb\u01b6\u0001\u0000"+
		"\u0000\u0000\u01bb\u01b7\u0001\u0000\u0000\u0000\u01bcC\u0001\u0000\u0000"+
		"\u0000\u01bd\u01be\u0007\u0003\u0000\u0000\u01beE\u0001\u0000\u0000\u0000"+
		"\u01bf\u01c3\u0005d\u0000\u0000\u01c0\u01c2\u0003H$\u0000\u01c1\u01c0"+
		"\u0001\u0000\u0000\u0000\u01c2\u01c5\u0001\u0000\u0000\u0000\u01c3\u01c1"+
		"\u0001\u0000\u0000\u0000\u01c3\u01c4\u0001\u0000\u0000\u0000\u01c4\u01c8"+
		"\u0001\u0000\u0000\u0000\u01c5\u01c3\u0001\u0000\u0000\u0000\u01c6\u01c9"+
		"\u0003J%\u0000\u01c7\u01c9\u0003^/\u0000\u01c8\u01c6\u0001\u0000\u0000"+
		"\u0000\u01c8\u01c7\u0001\u0000\u0000\u0000\u01c8\u01c9\u0001\u0000\u0000"+
		"\u0000\u01c9\u01ca\u0001\u0000\u0000\u0000\u01ca\u01df\u0005e\u0000\u0000"+
		"\u01cb\u01db\u0005f\u0000\u0000\u01cc\u01dc\u0003N\'\u0000\u01cd\u01d2"+
		"\u0003L&\u0000\u01ce\u01cf\u0005i\u0000\u0000\u01cf\u01d1\u0003L&\u0000"+
		"\u01d0\u01ce\u0001\u0000\u0000\u0000\u01d1\u01d4\u0001\u0000\u0000\u0000"+
		"\u01d2\u01d0\u0001\u0000\u0000\u0000\u01d2\u01d3\u0001\u0000\u0000\u0000"+
		"\u01d3\u01d9\u0001\u0000\u0000\u0000\u01d4\u01d2\u0001\u0000\u0000\u0000"+
		"\u01d5\u01d7\u0005i\u0000\u0000\u01d6\u01d8\u0003N\'\u0000\u01d7\u01d6"+
		"\u0001\u0000\u0000\u0000\u01d7\u01d8\u0001\u0000\u0000\u0000\u01d8\u01da"+
		"\u0001\u0000\u0000\u0000\u01d9\u01d5\u0001\u0000\u0000\u0000\u01d9\u01da"+
		"\u0001\u0000\u0000\u0000\u01da\u01dc\u0001\u0000\u0000\u0000\u01db\u01cc"+
		"\u0001\u0000\u0000\u0000\u01db\u01cd\u0001\u0000\u0000\u0000\u01db\u01dc"+
		"\u0001\u0000\u0000\u0000\u01dc\u01dd\u0001\u0000\u0000\u0000\u01dd\u01df"+
		"\u0005g\u0000\u0000\u01de\u01bf\u0001\u0000\u0000\u0000\u01de\u01cb\u0001"+
		"\u0000\u0000\u0000\u01dfG\u0001\u0000\u0000\u0000\u01e0\u01e2\u0003J%"+
		"\u0000\u01e1\u01e0\u0001\u0000\u0000\u0000\u01e1\u01e2\u0001\u0000\u0000"+
		"\u0000\u01e2\u01e3\u0001\u0000\u0000\u0000\u01e3\u01e4\u0005i\u0000\u0000"+
		"\u01e4I\u0001\u0000\u0000\u0000\u01e5\u01e8\u0003\\.\u0000\u01e6\u01e7"+
		"\u00055\u0000\u0000\u01e7\u01e9\u0003\u0084B\u0000\u01e8\u01e6\u0001\u0000"+
		"\u0000\u0000\u01e8\u01e9\u0001\u0000\u0000\u0000\u01e9K\u0001\u0000\u0000"+
		"\u0000\u01ea\u01eb\u0003B!\u0000\u01eb\u01ec\u0005m\u0000\u0000\u01ec"+
		"\u01ed\u0003J%\u0000\u01ed\u01f4\u0001\u0000\u0000\u0000\u01ee\u01f1\u0003"+
		"V+\u0000\u01ef\u01f0\u00055\u0000\u0000\u01f0\u01f2\u0003\u0084B\u0000"+
		"\u01f1\u01ef\u0001\u0000\u0000\u0000\u01f1\u01f2\u0001\u0000\u0000\u0000"+
		"\u01f2\u01f4\u0001\u0000\u0000\u0000\u01f3\u01ea\u0001\u0000\u0000\u0000"+
		"\u01f3\u01ee\u0001\u0000\u0000\u0000\u01f4M\u0001\u0000\u0000\u0000\u01f5"+
		"\u01f6\u0005k\u0000\u0000\u01f6\u01f7\u0003V+\u0000\u01f7O\u0001\u0000"+
		"\u0000\u0000\u01f8\u01f9\u0007\u0004\u0000\u0000\u01f9\u01fe\u0003R)\u0000"+
		"\u01fa\u01fb\u0005i\u0000\u0000\u01fb\u01fd\u0003R)\u0000\u01fc\u01fa"+
		"\u0001\u0000\u0000\u0000\u01fd\u0200\u0001\u0000\u0000\u0000\u01fe\u01fc"+
		"\u0001\u0000\u0000\u0000\u01fe\u01ff\u0001\u0000\u0000\u0000\u01ff\u0201"+
		"\u0001\u0000\u0000\u0000\u0200\u01fe\u0001\u0000\u0000\u0000\u0201\u0202"+
		"\u0003\f\u0006\u0000\u0202\u020f\u0001\u0000\u0000\u0000\u0203\u0204\u0005"+
		"\n\u0000\u0000\u0204\u0209\u0003T*\u0000\u0205\u0206\u0005i\u0000\u0000"+
		"\u0206\u0208\u0003T*\u0000\u0207\u0205\u0001\u0000\u0000\u0000\u0208\u020b"+
		"\u0001\u0000\u0000\u0000\u0209\u0207\u0001\u0000\u0000\u0000\u0209\u020a"+
		"\u0001\u0000\u0000\u0000\u020a\u020c\u0001\u0000\u0000\u0000\u020b\u0209"+
		"\u0001\u0000\u0000\u0000\u020c\u020d\u0003\f\u0006\u0000\u020d\u020f\u0001"+
		"\u0000\u0000\u0000\u020e\u01f8\u0001\u0000\u0000\u0000\u020e\u0203\u0001"+
		"\u0000\u0000\u0000\u020fQ\u0001\u0000\u0000\u0000\u0210\u0213\u0003V+"+
		"\u0000\u0211\u0212\u00055\u0000\u0000\u0212\u0214\u0003\u0084B\u0000\u0213"+
		"\u0211\u0001\u0000\u0000\u0000\u0213\u0214\u0001\u0000\u0000\u0000\u0214"+
		"\u021a\u0001\u0000\u0000\u0000\u0215\u0216\u0003F#\u0000\u0216\u0217\u0005"+
		"5\u0000\u0000\u0217\u0218\u0003\u0084B\u0000\u0218\u021a\u0001\u0000\u0000"+
		"\u0000\u0219\u0210\u0001\u0000\u0000\u0000\u0219\u0215\u0001\u0000\u0000"+
		"\u0000\u021aS\u0001\u0000\u0000\u0000\u021b\u021e\u0003V+\u0000\u021c"+
		"\u021e\u0003F#\u0000\u021d\u021b\u0001\u0000\u0000\u0000\u021d\u021c\u0001"+
		"\u0000\u0000\u0000\u021e\u021f\u0001\u0000\u0000\u0000\u021f\u0220\u0005"+
		"5\u0000\u0000\u0220\u0221\u0003\u0084B\u0000\u0221U\u0001\u0000\u0000"+
		"\u0000\u0222\u022c\u00054\u0000\u0000\u0223\u0224\u0004+\u0002\u0000\u0224"+
		"\u022c\u0005,\u0000\u0000\u0225\u022c\u0005-\u0000\u0000\u0226\u022c\u0005"+
		".\u0000\u0000\u0227\u022c\u0005/\u0000\u0000\u0228\u022c\u00050\u0000"+
		"\u0000\u0229\u022c\u00051\u0000\u0000\u022a\u022c\u00052\u0000\u0000\u022b"+
		"\u0222\u0001\u0000\u0000\u0000\u022b\u0223\u0001\u0000\u0000\u0000\u022b"+
		"\u0225\u0001\u0000\u0000\u0000\u022b\u0226\u0001\u0000\u0000\u0000\u022b"+
		"\u0227\u0001\u0000\u0000\u0000\u022b\u0228\u0001\u0000\u0000\u0000\u022b"+
		"\u0229\u0001\u0000\u0000\u0000\u022b\u022a\u0001\u0000\u0000\u0000\u022c"+
		"W\u0001\u0000\u0000\u0000\u022d\u022e\u0005b\u0000\u0000\u022e\u0244\u0005"+
		"c\u0000\u0000\u022f\u0230\u0005b\u0000\u0000\u0230\u0231\u0003^/\u0000"+
		"\u0231\u0232\u0005c\u0000\u0000\u0232\u0244\u0001\u0000\u0000\u0000\u0233"+
		"\u0234\u0005b\u0000\u0000\u0234\u0239\u0003Z-\u0000\u0235\u0236\u0005"+
		"i\u0000\u0000\u0236\u0238\u0003Z-\u0000\u0237\u0235\u0001\u0000\u0000"+
		"\u0000\u0238\u023b\u0001\u0000\u0000\u0000\u0239\u0237\u0001\u0000\u0000"+
		"\u0000\u0239\u023a\u0001\u0000\u0000\u0000\u023a\u023f\u0001\u0000\u0000"+
		"\u0000\u023b\u0239\u0001\u0000\u0000\u0000\u023c\u023d\u0005i\u0000\u0000"+
		"\u023d\u0240\u0003^/\u0000\u023e\u0240\u0005i\u0000\u0000\u023f\u023c"+
		"\u0001\u0000\u0000\u0000\u023f\u023e\u0001\u0000\u0000\u0000\u023f\u0240"+
		"\u0001\u0000\u0000\u0000\u0240\u0241\u0001\u0000\u0000\u0000\u0241\u0242"+
		"\u0005c\u0000\u0000\u0242\u0244\u0001\u0000\u0000\u0000\u0243\u022d\u0001"+
		"\u0000\u0000\u0000\u0243\u022f\u0001\u0000\u0000\u0000\u0243\u0233\u0001"+
		"\u0000\u0000\u0000\u0244Y\u0001\u0000\u0000\u0000\u0245\u0246\u0003J%"+
		"\u0000\u0246[\u0001\u0000\u0000\u0000\u0247\u024a\u0003V+\u0000\u0248"+
		"\u024a\u0003F#\u0000\u0249\u0247\u0001\u0000\u0000\u0000\u0249\u0248\u0001"+
		"\u0000\u0000\u0000\u024a]\u0001\u0000\u0000\u0000\u024b\u024c\u0005k\u0000"+
		"\u0000\u024c\u024d\u0003\\.\u0000\u024d_\u0001\u0000\u0000\u0000\u024e"+
		"\u024f\u0003\u0002\u0001\u0000\u024fa\u0001\u0000\u0000\u0000\u0250\u0252"+
		"\u0005,\u0000\u0000\u0251\u0250\u0001\u0000\u0000\u0000\u0251\u0252\u0001"+
		"\u0000\u0000\u0000\u0252\u0253\u0001\u0000\u0000\u0000\u0253\u0255\u0005"+
		"\u0014\u0000\u0000\u0254\u0256\u0005A\u0000\u0000\u0255\u0254\u0001\u0000"+
		"\u0000\u0000\u0255\u0256\u0001\u0000\u0000\u0000\u0256\u0257\u0001\u0000"+
		"\u0000\u0000\u0257\u0258\u0003V+\u0000\u0258\u0259\u0003X,\u0000\u0259"+
		"\u025a\u0003`0\u0000\u025ac\u0001\u0000\u0000\u0000\u025b\u025d\u0005"+
		",\u0000\u0000\u025c\u025b\u0001\u0000\u0000\u0000\u025c\u025d\u0001\u0000"+
		"\u0000\u0000\u025d\u025e\u0001\u0000\u0000\u0000\u025e\u0260\u0005\u0014"+
		"\u0000\u0000\u025f\u0261\u0005A\u0000\u0000\u0260\u025f\u0001\u0000\u0000"+
		"\u0000\u0260\u0261\u0001\u0000\u0000\u0000\u0261\u0263\u0001\u0000\u0000"+
		"\u0000\u0262\u0264\u0003V+\u0000\u0263\u0262\u0001\u0000\u0000\u0000\u0263"+
		"\u0264\u0001\u0000\u0000\u0000\u0264\u0265\u0001\u0000\u0000\u0000\u0265"+
		"\u0266\u0003X,\u0000\u0266\u0267\u0003`0\u0000\u0267e\u0001\u0000\u0000"+
		"\u0000\u0268\u026a\u00043\u0003\u0000\u0269\u026b\u0005,\u0000\u0000\u026a"+
		"\u0269\u0001\u0000\u0000\u0000\u026a\u026b\u0001\u0000\u0000\u0000\u026b"+
		"\u026c\u0001\u0000\u0000\u0000\u026c\u026d\u0003h4\u0000\u026d\u0270\u0005"+
		"a\u0000\u0000\u026e\u0271\u0003`0\u0000\u026f\u0271\u0003\u0084B\u0000"+
		"\u0270\u026e\u0001\u0000\u0000\u0000\u0270\u026f\u0001\u0000\u0000\u0000"+
		"\u0271g\u0001\u0000\u0000\u0000\u0272\u0275\u0003X,\u0000\u0273\u0275"+
		"\u0003V+\u0000\u0274\u0272\u0001\u0000\u0000\u0000\u0274\u0273\u0001\u0000"+
		"\u0000\u0000\u0275i\u0001\u0000\u0000\u0000\u0276\u0278\u0005,\u0000\u0000"+
		"\u0277\u0276\u0001\u0000\u0000\u0000\u0277\u0278\u0001\u0000\u0000\u0000"+
		"\u0278\u027a\u0001\u0000\u0000\u0000\u0279\u027b\u0005A\u0000\u0000\u027a"+
		"\u0279\u0001\u0000\u0000\u0000\u027a\u027b\u0001\u0000\u0000\u0000\u027b"+
		"\u027e\u0001\u0000\u0000\u0000\u027c\u027f\u0003B!\u0000\u027d\u027f\u0005"+
		"3\u0000\u0000\u027e\u027c\u0001\u0000\u0000\u0000\u027e\u027d\u0001\u0000"+
		"\u0000\u0000\u027f\u0280\u0001\u0000\u0000\u0000\u0280\u0281\u0003X,\u0000"+
		"\u0281\u0282\u0003`0\u0000\u0282\u0296\u0001\u0000\u0000\u0000\u0283\u0286"+
		"\u0005/\u0000\u0000\u0284\u0287\u0003B!\u0000\u0285\u0287\u00053\u0000"+
		"\u0000\u0286\u0284\u0001\u0000\u0000\u0000\u0286\u0285\u0001\u0000\u0000"+
		"\u0000\u0287\u0288\u0001\u0000\u0000\u0000\u0288\u0289\u0005b\u0000\u0000"+
		"\u0289\u028a\u0005c\u0000\u0000\u028a\u0296\u0003`0\u0000\u028b\u028e"+
		"\u00050\u0000\u0000\u028c\u028f\u0003B!\u0000\u028d\u028f\u00053\u0000"+
		"\u0000\u028e\u028c\u0001\u0000\u0000\u0000\u028e\u028d\u0001\u0000\u0000"+
		"\u0000\u028f\u0290\u0001\u0000\u0000\u0000\u0290\u0291\u0005b\u0000\u0000"+
		"\u0291\u0292\u0003\\.\u0000\u0292\u0293\u0005c\u0000\u0000\u0293\u0294"+
		"\u0003`0\u0000\u0294\u0296\u0001\u0000\u0000\u0000\u0295\u0277\u0001\u0000"+
		"\u0000\u0000\u0295\u0283\u0001\u0000\u0000\u0000\u0295\u028b\u0001\u0000"+
		"\u0000\u0000\u0296k\u0001\u0000\u0000\u0000\u0297\u0298\u0005\t\u0000"+
		"\u0000\u0298\u029b\u0003V+\u0000\u0299\u029a\u0005\u0011\u0000\u0000\u029a"+
		"\u029c\u0003\u0084B\u0000\u029b\u0299\u0001\u0000\u0000\u0000\u029b\u029c"+
		"\u0001\u0000\u0000\u0000\u029c\u029d\u0001\u0000\u0000\u0000\u029d\u029e"+
		"\u0003p8\u0000\u029em\u0001\u0000\u0000\u0000\u029f\u02a1\u0005\t\u0000"+
		"\u0000\u02a0\u02a2\u0003V+\u0000\u02a1\u02a0\u0001\u0000\u0000\u0000\u02a1"+
		"\u02a2\u0001\u0000\u0000\u0000\u02a2\u02a5\u0001\u0000\u0000\u0000\u02a3"+
		"\u02a4\u0005\u0011\u0000\u0000\u02a4\u02a6\u0003\u0084B\u0000\u02a5\u02a3"+
		"\u0001\u0000\u0000\u0000\u02a5\u02a6\u0001\u0000\u0000\u0000\u02a6\u02a7"+
		"\u0001\u0000\u0000\u0000\u02a7\u02a8\u0003p8\u0000\u02a8o\u0001\u0000"+
		"\u0000\u0000\u02a9\u02ad\u0005f\u0000\u0000\u02aa\u02ac\u0003r9\u0000"+
		"\u02ab\u02aa\u0001\u0000\u0000\u0000\u02ac\u02af\u0001\u0000\u0000\u0000"+
		"\u02ad\u02ab\u0001\u0000\u0000\u0000\u02ad\u02ae\u0001\u0000\u0000\u0000"+
		"\u02ae\u02b0\u0001\u0000\u0000\u0000\u02af\u02ad\u0001\u0000\u0000\u0000"+
		"\u02b0\u02b1\u0005g\u0000\u0000\u02b1q\u0001\u0000\u0000\u0000\u02b2\u02b4"+
		"\u0005.\u0000\u0000\u02b3\u02b2\u0001\u0000\u0000\u0000\u02b3\u02b4\u0001"+
		"\u0000\u0000\u0000\u02b4\u02b5\u0001\u0000\u0000\u0000\u02b5\u02c8\u0003"+
		"j5\u0000\u02b6\u02b8\u0005.\u0000\u0000\u02b7\u02b6\u0001\u0000\u0000"+
		"\u0000\u02b7\u02b8\u0001\u0000\u0000\u0000\u02b8\u02bb\u0001\u0000\u0000"+
		"\u0000\u02b9\u02bc\u0003B!\u0000\u02ba\u02bc\u00053\u0000\u0000\u02bb"+
		"\u02b9\u0001\u0000\u0000\u0000\u02bb\u02ba\u0001\u0000\u0000\u0000\u02bc"+
		"\u02bf\u0001\u0000\u0000\u0000\u02bd\u02be\u00055\u0000\u0000\u02be\u02c0"+
		"\u0003\u0084B\u0000\u02bf\u02bd\u0001\u0000\u0000\u0000\u02bf\u02c0\u0001"+
		"\u0000\u0000\u0000\u02c0\u02c2\u0001\u0000\u0000\u0000\u02c1\u02c3\u0005"+
		"h\u0000\u0000\u02c2\u02c1\u0001\u0000\u0000\u0000\u02c2\u02c3\u0001\u0000"+
		"\u0000\u0000\u02c3\u02c8\u0001\u0000\u0000\u0000\u02c4\u02c5\u0005.\u0000"+
		"\u0000\u02c5\u02c8\u0003\u0002\u0001\u0000\u02c6\u02c8\u0005h\u0000\u0000"+
		"\u02c7\u02b3\u0001\u0000\u0000\u0000\u02c7\u02b7\u0001\u0000\u0000\u0000"+
		"\u02c7\u02c4\u0001\u0000\u0000\u0000\u02c7\u02c6\u0001\u0000\u0000\u0000"+
		"\u02c8s\u0001\u0000\u0000\u0000\u02c9\u02ca\u0005\u0016\u0000\u0000\u02ca"+
		"\u02cb\u0003v;\u0000\u02cb\u02cc\u00051\u0000\u0000\u02cc\u02ce\u0003"+
		"0\u0018\u0000\u02cd\u02cf\u0005h\u0000\u0000\u02ce\u02cd\u0001\u0000\u0000"+
		"\u0000\u02ce\u02cf\u0001\u0000\u0000\u0000\u02cf\u02d6\u0001\u0000\u0000"+
		"\u0000\u02d0\u02d1\u0005\u0016\u0000\u0000\u02d1\u02d3\u00030\u0018\u0000"+
		"\u02d2\u02d4\u0005h\u0000\u0000\u02d3\u02d2\u0001\u0000\u0000\u0000\u02d3"+
		"\u02d4\u0001\u0000\u0000\u0000\u02d4\u02d6\u0001\u0000\u0000\u0000\u02d5"+
		"\u02c9\u0001\u0000\u0000\u0000\u02d5\u02d0\u0001\u0000\u0000\u0000\u02d6"+
		"u\u0001\u0000\u0000\u0000\u02d7\u02dd\u0003V+\u0000\u02d8\u02db\u0005"+
		"i\u0000\u0000\u02d9\u02dc\u0003x<\u0000\u02da\u02dc\u0003z=\u0000\u02db"+
		"\u02d9\u0001\u0000\u0000\u0000\u02db\u02da\u0001\u0000\u0000\u0000\u02dc"+
		"\u02de\u0001\u0000\u0000\u0000\u02dd\u02d8\u0001\u0000\u0000\u0000\u02dd"+
		"\u02de\u0001\u0000\u0000\u0000\u02de\u02e2\u0001\u0000\u0000\u0000\u02df"+
		"\u02e2\u0003x<\u0000\u02e0\u02e2\u0003z=\u0000\u02e1\u02d7\u0001\u0000"+
		"\u0000\u0000\u02e1\u02df\u0001\u0000\u0000\u0000\u02e1\u02e0\u0001\u0000"+
		"\u0000\u0000\u02e2w\u0001\u0000\u0000\u0000\u02e3\u02e4\u0005A\u0000\u0000"+
		"\u02e4\u02e5\u00052\u0000\u0000\u02e5\u02e6\u0003V+\u0000\u02e6y\u0001"+
		"\u0000\u0000\u0000\u02e7\u02f3\u0005f\u0000\u0000\u02e8\u02ed\u0003|>"+
		"\u0000\u02e9\u02ea\u0005i\u0000\u0000\u02ea\u02ec\u0003|>\u0000\u02eb"+
		"\u02e9\u0001\u0000\u0000\u0000\u02ec\u02ef\u0001\u0000\u0000\u0000\u02ed"+
		"\u02eb\u0001\u0000\u0000\u0000\u02ed\u02ee\u0001\u0000\u0000\u0000\u02ee"+
		"\u02f1\u0001\u0000\u0000\u0000\u02ef\u02ed\u0001\u0000\u0000\u0000\u02f0"+
		"\u02f2\u0005i\u0000\u0000\u02f1\u02f0\u0001\u0000\u0000\u0000\u02f1\u02f2"+
		"\u0001\u0000\u0000\u0000\u02f2\u02f4\u0001\u0000\u0000\u0000\u02f3\u02e8"+
		"\u0001\u0000\u0000\u0000\u02f3\u02f4\u0001\u0000\u0000\u0000\u02f4\u02f5"+
		"\u0001\u0000\u0000\u0000\u02f5\u02f6\u0005g\u0000\u0000\u02f6{\u0001\u0000"+
		"\u0000\u0000\u02f7\u02fa\u0003V+\u0000\u02f8\u02f9\u00052\u0000\u0000"+
		"\u02f9\u02fb\u0003V+\u0000\u02fa\u02f8\u0001\u0000\u0000\u0000\u02fa\u02fb"+
		"\u0001\u0000\u0000\u0000\u02fb}\u0001\u0000\u0000\u0000\u02fc\u02fd\u0005"+
		"\u0010\u0000\u0000\u02fd\u0304\u0005\f\u0000\u0000\u02fe\u0305\u0003b"+
		"1\u0000\u02ff\u0305\u0003l6\u0000\u0300\u0302\u0003\u0084B\u0000\u0301"+
		"\u0303\u0005h\u0000\u0000\u0302\u0301\u0001\u0000\u0000\u0000\u0302\u0303"+
		"\u0001\u0000\u0000\u0000\u0303\u0305\u0001\u0000\u0000\u0000\u0304\u02fe"+
		"\u0001\u0000\u0000\u0000\u0304\u02ff\u0001\u0000\u0000\u0000\u0304\u0300"+
		"\u0001\u0000\u0000\u0000\u0305\u0321\u0001\u0000\u0000\u0000\u0306\u030a"+
		"\u0005\u0010\u0000\u0000\u0307\u030b\u0003P(\u0000\u0308\u030b\u0003b"+
		"1\u0000\u0309\u030b\u0003l6\u0000\u030a\u0307\u0001\u0000\u0000\u0000"+
		"\u030a\u0308\u0001\u0000\u0000\u0000\u030a\u0309\u0001\u0000\u0000\u0000"+
		"\u030b\u0321\u0001\u0000\u0000\u0000\u030c\u030d\u0005\u0010\u0000\u0000"+
		"\u030d\u0310\u0005A\u0000\u0000\u030e\u030f\u00052\u0000\u0000\u030f\u0311"+
		"\u0003V+\u0000\u0310\u030e\u0001\u0000\u0000\u0000\u0310\u0311\u0001\u0000"+
		"\u0000\u0000\u0311\u0312\u0001\u0000\u0000\u0000\u0312\u0313\u00051\u0000"+
		"\u0000\u0313\u0315\u00030\u0018\u0000\u0314\u0316\u0005h\u0000\u0000\u0315"+
		"\u0314\u0001\u0000\u0000\u0000\u0315\u0316\u0001\u0000\u0000\u0000\u0316"+
		"\u0321\u0001\u0000\u0000\u0000\u0317\u0318\u0005\u0010\u0000\u0000\u0318"+
		"\u031b\u0003\u0080@\u0000\u0319\u031a\u00051\u0000\u0000\u031a\u031c\u0003"+
		"0\u0018\u0000\u031b\u0319\u0001\u0000\u0000\u0000\u031b\u031c\u0001\u0000"+
		"\u0000\u0000\u031c\u031e\u0001\u0000\u0000\u0000\u031d\u031f\u0005h\u0000"+
		"\u0000\u031e\u031d\u0001\u0000\u0000\u0000\u031e\u031f\u0001\u0000\u0000"+
		"\u0000\u031f\u0321\u0001\u0000\u0000\u0000\u0320\u02fc\u0001\u0000\u0000"+
		"\u0000\u0320\u0306\u0001\u0000\u0000\u0000\u0320\u030c\u0001\u0000\u0000"+
		"\u0000\u0320\u0317\u0001\u0000\u0000\u0000\u0321\u007f\u0001\u0000\u0000"+
		"\u0000\u0322\u032e\u0005f\u0000\u0000\u0323\u0328\u0003\u0082A\u0000\u0324"+
		"\u0325\u0005i\u0000\u0000\u0325\u0327\u0003\u0082A\u0000\u0326\u0324\u0001"+
		"\u0000\u0000\u0000\u0327\u032a\u0001\u0000\u0000\u0000\u0328\u0326\u0001"+
		"\u0000\u0000\u0000\u0328\u0329\u0001\u0000\u0000\u0000\u0329\u032c\u0001"+
		"\u0000\u0000\u0000\u032a\u0328\u0001\u0000\u0000\u0000\u032b\u032d\u0005"+
		"i\u0000\u0000\u032c\u032b\u0001\u0000\u0000\u0000\u032c\u032d\u0001\u0000"+
		"\u0000\u0000\u032d\u032f\u0001\u0000\u0000\u0000\u032e\u0323\u0001\u0000"+
		"\u0000\u0000\u032e\u032f\u0001\u0000\u0000\u0000\u032f\u0330\u0001\u0000"+
		"\u0000\u0000\u0330\u0331\u0005g\u0000\u0000\u0331\u0081\u0001\u0000\u0000"+
		"\u0000\u0332\u0335\u0003V+\u0000\u0333\u0334\u00052\u0000\u0000\u0334"+
		"\u0336\u0003V+\u0000\u0335\u0333\u0001\u0000\u0000\u0000\u0335\u0336\u0001"+
		"\u0000\u0000\u0000\u0336\u0083\u0001\u0000\u0000\u0000\u0337\u0338\u0006"+
		"B\uffff\uffff\u0000\u0338\u0339\u0005\u0019\u0000\u0000\u0339\u033b\u0003"+
		"\u0086C\u0000\u033a\u033c\u0003\u008cF\u0000\u033b\u033a\u0001\u0000\u0000"+
		"\u0000\u033b\u033c\u0001\u0000\u0000\u0000\u033c\u034a\u0001\u0000\u0000"+
		"\u0000\u033d\u033e\u0007\u0005\u0000\u0000\u033e\u034a\u0003\u0084B\u0011"+
		"\u033f\u0341\u0005(\u0000\u0000\u0340\u0342\u0005A\u0000\u0000\u0341\u0340"+
		"\u0001\u0000\u0000\u0000\u0341\u0342\u0001\u0000\u0000\u0000\u0342\u0344"+
		"\u0001\u0000\u0000\u0000\u0343\u0345\u0003\u0084B\u0000\u0344\u0343\u0001"+
		"\u0000\u0000\u0000\u0344\u0345\u0001\u0000\u0000\u0000\u0345\u034a\u0001"+
		"\u0000\u0000\u0000\u0346\u0347\u0004B\u0004\u0000\u0347\u034a\u0003f3"+
		"\u0000\u0348\u034a\u0003\u008aE\u0000\u0349\u0337\u0001\u0000\u0000\u0000"+
		"\u0349\u033d\u0001\u0000\u0000\u0000\u0349\u033f\u0001\u0000\u0000\u0000"+
		"\u0349\u0346\u0001\u0000\u0000\u0000\u0349\u0348\u0001\u0000\u0000\u0000"+
		"\u034a\u0392\u0001\u0000\u0000\u0000\u034b\u034c\n\u0010\u0000\u0000\u034c"+
		"\u034d\u0005Q\u0000\u0000\u034d\u0391\u0003\u0084B\u0010\u034e\u034f\n"+
		"\u000f\u0000\u0000\u034f\u0350\u0007\u0006\u0000\u0000\u0350\u0391\u0003"+
		"\u0084B\u0010\u0351\u0352\n\u000e\u0000\u0000\u0352\u0353\u0007\u0007"+
		"\u0000\u0000\u0353\u0391\u0003\u0084B\u000f\u0354\u0355\n\r\u0000\u0000"+
		"\u0355\u0356\u0007\b\u0000\u0000\u0356\u0391\u0003\u0084B\u000e\u0357"+
		"\u0358\n\f\u0000\u0000\u0358\u0359\u0007\t\u0000\u0000\u0359\u0391\u0003"+
		"\u0084B\r\u035a\u035b\n\u000b\u0000\u0000\u035b\u035c\u0007\n\u0000\u0000"+
		"\u035c\u0391\u0003\u0084B\f\u035d\u035e\n\n\u0000\u0000\u035e\u035f\u0005"+
		"H\u0000\u0000\u035f\u0391\u0003\u0084B\u000b\u0360\u0361\n\t\u0000\u0000"+
		"\u0361\u0362\u0005J\u0000\u0000\u0362\u0391\u0003\u0084B\n\u0363\u0364"+
		"\n\b\u0000\u0000\u0364\u0365\u0005I\u0000\u0000\u0365\u0391\u0003\u0084"+
		"B\t\u0366\u0367\n\u0007\u0000\u0000\u0367\u0368\u0005D\u0000\u0000\u0368"+
		"\u0391\u0003\u0084B\b\u0369\u036a\n\u0006\u0000\u0000\u036a\u036b\u0007"+
		"\u000b\u0000\u0000\u036b\u0391\u0003\u0084B\u0007\u036c\u036d\n\u0005"+
		"\u0000\u0000\u036d\u036e\u0005l\u0000\u0000\u036e\u036f\u0003\u0084B\u0000"+
		"\u036f\u0370\u0005m\u0000\u0000\u0370\u0371\u0003\u0084B\u0005\u0371\u0391"+
		"\u0001\u0000\u0000\u0000\u0372\u0373\n\u0004\u0000\u0000\u0373\u0374\u0003"+
		"\u0090H\u0000\u0374\u0375\u0003\u0084B\u0004\u0375\u0391\u0001\u0000\u0000"+
		"\u0000\u0376\u0377\n\u001a\u0000\u0000\u0377\u0378\u0005j\u0000\u0000"+
		"\u0378\u0391\u0003\u0088D\u0000\u0379\u037a\n\u0019\u0000\u0000\u037a"+
		"\u037b\u0005`\u0000\u0000\u037b\u0391\u0003\u0088D\u0000\u037c\u037d\n"+
		"\u0018\u0000\u0000\u037d\u037e\u0005`\u0000\u0000\u037e\u037f\u0005d\u0000"+
		"\u0000\u037f\u0380\u0003\u0084B\u0000\u0380\u0381\u0005e\u0000\u0000\u0381"+
		"\u0391\u0001\u0000\u0000\u0000\u0382\u0383\n\u0017\u0000\u0000\u0383\u0384"+
		"\u0005d\u0000\u0000\u0384\u0385\u0003\u0084B\u0000\u0385\u0386\u0005e"+
		"\u0000\u0000\u0386\u0391\u0001\u0000\u0000\u0000\u0387\u0388\n\u0016\u0000"+
		"\u0000\u0388\u0391\u00032\u0019\u0000\u0389\u038a\n\u0014\u0000\u0000"+
		"\u038a\u038b\u0005`\u0000\u0000\u038b\u0391\u0003\u008cF\u0000\u038c\u038d"+
		"\n\u0013\u0000\u0000\u038d\u0391\u0003\u008cF\u0000\u038e\u038f\n\u0012"+
		"\u0000\u0000\u038f\u0391\u0007\f\u0000\u0000\u0390\u034b\u0001\u0000\u0000"+
		"\u0000\u0390\u034e\u0001\u0000\u0000\u0000\u0390\u0351\u0001\u0000\u0000"+
		"\u0000\u0390\u0354\u0001\u0000\u0000\u0000\u0390\u0357\u0001\u0000\u0000"+
		"\u0000\u0390\u035a\u0001\u0000\u0000\u0000\u0390\u035d\u0001\u0000\u0000"+
		"\u0000\u0390\u0360\u0001\u0000\u0000\u0000\u0390\u0363\u0001\u0000\u0000"+
		"\u0000\u0390\u0366\u0001\u0000\u0000\u0000\u0390\u0369\u0001\u0000\u0000"+
		"\u0000\u0390\u036c\u0001\u0000\u0000\u0000\u0390\u0372\u0001\u0000\u0000"+
		"\u0000\u0390\u0376\u0001\u0000\u0000\u0000\u0390\u0379\u0001\u0000\u0000"+
		"\u0000\u0390\u037c\u0001\u0000\u0000\u0000\u0390\u0382\u0001\u0000\u0000"+
		"\u0000\u0390\u0387\u0001\u0000\u0000\u0000\u0390\u0389\u0001\u0000\u0000"+
		"\u0000\u0390\u038c\u0001\u0000\u0000\u0000\u0390\u038e\u0001\u0000\u0000"+
		"\u0000\u0391\u0394\u0001\u0000\u0000\u0000\u0392\u0390\u0001\u0000\u0000"+
		"\u0000\u0392\u0393\u0001\u0000\u0000\u0000\u0393\u0085\u0001\u0000\u0000"+
		"\u0000\u0394\u0392\u0001\u0000\u0000\u0000\u0395\u0396\u0006C\uffff\uffff"+
		"\u0000\u0396\u0397\u0005\u0019\u0000\u0000\u0397\u0399\u0003\u0086C\u0000"+
		"\u0398\u039a\u0003\u008cF\u0000\u0399\u0398\u0001\u0000\u0000\u0000\u0399"+
		"\u039a\u0001\u0000\u0000\u0000\u039a\u039d\u0001\u0000\u0000\u0000\u039b"+
		"\u039d\u0003\u008aE\u0000\u039c\u0395\u0001\u0000\u0000\u0000\u039c\u039b"+
		"\u0001\u0000\u0000\u0000\u039d\u03a8\u0001\u0000\u0000\u0000\u039e\u039f"+
		"\n\u0004\u0000\u0000\u039f\u03a0\u0005j\u0000\u0000\u03a0\u03a7\u0003"+
		"\u0088D\u0000\u03a1\u03a2\n\u0003\u0000\u0000\u03a2\u03a3\u0005d\u0000"+
		"\u0000\u03a3\u03a4\u0003\u0084B\u0000\u03a4\u03a5\u0005e\u0000\u0000\u03a5"+
		"\u03a7\u0001\u0000\u0000\u0000\u03a6\u039e\u0001\u0000\u0000\u0000\u03a6"+
		"\u03a1\u0001\u0000\u0000\u0000\u03a7\u03aa\u0001\u0000\u0000\u0000\u03a8"+
		"\u03a6\u0001\u0000\u0000\u0000\u03a8\u03a9\u0001\u0000\u0000\u0000\u03a9"+
		"\u0087\u0001\u0000\u0000\u0000\u03aa\u03a8\u0001\u0000\u0000\u0000\u03ab"+
		"\u03af\u0003V+\u0000\u03ac\u03af\u00053\u0000\u0000\u03ad\u03af\u0007"+
		"\r\u0000\u0000\u03ae\u03ab\u0001\u0000\u0000\u0000\u03ae\u03ac\u0001\u0000"+
		"\u0000\u0000\u03ae\u03ad\u0001\u0000\u0000\u0000\u03af\u0089\u0001\u0000"+
		"\u0000\u0000\u03b0\u03c5\u0005\u001d\u0000\u0000\u03b1\u03c5\u0005\u001b"+
		"\u0000\u0000\u03b2\u03c5\u0003V+\u0000\u03b3\u03c5\u0003.\u0017\u0000"+
		"\u03b4\u03c5\u00032\u0019\u0000\u03b5\u03c5\u00038\u001c\u0000\u03b6\u03c5"+
		"\u0003>\u001f\u0000\u03b7\u03c5\u0003d2\u0000\u03b8\u03c5\u0003n7\u0000"+
		"\u03b9\u03ba\u0005b\u0000\u0000\u03ba\u03bf\u0003\u0084B\u0000\u03bb\u03bc"+
		"\u0005i\u0000\u0000\u03bc\u03be\u0003\u0084B\u0000\u03bd\u03bb\u0001\u0000"+
		"\u0000\u0000\u03be\u03c1\u0001\u0000\u0000\u0000\u03bf\u03bd\u0001\u0000"+
		"\u0000\u0000\u03bf\u03c0\u0001\u0000\u0000\u0000\u03c0\u03c2\u0001\u0000"+
		"\u0000\u0000\u03c1\u03bf\u0001\u0000\u0000\u0000\u03c2\u03c3\u0005c\u0000"+
		"\u0000\u03c3\u03c5\u0001\u0000\u0000\u0000\u03c4\u03b0\u0001\u0000\u0000"+
		"\u0000\u03c4\u03b1\u0001\u0000\u0000\u0000\u03c4\u03b2\u0001\u0000\u0000"+
		"\u0000\u03c4\u03b3\u0001\u0000\u0000\u0000\u03c4\u03b4\u0001\u0000\u0000"+
		"\u0000\u03c4\u03b5\u0001\u0000\u0000\u0000\u03c4\u03b6\u0001\u0000\u0000"+
		"\u0000\u03c4\u03b7\u0001\u0000\u0000\u0000\u03c4\u03b8\u0001\u0000\u0000"+
		"\u0000\u03c4\u03b9\u0001\u0000\u0000\u0000\u03c5\u008b\u0001\u0000\u0000"+
		"\u0000\u03c6\u03d2\u0005b\u0000\u0000\u03c7\u03cc\u0003\u008eG\u0000\u03c8"+
		"\u03c9\u0005i\u0000\u0000\u03c9\u03cb\u0003\u008eG\u0000\u03ca\u03c8\u0001"+
		"\u0000\u0000\u0000\u03cb\u03ce\u0001\u0000\u0000\u0000\u03cc\u03ca\u0001"+
		"\u0000\u0000\u0000\u03cc\u03cd\u0001\u0000\u0000\u0000\u03cd\u03d0\u0001"+
		"\u0000\u0000\u0000\u03ce\u03cc\u0001\u0000\u0000\u0000\u03cf\u03d1\u0005"+
		"i\u0000\u0000\u03d0\u03cf\u0001\u0000\u0000\u0000\u03d0\u03d1\u0001\u0000"+
		"\u0000\u0000\u03d1\u03d3\u0001\u0000\u0000\u0000\u03d2\u03c7\u0001\u0000"+
		"\u0000\u0000\u03d2\u03d3\u0001\u0000\u0000\u0000\u03d3\u03d4\u0001\u0000"+
		"\u0000\u0000\u03d4\u03d5\u0005c\u0000\u0000\u03d5\u008d\u0001\u0000\u0000"+
		"\u0000\u03d6\u03d9\u00036\u001b\u0000\u03d7\u03d9\u0003\u0084B\u0000\u03d8"+
		"\u03d6\u0001\u0000\u0000\u0000\u03d8\u03d7\u0001\u0000\u0000\u0000\u03d9"+
		"\u008f\u0001\u0000\u0000\u0000\u03da\u03db\u0007\u000e\u0000\u0000\u03db"+
		"\u0091\u0001\u0000\u0000\u0000y\u0095\u009e\u00b5\u00c4\u00c8\u00d2\u00d8"+
		"\u00e6\u00f2\u00f9\u00fc\u0106\u010e\u0118\u0124\u0128\u0146\u014a\u014d"+
		"\u0152\u0155\u015b\u015e\u0164\u0168\u0177\u0181\u018a\u018e\u0193\u0199"+
		"\u01a1\u01a5\u01a7\u01b2\u01bb\u01c3\u01c8\u01d2\u01d7\u01d9\u01db\u01de"+
		"\u01e1\u01e8\u01f1\u01f3\u01fe\u0209\u020e\u0213\u0219\u021d\u022b\u0239"+
		"\u023f\u0243\u0249\u0251\u0255\u025c\u0260\u0263\u026a\u0270\u0274\u0277"+
		"\u027a\u027e\u0286\u028e\u0295\u029b\u02a1\u02a5\u02ad\u02b3\u02b7\u02bb"+
		"\u02bf\u02c2\u02c7\u02ce\u02d3\u02d5\u02db\u02dd\u02e1\u02ed\u02f1\u02f3"+
		"\u02fa\u0302\u0304\u030a\u0310\u0315\u031b\u031e\u0320\u0328\u032c\u032e"+
		"\u0335\u033b\u0341\u0344\u0349\u0390\u0392\u0399\u039c\u03a6\u03a8\u03ae"+
		"\u03bf\u03c4\u03cc\u03d0\u03d2\u03d8";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}