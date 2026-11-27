parser grammar MiniJSParser;

options {
    tokenVocab = MiniJSLexer;
}

program
    : var_declaration EOF
    ;

var_declaration
    : LET IDENTIFIER ASSIGN expression SEMI_COLON
    ;

expression
    : INTEGER
    ;