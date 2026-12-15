parser grammar p3_statements;

options {
    tokenVocab = MiniJSLexer;
}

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

// ============================================================
// التعليمات البسيطة والقفز (Simple & Jump Statements)
// ============================================================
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

// ============================================================
// تعليمات الشرط والاختيار (Conditional Statements)
// ============================================================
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


// ============================================================
// (Iteration Statements) تعليمات الحلقات
// ============================================================

iterationStatement
    : DO statement WHILE OPEN_PAREN expression CLOSE_PAREN SEMI_COLON?
        # DoWhileStmt

    | WHILE OPEN_PAREN expression CLOSE_PAREN statement
        # WhileStmt

    // for (let i = 0; i < 5; i++)
    | FOR OPEN_PAREN forInit expression? SEMI_COLON expression? CLOSE_PAREN statement
        # ForStmt

    // for (x in object)
    | FOR OPEN_PAREN forEachTarget IN expression CLOSE_PAREN statement
        # ForInStmt

    // for (x of iterable)
    | FOR OPEN_PAREN forEachTarget OF expression CLOSE_PAREN statement
        # ForOfStmt

    // for await (x of iterable)
    | FOR AWAIT OPEN_PAREN forEachTarget OF expression CLOSE_PAREN statement
        # ForAwaitOfStmt
    ;


// ============================================================
// (For Initialization) تهيئة حلقة for
// ============================================================

forInit
    : variableStatement
    | expression? SEMI_COLON
    ;


// ============================================================
// (For Each Target) المتغير المستخدم في for-in / for-of
// ============================================================

forEachTarget
    : (VAR | LET | CONST) (identifier | bindingPattern)
    | expression
    ;
// ============================================================
// تعليمات معالجة الأخطاء (Exception Handling Statements)
// ============================================================
tryStatement
    : TRY block (catchClause finallyClause? | finallyClause)
    ;

catchClause
    : CATCH (OPEN_PAREN (identifier | bindingPattern) CLOSE_PAREN)? block
    ;

finallyClause
    : FINALLY block
    ;

// ============================================================
// قواعد مؤقتة للاختبار المنفرد (تُحذف بالكامل عند الدمج النهائي)
// ============================================================
expression
    : primaryExpression (OPEN_PAREN argumentList? CLOSE_PAREN)+
    | primaryExpression
    ;

primaryExpression
    : INTEGER
    | IDENTIFIER
    | STRING
    ;

argumentList
    : expression (COMMA expression)*
    ;
variableStatement   : (VAR | LET | CONST) IDENTIFIER (ASSIGN expression)? SEMI_COLON ;
bindingPattern      : OPEN_BRACKET IDENTIFIER CLOSE_BRACKET | OPEN_BRACE IDENTIFIER CLOSE_BRACE ;
functionDeclaration : FUNCTION IDENTIFIER OPEN_PAREN CLOSE_PAREN block ;
classDeclaration    : CLASS IDENTIFIER OPEN_BRACE CLOSE_BRACE ;
importStatement     : IMPORT STRING SEMI_COLON ;
exportStatement     : EXPORT variableStatement ;
identifier          : IDENTIFIER | ASYNC | OF | STATIC | GET | SET | FROM | AS ;