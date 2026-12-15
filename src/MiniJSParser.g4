
parser grammar MiniJSParser;

options {
    tokenVocab = MiniJSLexer;
}

// 1. Identifiers
identifier
    : IDENTIFIER
    | ASYNC
    | OF
    | STATIC
    | GET
    | SET
    | FROM
    | AS
    ;

// 2. Formal Parameters
formalParameters
    : OPEN_PAREN CLOSE_PAREN
    | OPEN_PAREN restParameter CLOSE_PAREN
    | OPEN_PAREN parameter (COMMA parameter)* (COMMA restParameter | COMMA)? CLOSE_PAREN
    ;


parameter
    : bindingElement (ASSIGN expression)?
    ;

bindingElement
    : identifier
    | bindingPattern
    ;

restParameter
    : ELLIPSIS bindingElement
    ;

// 3. Function Body
functionBody
    : OPEN_BRACE statement* CLOSE_BRACE
    ;

// 4. Function Declaration
functionDeclaration
    : ASYNC? FUNCTION MULTIPLY? identifier formalParameters functionBody
    ;

// 5. Function Expression
functionExpression
    : ASYNC? FUNCTION MULTIPLY? identifier? formalParameters functionBody
    ;

// 6. Arrow Function
arrowFunction
    : ASYNC? arrowParameters ARROW (functionBody | expression)
    ;

arrowParameters
    : formalParameters
    | identifier
    ;

// 7. Method Definition
methodDefinition
    : ASYNC? MULTIPLY? propertyName formalParameters functionBody
    | GET propertyName OPEN_PAREN CLOSE_PAREN functionBody
    | SET propertyName OPEN_PAREN bindingElement CLOSE_PAREN functionBody
    ;
