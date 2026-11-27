lexer grammar MiniJSLexer;

tokens {
    STRING,
    TEMPLATE_STRING,
    UNTERMINATED_COMMENT,
    UNTERMINATED_STRING,
    UNTERMINATED_TEMPLATE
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



IDENTIFIER : [a-zA-Z_$][a-zA-Z0-9_$]* ;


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
OPEN_BRACE    : '{' ;   CLOSE_BRACE      : '}' ;
SEMI_COLON    : ';' ;   COMMA            : ',' ;    DOT              : '.' ;      ELLIPSIS : '...' ;
QUESTION      : '?' ;   COLON            : ':' ;


BIGINT
    : ('0' [xX] [0-9a-fA-F]+
      | '0' [oO] [0-7]+
      | '0' [bB] [01]+
      | '0'
      | [1-9] [0-9]*)
      'n'
    ;


HEX_NUMBER   : '0' [xX] [0-9a-fA-F]+ ;
OCTAL_NUMBER : '0' [oO] [0-7]+ ;
INVALID_OCTAL_NUMBER
    : '0' [oO] [0-9a-zA-Z_$]*
    ;
BINARY_NUMBER: '0' [bB] [01]+ ;
INVALID_BINARY_NUMBER
    : '0' [bB] [0-9a-zA-Z_$]*
    ;

FLOAT
    : [0-9]+ '.' [0-9]* ([eE] [+-]? [0-9]+)?
    | '.' [0-9]+ ([eE] [+-]? [0-9]+)?
    | [0-9]+ [eE] [+-]? [0-9]+
    ;
INVALID_EXPONENT
    : ([0-9]+ ('.' [0-9]*)? | '.' [0-9]+)
      [eE] [+-]?
    ;
INTEGER      : [0-9]+ ;
INVALID_HEX_NUMBER
    : '0' [xX] [a-zA-Z0-9_$]*
    ;
INVALID_NUMBER_SUFFIX
    : [0-9]+ [a-zA-Z_$] [a-zA-Z0-9_$]*
    ;

LINE_COMMENT
    : '//' ~[\r\n]* -> skip
    ;

BLOCK_COMMENT_START : '/*' -> more, mode(BLOCK_COMMENT_MODE);
STRING_START_DOUBLE : '"'  -> more, mode(STR_DOUBLE_MODE) ;
STRING_START_SINGLE : '\'' -> more, mode(STR_SINGLE_MODE) ;
TEMPLATE_START      : '`'  -> more, mode(TEMPLATE_MODE) ;

WS           : [ \t\r\n]+ -> skip ;

ERROR_TOKEN  : . ;


mode STR_DOUBLE_MODE;

    STR_DOUBLE_LINE_CONT
        : '\\' ('\r\n' | '\n' | '\r') -> more
        ;

    STR_DOUBLE_ESCAPE
        : '\\' . -> more
        ;

    STR_DOUBLE_TEXT
        : ~["\\\r\n] -> more
        ;

    UNTERMINATED_STR_D
        : ('\r\n' | '\n' | '\r')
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
        : '\\' ('\r\n' | '\n' | '\r') -> more
        ;

    STR_SINGLE_ESCAPE
        : '\\' . -> more
        ;

    STR_SINGLE_TEXT
        : ~['\\\r\n] -> more
        ;

    UNTERMINATED_STR_S
        : ('\r\n' | '\n' | '\r')
          -> type(UNTERMINATED_STRING), mode(DEFAULT_MODE)
        ;

    EOF_IN_STR_S
        : EOF -> type(UNTERMINATED_STRING), mode(DEFAULT_MODE)
        ;

    STRING_END_SINGLE
        : '\'' -> type(STRING), mode(DEFAULT_MODE)
        ;


mode TEMPLATE_MODE;

    TEMPLATE_ESCAPE
        : '\\' . -> more
        ;

    TEMPLATE_TEXT
        : ~[`\\] -> more
        ;

    EOF_IN_TEMPLATE
        : EOF -> type(UNTERMINATED_TEMPLATE), mode(DEFAULT_MODE)
        ;

    TEMPLATE_END
        : '`' -> type(TEMPLATE_STRING), mode(DEFAULT_MODE)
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