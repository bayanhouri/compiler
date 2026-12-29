parser grammar MiniJSParser;

options {
    tokenVocab = MiniJSLexer;
}

// =====================================================================
// الشخص الثالث: البنية العامة للبرنامج والتعليمات والتحكم بالتدفق
// =====================================================================

prog
    : statement* EOF                                                    # Program
    ;

block
    : OPEN_BRACE statement* CLOSE_BRACE                                 # BlockStatement
    ;

statement
    : block                                                             # BlockStmt
    | variableStatement                                                 # VarStmt
    | functionDeclarationRule                                           # FuncDeclStmt
    | classDeclarationRule                                              # ClassDeclStmt
    | importStatement                                                   # ImportStmt
    | exportStatement                                                   # ExportStmt
    | emptyStatementRule                                                # EmptyStmt
    | labelledStatementRule                                             # LabelledStmt
    | expressionStatementRule                                           # ExprStmt
    | ifStatementRule                                                   # IfStmt
    | switchStatementRule                                               # SwitchStmt
    | iterationStatement                                                # IterStmt
    | continueStatementRule                                             # ContinueStmt
    | breakStatementRule                                                # BreakStmt
    | returnStatementRule                                               # ReturnStmt
    | throwStatementRule                                                # ThrowStmt
    | tryStatementRule                                                  # TryStmt
    | debuggerStatementRule                                             # DebuggerStmt
    ;

emptyStatementRule
    : SEMI_COLON                                                        # EmptyStatement
    ;

labelledStatementRule
    : label=identifierRule COLON body=statement                         # LabeledStatement
    ;

expressionStatementRule
    : {
        _input.LA(1) != OPEN_BRACE
        && _input.LA(1) != FUNCTION
        && _input.LA(1) != CLASS
        && !(_input.LA(1) == ASYNC && _input.LA(2) == FUNCTION)
      }?
      expression eos                                                    # ExpressionStatement
    ;

eos
    : SEMI_COLON
    | EOF
    | { _input.LA(1) == CLOSE_BRACE }?
    ;

returnStatementRule
    : RETURN expression? eos                                            # ReturnStatement
    ;

throwStatementRule
    : THROW expression eos                                              # ThrowStatement
    ;

breakStatementRule
    : BREAK label=identifierRule? eos                                   # BreakStatement
    ;

continueStatementRule
    : CONTINUE label=identifierRule? eos                                # ContinueStatement
    ;

debuggerStatementRule
    : DEBUGGER eos                                                      # DebuggerStatement
    ;

ifStatementRule
    : IF OPEN_PAREN test=expression CLOSE_PAREN
      consequent=statement (ELSE alternate=statement)?                  # IfStatement
    ;

switchStatementRule
    : SWITCH OPEN_PAREN discriminant=expression CLOSE_PAREN caseBlock   # SwitchStatement
    ;

caseBlock
    : OPEN_BRACE caseClause* (defaultClause caseClause*)? CLOSE_BRACE   # SwitchCaseBlock
    ;

caseClause
    : CASE test=expression COLON statement*                             # SwitchCaseClause
    ;

defaultClause
    : DEFAULT COLON statement*                                          # SwitchDefaultClause
    ;

iterationStatement
    : DO body=statement WHILE OPEN_PAREN test=expression CLOSE_PAREN SEMI_COLON?
        # DoWhileStatement
    | WHILE OPEN_PAREN test=expression CLOSE_PAREN body=statement
        # WhileStatement
    | FOR OPEN_PAREN forInit test=expression? SEMI_COLON update=expression? CLOSE_PAREN body=statement
        # ForStatement
    | FOR OPEN_PAREN left=forEachTarget IN right=expression CLOSE_PAREN body=statement
        # ForInStatement
    | FOR OPEN_PAREN left=forEachTarget OF right=expression CLOSE_PAREN body=statement
        # ForOfStatement
    | FOR AWAIT OPEN_PAREN left=forEachTarget OF right=expression CLOSE_PAREN body=statement
        # ForAwaitOfStatement
    ;

forInit
    : variableStatement                                                 # ForInitVar
    | expression? SEMI_COLON                                            # ForInitExpr
    ;

forEachTarget
    : kind=(VAR | LET | CONST) (identifierRule | bindingPattern)        # ForEachVarDecl
    | expression                                                        # ForEachExpr
    ;

tryStatementRule
    : TRY block (catchClauseRule finallyClauseRule? | finallyClauseRule) # TryStatement
    ;

catchClauseRule
    : CATCH (OPEN_PAREN (identifierRule | bindingPattern) CLOSE_PAREN)? block # CatchClause
    ;

finallyClauseRule
    : FINALLY block                                                     # FinallyClause
    ;


// =====================================================================
// الشخص الثاني: القيم وهياكل البيانات والتفكيك والتصريحات
// =====================================================================

literalRule
    : (INTEGER | FLOAT | HEX_NUMBER | OCTAL_NUMBER | BINARY_NUMBER
      | BIGINT | STRING | BOOLEAN | NULL | REGEX)                       # Literal
    ;

moduleSource
    : STRING                                                            # ModuleSourceLiteral
    ;

templateLiteralRule
    : TEMPLATE_START templatePart* TEMPLATE_END                         # TemplateLiteral
    ;

templatePart
    : TEMPLATE_CHUNK                                                    # TemplateChunkPart
    | TEMPLATE_EXPR_START expression CLOSE_BRACE                        # TemplateExprPart
    ;

spreadElementRule
    : ELLIPSIS expression                                               # SpreadElement
    ;

arrayLiteral
    : OPEN_BRACKET arraySlot* arrayElement? CLOSE_BRACKET               # ArrayExpression
    ;

arraySlot
    : arrayElement? COMMA                                               # ArrayElementSlot
    ;

arrayElement
    : spreadElementRule                                                 # SpreadArrayElem
    | expression                                                        # NormalArrayElem
    ;

objectLiteral
    : OPEN_BRACE (propertyDefinition (COMMA propertyDefinition)* COMMA?)? CLOSE_BRACE
        # ObjectExpression
    ;

propertyDefinition
    : propertyName COLON expression                                     # KeyValueProperty
    | methodDefinition                                                  # MethodProperty
    | identifierRule                                                    # ShorthandProperty
    | spreadElementRule                                                 # SpreadProperty
    ;

propertyName
    : identifierRule                                                    # IdentifierPropertyName
    | reservedWord                                                      # ReservedPropertyName
    | (STRING | INTEGER | FLOAT | HEX_NUMBER | OCTAL_NUMBER
      | BINARY_NUMBER | BIGINT | BOOLEAN | NULL)                        # LiteralPropertyName
    | OPEN_BRACKET expression CLOSE_BRACKET                             # ComputedPropertyName
    ;

reservedWord
    : BREAK | CASE | CATCH | CLASS | CONST | CONTINUE | DEFAULT | DELETE | DO
    | ELSE | EXPORT | EXTENDS | FINALLY | FOR | FUNCTION | IF | IMPORT | IN
    | INSTANCEOF | NEW | RETURN | SUPER | SWITCH | THIS | THROW | TRY | TYPEOF
    | VAR | VOID | WHILE | AWAIT | DEBUGGER | ENUM | WITH | YIELD | LET
    ;

bindingPattern
    : OPEN_BRACKET bindingSlot* (bindingDefault | restParameterRule)? CLOSE_BRACKET
        # ArrayPattern
    | OPEN_BRACE (objectRest | bindingProperty (COMMA bindingProperty)* (COMMA objectRest?)?)? CLOSE_BRACE
        # ObjectPattern
    ;

bindingSlot
    : bindingDefault? COMMA                                             # BindingElementSlot
    ;

bindingDefault
    : bindingElement (ASSIGN expression)?                               # BindingDefaultElem
    ;

bindingProperty
    : propertyName COLON bindingDefault                                 # KeyValueBindingProperty
    | identifierRule (ASSIGN expression)?                               # ShorthandBindingProperty
    ;

objectRest
    : ELLIPSIS identifierRule                                           # ObjectRestElem
    ;

variableStatement
    : kind=(VAR | LET) variableDeclaration (COMMA variableDeclaration)* eos
        # VarLetDeclaration
    | kind=CONST constDeclaration (COMMA constDeclaration)* eos
        # ConstVariableDeclaration
    ;

variableDeclaration
    : identifierRule (ASSIGN expression)?                               # IdVariableDeclarator
    | bindingPattern ASSIGN expression                                  # PatternVariableDeclarator
    ;

constDeclaration
    : (identifierRule | bindingPattern) ASSIGN expression               # ConstVariableDeclarator
    ;


// =====================================================================
// الشخص الرابع: المعرّفات والتوابع بكل أشكالها
// =====================================================================

identifierRule
    : IDENTIFIER                                                        # Identifier
    | {_input.LA(2) != FUNCTION}? ASYNC                                 # Identifier
    | OF                                                                # Identifier
    | STATIC                                                            # Identifier
    | GET                                                               # Identifier
    | SET                                                               # Identifier
    | FROM                                                              # Identifier
    | AS                                                                # Identifier
    ;

formalParameters
    : OPEN_PAREN CLOSE_PAREN                                            # EmptyFormalParams
    | OPEN_PAREN restParameterRule CLOSE_PAREN                          # RestOnlyFormalParams
    | OPEN_PAREN parameter (COMMA parameter)* (COMMA restParameterRule | COMMA)? CLOSE_PAREN
        # ListFormalParams
    ;

parameter
    : bindingDefault                                                    # FormalParameter
    ;

bindingElement
    : identifierRule                                                    # IdBindingElement
    | bindingPattern                                                    # PatternBindingElement
    ;

restParameterRule
    : ELLIPSIS bindingElement                                           # RestElement
    ;

functionBody
    : block                                                             # FunctionBlockBody
    ;

functionDeclarationRule
    : ASYNC? FUNCTION MULTIPLY? identifierRule formalParameters functionBody
        # FunctionDeclaration
    ;

functionExpressionRule
    : ASYNC? FUNCTION MULTIPLY? identifierRule? formalParameters functionBody
        # FunctionExpression
    ;

arrowFunction
    : {_input.LA(1) != ASYNC || _input.LA(2) != FUNCTION}?
      ASYNC? arrowParameters ARROW (functionBody | expression)          # ArrowFunctionExpression
    ;

arrowParameters
    : formalParameters                                                  # ParenArrowParams
    | identifierRule                                                    # SingleIdArrowParam
    ;


// =====================================================================
// الشخص الخامس: الصفوف والوحدات (Classes & Modules)
// =====================================================================

methodDefinition
    : ASYNC? MULTIPLY? (propertyName | PRIVATE_IDENTIFIER) formalParameters functionBody
        # RegularMethodDef
    | GET (propertyName | PRIVATE_IDENTIFIER) OPEN_PAREN CLOSE_PAREN functionBody
        # GetterMethodDef
    | SET (propertyName | PRIVATE_IDENTIFIER) OPEN_PAREN bindingElement CLOSE_PAREN functionBody
        # SetterMethodDef
    ;

classDeclarationRule
    : CLASS identifierRule (EXTENDS superClass=expression)? classBodyRule
        # ClassDeclaration
    ;

classExpressionRule
    : CLASS identifierRule? (EXTENDS superClass=expression)? classBodyRule
        # ClassExpression
    ;

classBodyRule
    : OPEN_BRACE classElement* CLOSE_BRACE                              # ClassBody
    ;

classElement
    : STATIC? methodDefinition                                          # ClassMethodElem
    | STATIC? (propertyName | PRIVATE_IDENTIFIER) (ASSIGN expression)? SEMI_COLON?
        # ClassFieldElem
    | STATIC block                                                      # ClassStaticBlockElem
    | SEMI_COLON                                                        # ClassEmptyElem
    ;

importStatement
    : IMPORT importClause FROM source=moduleSource SEMI_COLON?          # ImportDeclaration
    | IMPORT source=moduleSource SEMI_COLON?                            # SideEffectImportDeclaration
    ;

importClause
    : identifierRule (COMMA (nameSpaceImport | namedImports))?          # DefaultImportClause
    | nameSpaceImport                                                   # NamespaceOnlyImportClause
    | namedImports                                                      # NamedOnlyImportClause
    ;

nameSpaceImport
    : MULTIPLY AS identifierRule                                        # ImportNamespaceSpecifier
    ;

namedImports
    : OPEN_BRACE (importSpecifierRule (COMMA importSpecifierRule)* COMMA?)? CLOSE_BRACE
        # NamedImportsList
    ;

importSpecifierRule
    : imported=identifierRule (AS local=identifierRule)?                # ImportSpecifier
    ;

exportStatement
    : EXPORT DEFAULT (functionDeclarationRule | classDeclarationRule | expression SEMI_COLON?)
        # ExportDefaultDeclaration
    | EXPORT (variableStatement | functionDeclarationRule | classDeclarationRule)
        # ExportDeclDeclaration
    | EXPORT MULTIPLY (AS exported=identifierRule)? FROM source=moduleSource SEMI_COLON?
        # ExportAllDeclaration
    | EXPORT namedExports (FROM source=moduleSource)? SEMI_COLON?       # ExportNamedListDeclaration
    ;

namedExports
    : OPEN_BRACE (exportSpecifierRule (COMMA exportSpecifierRule)* COMMA?)? CLOSE_BRACE
        # NamedExportsList
    ;

exportSpecifierRule
    : local=identifierRule (AS exported=identifierRule)?                # ExportSpecifier
    ;


// =====================================================================
// الشخص الأول: التعابير والأولويات (Expressions & Precedence)
// =====================================================================

expression
    : obj=expression DOT memberName                                     # DotMemberExpression
    | obj=expression OPTIONAL_CHAINING memberName                       # OptionalDotMemberExpression
    | obj=expression OPTIONAL_CHAINING OPEN_BRACKET prop=expression CLOSE_BRACKET
        # OptionalBracketMemberExpression
    | obj=expression OPEN_BRACKET prop=expression CLOSE_BRACKET         # BracketMemberExpression
    | tag=expression quasi=templateLiteralRule                          # TaggedTemplateExpression
    | NEW newCallee arguments?                                          # NewExpression
    | callee=expression OPTIONAL_CHAINING arguments                     # OptionalCallExpression
    | callee=expression arguments                                       # CallExpression
    | arg=expression op=(INCREMENT | DECREMENT)                         # PostfixUpdateExpression
    | op=(NOT | BIT_NOT | PLUS | MINUS | INCREMENT | DECREMENT | TYPEOF | VOID | DELETE | AWAIT) arg=expression
        # PrefixExpression
    |<assoc=right> left=expression op=EXPONENTIATION right=expression   # BinaryExpression
    | left=expression op=(MULTIPLY | DIVIDE | MOD) right=expression     # BinaryExpression
    | left=expression op=(PLUS | MINUS) right=expression                # BinaryExpression
    | left=expression op=(SHL | SHR | USHR) right=expression            # BinaryExpression
    | left=expression op=(LT | GT | LE | GE | INSTANCEOF | IN) right=expression
        # BinaryExpression
    | left=expression op=(EQUALS | NOT_EQUALS | STRICT_EQUALS | STRICT_NOT_EQUALS) right=expression
        # BinaryExpression
    | left=expression op=BIT_AND right=expression                       # BinaryExpression
    | left=expression op=BIT_XOR right=expression                       # BinaryExpression
    | left=expression op=BIT_OR right=expression                        # BinaryExpression
    | left=expression op=AND right=expression                           # LogicalExpression
    | left=expression op=(OR | NULLISH_COALESCING) right=expression     # LogicalExpression
    |<assoc=right> test=expression QUESTION consequent=expression COLON alternate=expression
        # ConditionalExpression
    |<assoc=right> left=expression assignmentOperator right=expression  # AssignmentExpression
    | YIELD MULTIPLY? arg=expression?                                   # YieldExpression
    | {_input.LA(1) != FUNCTION && (_input.LA(1) != ASYNC || _input.LA(2) != FUNCTION)}? arrowFunction
        # ArrowExpr
    | primaryExpression                                                 # PrimaryExpr
    ;

newCallee
    : newCallee DOT memberName                                          # NewCalleeDot
    | newCallee OPEN_BRACKET expression CLOSE_BRACKET                   # NewCalleeBracket
    | NEW newCallee arguments?                                          # NewCalleeNestedNew
    | primaryExpression                                                 # NewCalleePrimary
    ;

memberName
    : identifierRule                                                    # IdentMemberName
    | PRIVATE_IDENTIFIER                                                # PrivateMemberName
    | (BREAK | CASE | CATCH | CLASS | CONST | CONTINUE | DEFAULT | DELETE | DO
      | ELSE | EXPORT | EXTENDS | FINALLY | FOR | FUNCTION | IF | IMPORT | IN
      | INSTANCEOF | NEW | RETURN | SUPER | SWITCH | THIS | THROW | TRY | TYPEOF
      | VAR | VOID | WHILE | AWAIT | DEBUGGER | ENUM | WITH | YIELD | LET
      | BOOLEAN | NULL)                                                 # KeywordMemberName
    ;

primaryExpression
    : THIS                                                              # ThisExpression
    | SUPER                                                             # SuperExpression
    | identifierRule                                                    # IdentPrimaryExpr
    | literalRule                                                       # LiteralPrimaryExpr
    | templateLiteralRule                                               # TemplatePrimaryExpr
    | arrayLiteral                                                      # ArrayPrimaryExpr
    | objectLiteral                                                     # ObjectPrimaryExpr
    | functionExpressionRule                                            # FuncPrimaryExpr
    | classExpressionRule                                               # ClassPrimaryExpr
    | OPEN_PAREN expression (COMMA expression)* CLOSE_PAREN             # ParenOrSequenceExpr
    ;

arguments
    : OPEN_PAREN (argument (COMMA argument)* COMMA?)? CLOSE_PAREN       # ArgumentsList
    ;

argument
    : spreadElementRule                                                 # SpreadArgument
    | expression                                                        # NormalArgument
    ;

assignmentOperator
    : ASSIGN
    | PLUS_ASSIGN | MINUS_ASSIGN | MULTIPLY_ASSIGN | DIVIDE_ASSIGN | MOD_ASSIGN
    | EXPONENTIATION_ASSIGN
    | SHL_ASSIGN | SHR_ASSIGN | USHR_ASSIGN
    | BIT_AND_ASSIGN | BIT_OR_ASSIGN | BIT_XOR_ASSIGN
    | AND_ASSIGN | OR_ASSIGN | NULLISH_ASSIGN
    ;
