parser grammar ParserClassesModules;

// =====================================================================
// Person 5: Classes & Modules (ES2025)
// ---------------------------------------------------------------------
// Depends on shared rules from teammates:
//   - Person 1: expression
//   - Person 2: propertyName, variableStatement
//   - Person 3: block
//   - Person 4: identifier, methodDefinition, functionDeclaration
//
// Exports:
//   - classDeclaration, classExpression, importStatement, exportStatement
// =====================================================================


// ------------------------------ Classes ------------------------------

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


// ------------------------------ Modules ------------------------------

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
