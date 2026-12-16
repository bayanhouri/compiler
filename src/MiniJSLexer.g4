lexer grammar MiniJSLexer;

tokens {
    STRING,
    UNTERMINATED_COMMENT,
    UNTERMINATED_STRING,
    UNTERMINATED_TEMPLATE,
    TEMPLATE_CHUNK
}

@lexer::members {
    private Token lastToken = null;

    @Override
    public Token nextToken() {
        Token next = super.nextToken();
        if (next.getChannel() == DEFAULT_TOKEN_CHANNEL) {
            this.lastToken = next;
        }
        return next;
    }

    private boolean isRegexPossible() {
        if (this.lastToken == null) {
            return true;
        }
        switch (this.lastToken.getType()) {
            case IDENTIFIER:
            case PRIVATE_IDENTIFIER:
            case NULL:
            case BOOLEAN:
            case THIS:
            case SUPER:
            case INTEGER:
            case FLOAT:
            case HEX_NUMBER:
            case OCTAL_NUMBER:
            case BINARY_NUMBER:
            case BIGINT:
            case STRING:
            case TEMPLATE_END:
            case REGEX:
            case CLOSE_PAREN:
            case CLOSE_BRACKET:
            case CLOSE_BRACE:
            case INCREMENT:
            case DECREMENT:
            case ASYNC:
            case OF:
            case STATIC:
            case GET:
            case SET:
            case FROM:
            case AS:
                return false;
            default:
                return true;
        }
    }

    @Override
    public Token emitEOF() {
        if (_mode == TEMPLATE_MODE) {
            _type = UNTERMINATED_TEMPLATE;
            _channel = DEFAULT_TOKEN_CHANNEL;
            _mode = DEFAULT_MODE;
            _modeStack.clear();
            return emit();
        }
        return super.emitEOF();
    }
}


BREAK      : 'break' ;          CASE     : 'case' ;      CATCH    : 'catch' ;
CLASS      : 'class' ;          CONST    : 'const' ;     CONTINUE : 'continue' ;
DEFAULT    : 'default' ;        DELETE   : 'delete' ;    DO       : 'do' ;
ELSE       : 'else' ;           EXPORT   : 'export' ;    EXTENDS  : 'extends' ;
FINALLY    : 'finally' ;        FOR      : 'for' ;       FUNCTION : 'function' ;
IF         : 'if' ;             IMPORT   : 'import' ;    IN       : 'in' ;
INSTANCEOF : 'instanceof' ;     NEW      : 'new' ;       RETURN   : 'return' ;
SUPER      : 'super' ;          SWITCH   : 'switch' ;    THIS     : 'this' ;
THROW      : 'throw' ;          TRY      : 'try' ;       TYPEOF   : 'typeof' ;
VAR        : 'var' ;            VOID     : 'void' ;      WHILE    : 'while' ;
AWAIT      : 'await' ;          DEBUGGER : 'debugger' ;  ENUM     : 'enum' ;
WITH       : 'with' ;           YIELD    : 'yield' ;     LET      : 'let' ;
BOOLEAN    : 'true' | 'false' ; NULL     : 'null' ;

// Contextual keywords (also valid as identifiers in parser)
ASYNC      : 'async' ;          OF       : 'of' ;        STATIC   : 'static' ;
GET        : 'get' ;            SET      : 'set' ;       FROM     : 'from' ;
AS         : 'as' ;

PRIVATE_IDENTIFIER : '#' IDENTIFIER_START IDENTIFIER_PART* ;
IDENTIFIER         : IDENTIFIER_START IDENTIFIER_PART* ;

fragment IDENTIFIER_START
    : [a-zA-Z_$]
    | [\p{L}]
    ;

fragment IDENTIFIER_PART
    : IDENTIFIER_START
    | [0-9\p{Nd}\p{Mn}\p{Mc}\p{Pc}\u200C\u200D]
    ;


ASSIGN       : '=' ;   EQUALS          : '==' ;   STRICT_EQUALS     : '===' ;
NOT          : '!' ;   NOT_EQUALS      : '!=' ;   STRICT_NOT_EQUALS : '!==' ;
LT           : '<' ;   GT              : '>' ;    LE                : '<=' ;     GE : '>=' ;
PLUS         : '+' ;   MINUS           : '-' ;    MULTIPLY          : '*' ;      DIVIDE : '/' ;
MOD          : '%' ;   AND             : '&&' ;   OR                : '||' ;     INCREMENT : '++' ;
DECREMENT    : '--' ;  BIT_AND         : '&' ;    BIT_OR            : '|' ;      BIT_XOR : '^' ;
BIT_NOT      : '~' ;   SHL             : '<<' ;   SHR               : '>>' ;     USHR : '>>>' ;
PLUS_ASSIGN  : '+=' ;  MINUS_ASSIGN    : '-=' ;

EXPONENTIATION        : '**' ;
EXPONENTIATION_ASSIGN : '**=' ;

MULTIPLY_ASSIGN : '*=' ;
DIVIDE_ASSIGN   : '/=' ;
MOD_ASSIGN      : '%=' ;

BIT_AND_ASSIGN : '&=' ;
BIT_OR_ASSIGN  : '|=' ;
BIT_XOR_ASSIGN : '^=' ;

SHL_ASSIGN  : '<<=' ;
SHR_ASSIGN  : '>>=' ;
USHR_ASSIGN : '>>>=' ;

AND_ASSIGN : '&&=' ;
OR_ASSIGN  : '||=' ;

NULLISH_COALESCING : '??' ;
NULLISH_ASSIGN     : '??=' ;

OPTIONAL_CHAINING : '?.' ;
ARROW             : '=>' ;

OPEN_PAREN    : '(' ;   CLOSE_PAREN      : ')' ;    OPEN_BRACKET     : '[' ;      CLOSE_BRACKET : ']' ;
OPEN_BRACE    : '{' -> pushMode(DEFAULT_MODE) ;
CLOSE_BRACE   : '}' { if (!_modeStack.isEmpty()) popMode(); } ;
SEMI_COLON    : ';' ;   COMMA            : ',' ;    DOT              : '.' ;      ELLIPSIS : '...' ;
QUESTION      : '?' ;   COLON            : ':' ;

fragment DEC_DIGITS : [0-9] ('_'? [0-9])* ;
fragment HEX_DIGITS : [0-9a-fA-F] ('_'? [0-9a-fA-F])* ;
fragment OCT_DIGITS : [0-7] ('_'? [0-7])* ;
fragment BIN_DIGITS : [01] ('_'? [01])* ;

BIGINT
    : ('0' [xX] HEX_DIGITS
      | '0' [oO] OCT_DIGITS
      | '0' [bB] BIN_DIGITS
      | '0'
      | [1-9] ('_'? [0-9])*)
      'n'
    ;

HEX_NUMBER   : '0' [xX] HEX_DIGITS ;
OCTAL_NUMBER : '0' [oO] OCT_DIGITS ;
INVALID_OCTAL_NUMBER
    : '0' [oO] [0-9a-zA-Z_$]*
    ;
BINARY_NUMBER: '0' [bB] BIN_DIGITS ;
INVALID_BINARY_NUMBER
    : '0' [bB] [0-9a-zA-Z_$]*
    ;

INVALID_BIGINT
    : (DEC_DIGITS '.' DEC_DIGITS? | '.' DEC_DIGITS | DEC_DIGITS [eE] [+-]? DEC_DIGITS | '0' [0-9_]+) 'n'
    ;

FLOAT
    : DEC_DIGITS '.' DEC_DIGITS? ([eE] [+-]? DEC_DIGITS)?
    | '.' DEC_DIGITS ([eE] [+-]? DEC_DIGITS)?
    | DEC_DIGITS [eE] [+-]? DEC_DIGITS
    ;
INVALID_EXPONENT
    : (DEC_DIGITS ('.' DEC_DIGITS?)? | '.' DEC_DIGITS)
      [eE] [+-]?
    ;
INTEGER      : DEC_DIGITS ;
INVALID_HEX_NUMBER
    : '0' [xX] [a-zA-Z0-9_$]*
    ;
INVALID_NUMBER_SUFFIX
    : DEC_DIGITS ( '__' [a-zA-Z0-9_$]* | '_' | [a-zA-Z$] [a-zA-Z0-9_$]* )
    ;

LINE_COMMENT
    : '//' ~[\r\n\u2028\u2029]* -> skip
    ;

BLOCK_COMMENT_START : '/*' -> more, mode(BLOCK_COMMENT_MODE);
REGEX
    : {isRegexPossible()}? '/' REGEX_FIRST_CHAR REGEX_CHAR* '/' [a-zA-Z]*
    ;

fragment REGEX_FIRST_CHAR
    : ~[\r\n\u2028\u2029[*\\/]
    | REGEX_BACKSLASH_SEQUENCE
    | REGEX_CLASS
    ;

fragment REGEX_CHAR
    : ~[\r\n\u2028\u2029[\\/]
    | REGEX_BACKSLASH_SEQUENCE
    | REGEX_CLASS
    ;

fragment REGEX_BACKSLASH_SEQUENCE
    : '\\' ~[\r\n\u2028\u2029]
    ;

fragment REGEX_CLASS
    : '[' ( ~[\r\n\u2028\u2029\]\\] | REGEX_BACKSLASH_SEQUENCE )* ']'
    ;

STRING_START_DOUBLE : '"'  -> more, mode(STR_DOUBLE_MODE) ;
STRING_START_SINGLE : '\'' -> more, mode(STR_SINGLE_MODE) ;
TEMPLATE_START      : '`'  -> pushMode(TEMPLATE_MODE) ;

WS           : [ \t\r\n\f\u000B\u00A0\uFEFF\u2028\u2029]+ -> skip ;

ERROR_TOKEN  : . ;


mode STR_DOUBLE_MODE;

    STR_DOUBLE_LINE_CONT
        : '\\' ('\r\n' | '\n' | '\r' | '\u2028' | '\u2029') -> more
        ;

    STR_DOUBLE_ESCAPE
        : '\\' . -> more
        ;

    STR_DOUBLE_TEXT
        : ~["\\\r\n\u2028\u2029] -> more
        ;

    UNTERMINATED_STR_D
        : ('\r\n' | '\n' | '\r' | '\u2028' | '\u2029')
          -> type(UNTERMINATED_STRING), mode(DEFAULT_MODE)
        ;

    EOF_IN_STR_D
        : EOF -> type(UNTERMINATED_STRING), mode(DEFAULT_MODE)
        ;
    STRING_END_DOUBLE
        : '"' -> type(STRING), mode(DEFAULT_MODE)
        ;


mode STR_SINGLE_MODE;

    STR_SINGLE_LINE_CONT
        : '\\' ('\r\n' | '\n' | '\r' | '\u2028' | '\u2029') -> more
        ;

    STR_SINGLE_ESCAPE
        : '\\' . -> more
        ;

    STR_SINGLE_TEXT
        : ~['\\\r\n\u2028\u2029] -> more
        ;

    UNTERMINATED_STR_S
        : ('\r\n' | '\n' | '\r' | '\u2028' | '\u2029')
          -> type(UNTERMINATED_STRING), mode(DEFAULT_MODE)
        ;

    EOF_IN_STR_S
        : EOF -> type(UNTERMINATED_STRING), mode(DEFAULT_MODE)
        ;

    STRING_END_SINGLE
        : '\'' -> type(STRING), mode(DEFAULT_MODE)
        ;


mode TEMPLATE_MODE;

    TEMPLATE_EXPR_START
        : '${' -> pushMode(DEFAULT_MODE)
        ;

    TEMPLATE_END
        : '`' -> popMode
        ;

    TEMPLATE_CHUNK
        : ( '\\' . | ~[`\\$] | '$' ~[{`\\$] )+
        ;

    TEMPLATE_DOLLAR
        : '$' -> type(TEMPLATE_CHUNK)
        ;

    EOF_IN_TEMPLATE
        : EOF -> type(UNTERMINATED_TEMPLATE), mode(DEFAULT_MODE)
        ;


mode BLOCK_COMMENT_MODE;

    BLOCK_COMMENT_END
        : '*/' -> skip, mode(DEFAULT_MODE)
        ;

    BLOCK_COMMENT_TEXT
        : . -> more
        ;

    EOF_IN_BLOCK
        : EOF -> type(UNTERMINATED_COMMENT), mode(DEFAULT_MODE)
        ;