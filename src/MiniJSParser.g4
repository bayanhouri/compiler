parser grammar MiniJSParser;

options {
    tokenVocab = MiniJSLexer;
}


// =====================================================================
// الشخص الثالث: البنية العامة للبرنامج والتعليمات والتحكم بالتدفق
// =====================================================================

program
    : statement* EOF
    ;

block
    : OPEN_BRACE statement* CLOSE_BRACE
    ;

statement
    : block                 # BlockStmt
    | variableStatement     # VarStmt
    | functionDeclaration   # FuncDeclStmt
    | classDeclaration      # ClassDeclStmt
    | importStatement       # ImportStmt
    | exportStatement       # ExportStmt
    | emptyStatement        # EmptyStmt
    | labelledStatement     # LabelledStmt
    | expressionStatement   # ExprStmt
    | ifStatement           # IfStmt
    | switchStatement       # SwitchStmt
    | iterationStatement    # IterStmt
    | continueStatement     # ContinueStmt
    | breakStatement        # BreakStmt
    | returnStatement       # ReturnStmt
    | throwStatement        # ThrowStmt
    | tryStatement          # TryStmt
    | debuggerStatement     # DebuggerStmt
    ;

// ---------------- التعليمات البسيطة والقفز ----------------
emptyStatement
    : SEMI_COLON
    ;

labelledStatement
    : identifier COLON statement
    ;

expressionStatement
    : {_input.LA(1) != OPEN_BRACE && _input.LA(1) != FUNCTION && _input.LA(1) != CLASS}?
      expression eos
    ;

eos
    : SEMI_COLON
    | EOF
    | { _input.LA(1) == CLOSE_BRACE }?
    ;

returnStatement
    : RETURN expression? eos
    ;

throwStatement
    : THROW expression eos
    ;

breakStatement
    : BREAK identifier? eos
    ;

continueStatement
    : CONTINUE identifier? eos
    ;

debuggerStatement
    : DEBUGGER eos
    ;

// ---------------- تعليمات الشرط والاختيار ----------------
ifStatement
    : IF OPEN_PAREN expression CLOSE_PAREN statement (ELSE statement)?
    ;

switchStatement
    : SWITCH OPEN_PAREN expression CLOSE_PAREN caseBlock
    ;

caseBlock
    : OPEN_BRACE caseClause* (defaultClause caseClause*)? CLOSE_BRACE
    ;

caseClause
    : CASE expression COLON statement*
    ;

defaultClause
    : DEFAULT COLON statement*
    ;

// ---------------- تعليمات الحلقات ----------------
iterationStatement
    : DO statement WHILE OPEN_PAREN expression CLOSE_PAREN SEMI_COLON?
        # DoWhileStmt
    | WHILE OPEN_PAREN expression CLOSE_PAREN statement
        # WhileStmt
    | FOR OPEN_PAREN forInit expression? SEMI_COLON expression? CLOSE_PAREN statement
        # ForStmt
    | FOR OPEN_PAREN forEachTarget IN expression CLOSE_PAREN statement
        # ForInStmt
    | FOR OPEN_PAREN forEachTarget OF expression CLOSE_PAREN statement
        # ForOfStmt
    | FOR AWAIT OPEN_PAREN forEachTarget OF expression CLOSE_PAREN statement
        # ForAwaitOfStmt
    ;

forInit
    : variableStatement
    | expression? SEMI_COLON
    ;

forEachTarget
    : (VAR | LET | CONST) (identifier | bindingPattern)
    | expression
    ;

// ---------------- معالجة الأخطاء ----------------
tryStatement
    : TRY block (catchClause finallyClause? | finallyClause)
    ;

catchClause
    : CATCH (OPEN_PAREN (identifier | bindingPattern) CLOSE_PAREN)? block
    ;

finallyClause
    : FINALLY block
    ;


// =====================================================================
// الشخص الثاني: القيم وهياكل البيانات والتفكيك والتصريحات
// =====================================================================

// ---------------- القيم الأساسية ----------------
literal
    : INTEGER | FLOAT | HEX_NUMBER | OCTAL_NUMBER | BINARY_NUMBER
    | BIGINT | STRING | BOOLEAN | NULL | REGEX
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


// =====================================================================
// الشخص الرابع: المعرّفات والتوابع بكل أشكالها
// =====================================================================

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

functionBody
    : OPEN_BRACE statement* CLOSE_BRACE
    ;

functionDeclaration
    : ASYNC? FUNCTION MULTIPLY? identifier formalParameters functionBody
    ;

functionExpression
    : ASYNC? FUNCTION MULTIPLY? identifier? formalParameters functionBody
    ;

arrowFunction
    : ASYNC? arrowParameters ARROW (functionBody | expression)
    ;

arrowParameters
    : formalParameters
    | identifier
    ;

methodDefinition
    : ASYNC? MULTIPLY? (propertyName | PRIVATE_IDENTIFIER) formalParameters functionBody
    | GET (propertyName | PRIVATE_IDENTIFIER) OPEN_PAREN CLOSE_PAREN functionBody
    | SET (propertyName | PRIVATE_IDENTIFIER) OPEN_PAREN bindingElement CLOSE_PAREN functionBody
    ;


// =====================================================================
// الشخص الخامس: الصفوف والوحدات (Classes & Modules)
// =====================================================================

classDeclaration
    : CLASS identifier (EXTENDS expression)? classBody
    ;

classExpression
    : CLASS identifier? (EXTENDS expression)? classBody
    ;

classBody
    : OPEN_BRACE classElement* CLOSE_BRACE
    ;

classElement
    : STATIC? methodDefinition
    | STATIC? (propertyName | PRIVATE_IDENTIFIER) (ASSIGN expression)? SEMI_COLON?
    | STATIC block
    | SEMI_COLON
    ;

importStatement
    : IMPORT importClause FROM STRING SEMI_COLON?
    | IMPORT STRING SEMI_COLON?
    ;

importClause
    : identifier (COMMA (nameSpaceImport | namedImports))?
    | nameSpaceImport
    | namedImports
    ;

nameSpaceImport
    : MULTIPLY AS identifier
    ;

namedImports
    : OPEN_BRACE (importSpecifier (COMMA importSpecifier)* COMMA?)? CLOSE_BRACE
    ;

importSpecifier
    : identifier (AS identifier)?
    ;

exportStatement
    : EXPORT DEFAULT (functionDeclaration | classDeclaration | expression SEMI_COLON?)
    | EXPORT (variableStatement | functionDeclaration | classDeclaration)
    | EXPORT MULTIPLY (AS identifier)? FROM STRING SEMI_COLON?
    | EXPORT namedExports (FROM STRING)? SEMI_COLON?
    ;

namedExports
    : OPEN_BRACE (exportSpecifier (COMMA exportSpecifier)* COMMA?)? CLOSE_BRACE
    ;

exportSpecifier
    : identifier (AS identifier)?
    ;


// =====================================================================
// الشخص الأول: التعابير والأولويات (Expressions & Precedence)
// =====================================================================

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
    // ---- المستوى 7: الإزاحة ثم المقارنة ----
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
