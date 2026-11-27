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
		STRING=1, TEMPLATE_STRING=2, UNTERMINATED_COMMENT=3, UNTERMINATED_STRING=4, 
		UNTERMINATED_TEMPLATE=5, BREAK=6, CASE=7, CATCH=8, CLASS=9, CONST=10, 
		CONTINUE=11, DEFAULT=12, DELETE=13, DO=14, ELSE=15, EXPORT=16, EXTENDS=17, 
		FINALLY=18, FOR=19, FUNCTION=20, IF=21, IMPORT=22, IN=23, INSTANCEOF=24, 
		NEW=25, RETURN=26, SUPER=27, SWITCH=28, THIS=29, THROW=30, TRY=31, TYPEOF=32, 
		VAR=33, VOID=34, WHILE=35, AWAIT=36, DEBUGGER=37, ENUM=38, WITH=39, YIELD=40, 
		LET=41, BOOLEAN=42, NULL=43, IDENTIFIER=44, ASSIGN=45, EQUALS=46, STRICT_EQUALS=47, 
		NOT=48, NOT_EQUALS=49, STRICT_NOT_EQUALS=50, LT=51, GT=52, LE=53, GE=54, 
		PLUS=55, MINUS=56, MULTIPLY=57, DIVIDE=58, MOD=59, AND=60, OR=61, INCREMENT=62, 
		DECREMENT=63, BIT_AND=64, BIT_OR=65, BIT_XOR=66, BIT_NOT=67, SHL=68, SHR=69, 
		USHR=70, PLUS_ASSIGN=71, MINUS_ASSIGN=72, EXPONENTIATION=73, EXPONENTIATION_ASSIGN=74, 
		MULTIPLY_ASSIGN=75, DIVIDE_ASSIGN=76, MOD_ASSIGN=77, BIT_AND_ASSIGN=78, 
		BIT_OR_ASSIGN=79, BIT_XOR_ASSIGN=80, SHL_ASSIGN=81, SHR_ASSIGN=82, USHR_ASSIGN=83, 
		AND_ASSIGN=84, OR_ASSIGN=85, NULLISH_COALESCING=86, NULLISH_ASSIGN=87, 
		OPTIONAL_CHAINING=88, ARROW=89, OPEN_PAREN=90, CLOSE_PAREN=91, OPEN_BRACKET=92, 
		CLOSE_BRACKET=93, OPEN_BRACE=94, CLOSE_BRACE=95, SEMI_COLON=96, COMMA=97, 
		DOT=98, ELLIPSIS=99, QUESTION=100, COLON=101, BIGINT=102, HEX_NUMBER=103, 
		OCTAL_NUMBER=104, INVALID_OCTAL_NUMBER=105, BINARY_NUMBER=106, INVALID_BINARY_NUMBER=107, 
		FLOAT=108, INVALID_EXPONENT=109, INTEGER=110, INVALID_HEX_NUMBER=111, 
		INVALID_NUMBER_SUFFIX=112, LINE_COMMENT=113, WS=114, ERROR_TOKEN=115, 
		BLOCK_COMMENT_END=116, BLOCK_COMMENT_START=117, STRING_START_DOUBLE=118, 
		STRING_START_SINGLE=119, TEMPLATE_START=120;
	public static final int
		RULE_program = 0, RULE_var_declaration = 1, RULE_expression = 2;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "var_declaration", "expression"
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
			null, "'='", "'=='", "'==='", "'!'", "'!='", "'!=='", "'<'", "'>'", "'<='", 
			"'>='", "'+'", "'-'", "'*'", "'/'", "'%'", "'&&'", "'||'", "'++'", "'--'", 
			"'&'", "'|'", "'^'", "'~'", "'<<'", "'>>'", "'>>>'", "'+='", "'-='", 
			"'**'", "'**='", "'*='", "'/='", "'%='", "'&='", "'|='", "'^='", "'<<='", 
			"'>>='", "'>>>='", "'&&='", "'||='", "'??'", "'??='", "'?.'", "'=>'", 
			"'('", "')'", "'['", "']'", "'{'", "'}'", "';'", "','", "'.'", "'...'", 
			"'?'", "':'", null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, "'*/'", "'/*'", "'\"'", "'''", "'`'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "STRING", "TEMPLATE_STRING", "UNTERMINATED_COMMENT", "UNTERMINATED_STRING", 
			"UNTERMINATED_TEMPLATE", "BREAK", "CASE", "CATCH", "CLASS", "CONST", 
			"CONTINUE", "DEFAULT", "DELETE", "DO", "ELSE", "EXPORT", "EXTENDS", "FINALLY", 
			"FOR", "FUNCTION", "IF", "IMPORT", "IN", "INSTANCEOF", "NEW", "RETURN", 
			"SUPER", "SWITCH", "THIS", "THROW", "TRY", "TYPEOF", "VAR", "VOID", "WHILE", 
			"AWAIT", "DEBUGGER", "ENUM", "WITH", "YIELD", "LET", "BOOLEAN", "NULL", 
			"IDENTIFIER", "ASSIGN", "EQUALS", "STRICT_EQUALS", "NOT", "NOT_EQUALS", 
			"STRICT_NOT_EQUALS", "LT", "GT", "LE", "GE", "PLUS", "MINUS", "MULTIPLY", 
			"DIVIDE", "MOD", "AND", "OR", "INCREMENT", "DECREMENT", "BIT_AND", "BIT_OR", 
			"BIT_XOR", "BIT_NOT", "SHL", "SHR", "USHR", "PLUS_ASSIGN", "MINUS_ASSIGN", 
			"EXPONENTIATION", "EXPONENTIATION_ASSIGN", "MULTIPLY_ASSIGN", "DIVIDE_ASSIGN", 
			"MOD_ASSIGN", "BIT_AND_ASSIGN", "BIT_OR_ASSIGN", "BIT_XOR_ASSIGN", "SHL_ASSIGN", 
			"SHR_ASSIGN", "USHR_ASSIGN", "AND_ASSIGN", "OR_ASSIGN", "NULLISH_COALESCING", 
			"NULLISH_ASSIGN", "OPTIONAL_CHAINING", "ARROW", "OPEN_PAREN", "CLOSE_PAREN", 
			"OPEN_BRACKET", "CLOSE_BRACKET", "OPEN_BRACE", "CLOSE_BRACE", "SEMI_COLON", 
			"COMMA", "DOT", "ELLIPSIS", "QUESTION", "COLON", "BIGINT", "HEX_NUMBER", 
			"OCTAL_NUMBER", "INVALID_OCTAL_NUMBER", "BINARY_NUMBER", "INVALID_BINARY_NUMBER", 
			"FLOAT", "INVALID_EXPONENT", "INTEGER", "INVALID_HEX_NUMBER", "INVALID_NUMBER_SUFFIX", 
			"LINE_COMMENT", "WS", "ERROR_TOKEN", "BLOCK_COMMENT_END", "BLOCK_COMMENT_START", 
			"STRING_START_DOUBLE", "STRING_START_SINGLE", "TEMPLATE_START"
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
		public Var_declarationContext var_declaration() {
			return getRuleContext(Var_declarationContext.class,0);
		}
		public TerminalNode EOF() { return getToken(MiniJSParser.EOF, 0); }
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
			enterOuterAlt(_localctx, 1);
			{
			setState(6);
			var_declaration();
			setState(7);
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
	public static class Var_declarationContext extends ParserRuleContext {
		public TerminalNode LET() { return getToken(MiniJSParser.LET, 0); }
		public TerminalNode IDENTIFIER() { return getToken(MiniJSParser.IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(MiniJSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMI_COLON() { return getToken(MiniJSParser.SEMI_COLON, 0); }
		public Var_declarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_var_declaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).enterVar_declaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof MiniJSParserListener ) ((MiniJSParserListener)listener).exitVar_declaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MiniJSParserVisitor ) return ((MiniJSParserVisitor<? extends T>)visitor).visitVar_declaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Var_declarationContext var_declaration() throws RecognitionException {
		Var_declarationContext _localctx = new Var_declarationContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_var_declaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(9);
			match(LET);
			setState(10);
			match(IDENTIFIER);
			setState(11);
			match(ASSIGN);
			setState(12);
			expression();
			setState(13);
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
	public static class ExpressionContext extends ParserRuleContext {
		public TerminalNode INTEGER() { return getToken(MiniJSParser.INTEGER, 0); }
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
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_expression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(15);
			match(INTEGER);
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

	public static final String _serializedATN =
		"\u0004\u0001x\u0012\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0000\u0000\u0003\u0000\u0002\u0004\u0000\u0000\u000e"+
		"\u0000\u0006\u0001\u0000\u0000\u0000\u0002\t\u0001\u0000\u0000\u0000\u0004"+
		"\u000f\u0001\u0000\u0000\u0000\u0006\u0007\u0003\u0002\u0001\u0000\u0007"+
		"\b\u0005\u0000\u0000\u0001\b\u0001\u0001\u0000\u0000\u0000\t\n\u0005)"+
		"\u0000\u0000\n\u000b\u0005,\u0000\u0000\u000b\f\u0005-\u0000\u0000\f\r"+
		"\u0003\u0004\u0002\u0000\r\u000e\u0005`\u0000\u0000\u000e\u0003\u0001"+
		"\u0000\u0000\u0000\u000f\u0010\u0005n\u0000\u0000\u0010\u0005\u0001\u0000"+
		"\u0000\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}