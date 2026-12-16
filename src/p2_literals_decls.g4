parser grammar p2_literals_decls;

options {
    tokenVocab = MiniJSLexer;
}

// ======== الشخص الثاني: القيم وهياكل البيانات والتصريحات ========
// قواعد يعتمد عليها هذا الملف من بقية الأعضاء:
//   الأول: expression
//   الثالث: eos
//   الرابع: identifier, methodDefinition, bindingElement, restParameter

// ---------------- القيم الأساسية ----------------
literal
    : INTEGER | FLOAT | HEX_NUMBER | OCTAL_NUMBER | BINARY_NUMBER
    | BIGINT | STRING | BOOLEAN | NULL
    ;

templateLiteral
    : TEMPLATE_START
      (TEMPLATE_CHUNK | TEMPLATE_EXPR_START expression CLOSE_BRACE)*
      TEMPLATE_END
    ;

// ---------------- المصفوفات ----------------
arrayLiteral
    : OPEN_BRACKET (arrayElement? COMMA)* arrayElement? CLOSE_BRACKET
    ;

arrayElement
    : ELLIPSIS? expression
    ;

// ---------------- الكائنات ----------------
objectLiteral
    : OPEN_BRACE (propertyDefinition (COMMA propertyDefinition)* COMMA?)? CLOSE_BRACE
    ;

propertyDefinition
    : propertyName COLON expression     // key: value
    | methodDefinition                  // تابع
    | identifier                        // اختصار { x }
    | ELLIPSIS expression               // نشر { ...obj }
    ;

propertyName
    : identifier | reservedWord | STRING
    | INTEGER | FLOAT | HEX_NUMBER | OCTAL_NUMBER | BINARY_NUMBER | BIGINT
    | BOOLEAN | NULL
    | OPEN_BRACKET expression CLOSE_BRACKET     // مفتاح محسوب
    ;

reservedWord
    : BREAK | CASE | CATCH | CLASS | CONST | CONTINUE | DEFAULT | DELETE | DO
    | ELSE | EXPORT | EXTENDS | FINALLY | FOR | FUNCTION | IF | IMPORT | IN
    | INSTANCEOF | NEW | RETURN | SUPER | SWITCH | THIS | THROW | TRY | TYPEOF
    | VAR | VOID | WHILE | AWAIT | DEBUGGER | ENUM | WITH | YIELD | LET
    ;

// ---------------- التفكيك ----------------
bindingPattern
    : OPEN_BRACKET (bindingDefault? COMMA)* (bindingDefault | restParameter)? CLOSE_BRACKET
    | OPEN_BRACE (objectRest | bindingProperty (COMMA bindingProperty)* (COMMA objectRest?)?)? CLOSE_BRACE
    ;

bindingDefault
    : bindingElement (ASSIGN expression)?
    ;

bindingProperty
    : propertyName COLON bindingDefault
    | identifier (ASSIGN expression)?
    ;

objectRest
    : ELLIPSIS identifier
    ;

// ---------------- التصريحات ----------------
variableStatement
    : (VAR | LET) variableDeclaration (COMMA variableDeclaration)* eos
    | CONST constDeclaration (COMMA constDeclaration)* eos
    ;

variableDeclaration
    : identifier (ASSIGN expression)?
    | bindingPattern ASSIGN expression
    ;

constDeclaration
    : (identifier | bindingPattern) ASSIGN expression
    ;
