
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
// ======== الشخص الأول: التعابير ========
expression
    // ---- المستوى 1: الوصول والفهرسة والاستدعاء و new (الأعلى أولوية) ----
    : expression DOT memberName
    | expression OPTIONAL_CHAINING memberName
    | expression OPTIONAL_CHAINING OPEN_BRACKET expression CLOSE_BRACKET
    | expression OPEN_BRACKET expression CLOSE_BRACKET
    | expression templateLiteral
    | NEW newCallee arguments?
    | expression OPTIONAL_CHAINING arguments
    | expression arguments
    // ---- المستوى 2: اللاحقة ----
    | expression (INCREMENT | DECREMENT)
    // ---- المستوى 3: الأحادية (يمين) ----
    | (NOT | BIT_NOT | PLUS | MINUS | INCREMENT | DECREMENT | TYPEOF | VOID | DELETE | AWAIT) expression
    // ---- المستوى 4: الأس (يمين) ----
    |<assoc=right> expression EXPONENTIATION expression
    // ---- المستوى 5: الضرب والقسمة والباقي ----
    | expression (MULTIPLY | DIVIDE | MOD) expression
    // ---- المستوى 6: الجمع والطرح ----
    | expression (PLUS | MINUS) expression
    // ---- المستوى 7: الإزاحة ثم المقارنة (مستويان في JavaScript الحقيقية) ----
    | expression (SHL | SHR | USHR) expression
    | expression (LT | GT | LE | GE | INSTANCEOF | IN) expression
    // ---- المستوى 8: المساواة ----
    | expression (EQUALS | NOT_EQUALS | STRICT_EQUALS | STRICT_NOT_EQUALS) expression
    // ---- المستوى 9: البتّية ثم && ----
    | expression BIT_AND expression
    | expression BIT_XOR expression
    | expression BIT_OR expression
    | expression AND expression
    // ---- المستوى 10: || و ?? ----
    | expression (OR | NULLISH_COALESCING) expression
    // ---- المستوى 11: الشرط الثلاثي (يمين) ----
    |<assoc=right> expression QUESTION expression COLON expression
    // ---- المستوى 12: الإسناد (يمين) ----
    |<assoc=right> expression assignmentOperator expression
    // ---- تنسيق مع الشخص الرابع ----
    | YIELD MULTIPLY? expression?
    | arrowFunction
    // ---- الأساس ----
    | primaryExpression
    ;

// ما يأتي بعد new: وصول وفهرسة فقط، بدون استدعاء، حتى تبقى الأقواس تابعة لـ new
newCallee
    : newCallee DOT memberName
    | newCallee OPEN_BRACKET expression CLOSE_BRACKET
    | NEW newCallee arguments?
    | primaryExpression
    ;

// الاسم بعد النقطة: يُسمح فيه بالكلمات المحجوزة مثل p.catch و map.delete
memberName
    : identifier
    | PRIVATE_IDENTIFIER
    | BREAK | CASE | CATCH | CLASS | CONST | CONTINUE | DEFAULT | DELETE | DO
    | ELSE | EXPORT | EXTENDS | FINALLY | FOR | FUNCTION | IF | IMPORT | IN
    | INSTANCEOF | NEW | RETURN | SUPER | SWITCH | THIS | THROW | TRY | TYPEOF
    | VAR | VOID | WHILE | AWAIT | DEBUGGER | ENUM | WITH | YIELD | LET
    | BOOLEAN | NULL
    ;

primaryExpression
    : THIS
    | SUPER
    | identifier
    | literal
    | templateLiteral
    | arrayLiteral
    | objectLiteral
    | functionExpression
    | classExpression
    | OPEN_PAREN expression (COMMA expression)* CLOSE_PAREN
    ;

arguments
    : OPEN_PAREN (argument (COMMA argument)* COMMA?)? CLOSE_PAREN
    ;

argument
    : ELLIPSIS? expression
    ;

assignmentOperator
    : ASSIGN
    | PLUS_ASSIGN | MINUS_ASSIGN | MULTIPLY_ASSIGN | DIVIDE_ASSIGN | MOD_ASSIGN
    | EXPONENTIATION_ASSIGN
    | SHL_ASSIGN | SHR_ASSIGN | USHR_ASSIGN
    | BIT_AND_ASSIGN | BIT_OR_ASSIGN | BIT_XOR_ASSIGN
    | AND_ASSIGN | OR_ASSIGN | NULLISH_ASSIGN
    ;

