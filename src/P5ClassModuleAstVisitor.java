import ast.ASTNode;
import ast.Identifier;
import ast.classes.*;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * ملف الزائر الخاص بالشخص الخامس (فرع ast/p5-classes-modules).
 * يبني شجرة التحليل المجردة (AST) للصفوف (Classes) والوحدات (ES Modules) وفق معيار ESTree.
 */
public class P5ClassModuleAstVisitor {

    private final ASTBuilderVisitor root;

    public P5ClassModuleAstVisitor(ASTBuilderVisitor root) {
        this.root = root;
    }

    private ASTNode visit(ParseTree tree) {
        return root.visitChild(tree);
    }

    // ==================== الصفوف وأعضاؤها (Classes & Class Elements) ====================

    public ASTNode visitClassDeclaration(MiniJSParser.ClassDeclarationContext ctx) {
        ASTNode id = visit(ctx.identifierRule());
        ASTNode superClass = visit(ctx.superClass);
        ASTNode body = visit(ctx.classBodyRule());
        return new ClassDeclaration(id, superClass, body);
    }

    public ASTNode visitClassExpression(MiniJSParser.ClassExpressionContext ctx) {
        ASTNode id = visit(ctx.identifierRule());
        ASTNode superClass = visit(ctx.superClass);
        ASTNode body = visit(ctx.classBodyRule());
        return new ClassExpression(id, superClass, body);
    }

    public ASTNode visitClassBody(MiniJSParser.ClassBodyContext ctx) {
        List<ASTNode> elements = new ArrayList<>();
        for (MiniJSParser.ClassElementContext elemCtx : ctx.classElement()) {
            ASTNode elemNode = visit(elemCtx);
            if (elemNode != null) {
                elements.add(elemNode);
            }
        }
        return new ClassBody(elements);
    }

    public ASTNode visitClassMethodElem(MiniJSParser.ClassMethodElemContext ctx) {
        boolean isStatic = ctx.STATIC() != null;
        return buildMethodDefinition(ctx.methodDefinition(), isStatic);
    }

    public ASTNode visitClassFieldElem(MiniJSParser.ClassFieldElemContext ctx) {
        boolean isStatic = ctx.STATIC() != null;
        boolean computed = ctx.propertyName() instanceof MiniJSParser.ComputedPropertyNameContext;
        ASTNode key = extractMemberKey(ctx.propertyName(), ctx.PRIVATE_IDENTIFIER());
        ASTNode value = visit(ctx.expression());
        return new PropertyDefinition(key, value, computed, isStatic);
    }

    public ASTNode visitClassStaticBlockElem(MiniJSParser.ClassStaticBlockElemContext ctx) {
        List<ASTNode> statements = new ArrayList<>();
        if (ctx.block() instanceof MiniJSParser.BlockStatementContext blockCtx) {
            for (MiniJSParser.StatementContext stmtCtx : blockCtx.statement()) {
                ASTNode stmtNode = visit(stmtCtx);
                if (stmtNode != null) {
                    statements.add(stmtNode);
                }
            }
        }
        return new StaticBlock(statements);
    }

    public ASTNode visitRegularMethodDef(MiniJSParser.RegularMethodDefContext ctx) {
        return buildMethodDefinition(ctx, false);
    }

    public ASTNode visitGetterMethodDef(MiniJSParser.GetterMethodDefContext ctx) {
        return buildMethodDefinition(ctx, false);
    }

    public ASTNode visitSetterMethodDef(MiniJSParser.SetterMethodDefContext ctx) {
        return buildMethodDefinition(ctx, false);
    }

    private MethodDefinition buildMethodDefinition(MiniJSParser.MethodDefinitionContext methodCtx, boolean isStatic) {
        if (methodCtx instanceof MiniJSParser.RegularMethodDefContext reg) {
            boolean isAsync = reg.ASYNC() != null;
            boolean isGenerator = reg.MULTIPLY() != null;
            boolean computed = reg.propertyName() instanceof MiniJSParser.ComputedPropertyNameContext;
            ASTNode key = extractMemberKey(reg.propertyName(), reg.PRIVATE_IDENTIFIER());
            String kind = isConstructorMethod(reg.propertyName(), reg.PRIVATE_IDENTIFIER(),
                    isStatic, computed, isAsync, isGenerator) ? "constructor" : "method";
            List<ASTNode> params = extractFormalParams(reg.formalParameters());
            ASTNode body = visit(reg.functionBody());
            ASTNode value = new MethodFunctionExpression(params, body, isAsync, isGenerator);
            return new MethodDefinition(key, value, kind, computed, isStatic);
        }

        if (methodCtx instanceof MiniJSParser.GetterMethodDefContext getter) {
            boolean computed = getter.propertyName() instanceof MiniJSParser.ComputedPropertyNameContext;
            ASTNode key = extractMemberKey(getter.propertyName(), getter.PRIVATE_IDENTIFIER());
            ASTNode body = visit(getter.functionBody());
            ASTNode value = new MethodFunctionExpression(Collections.emptyList(), body, false, false);
            return new MethodDefinition(key, value, "get", computed, isStatic);
        }

        if (methodCtx instanceof MiniJSParser.SetterMethodDefContext setter) {
            boolean computed = setter.propertyName() instanceof MiniJSParser.ComputedPropertyNameContext;
            ASTNode key = extractMemberKey(setter.propertyName(), setter.PRIVATE_IDENTIFIER());
            List<ASTNode> params = List.of(visit(setter.bindingElement()));
            ASTNode body = visit(setter.functionBody());
            ASTNode value = new MethodFunctionExpression(params, body, false, false);
            return new MethodDefinition(key, value, "set", computed, isStatic);
        }

        throw new IllegalStateException("Unexpected MethodDefinitionContext: " + methodCtx);
    }

    private ASTNode extractMemberKey(MiniJSParser.PropertyNameContext propNameCtx, TerminalNode privateIdNode) {
        if (privateIdNode != null) {
            return new PrivateIdentifier(privateIdNode.getText());
        }
        return visit(propNameCtx);
    }

    private boolean isConstructorMethod(MiniJSParser.PropertyNameContext propNameCtx,
                                        TerminalNode privateIdNode,
                                        boolean isStatic,
                                        boolean computed,
                                        boolean isAsync,
                                        boolean isGenerator) {
        if (isStatic || computed || isAsync || isGenerator || privateIdNode != null || propNameCtx == null) {
            return false;
        }
        if (propNameCtx instanceof MiniJSParser.IdentifierPropertyNameContext idProp) {
            return "constructor".equals(idProp.getText());
        }
        if (propNameCtx instanceof MiniJSParser.LiteralPropertyNameContext litProp) {
            String text = litProp.getText();
            return "\"constructor\"".equals(text) || "'constructor'".equals(text);
        }
        return false;
    }

    private List<ASTNode> extractFormalParams(MiniJSParser.FormalParametersContext fpCtx) {
        if (fpCtx instanceof MiniJSParser.EmptyFormalParamsContext) {
            return Collections.emptyList();
        }
        if (fpCtx instanceof MiniJSParser.RestOnlyFormalParamsContext restOnly) {
            return List.of(visit(restOnly.restParameterRule()));
        }
        if (fpCtx instanceof MiniJSParser.ListFormalParamsContext listCtx) {
            List<ASTNode> params = new ArrayList<>();
            for (MiniJSParser.ParameterContext paramCtx : listCtx.parameter()) {
                params.add(visit(paramCtx));
            }
            if (listCtx.restParameterRule() != null) {
                params.add(visit(listCtx.restParameterRule()));
            }
            return params;
        }
        return Collections.emptyList();
    }

    // ==================== الوحدات: الاستيراد (ES Module Imports) ====================

    public ASTNode visitImportDeclaration(MiniJSParser.ImportDeclarationContext ctx) {
        List<ASTNode> specifiers = extractImportSpecifiers(ctx.importClause());
        ASTNode source = visit(ctx.source);
        return new ImportDeclaration(specifiers, source);
    }

    public ASTNode visitSideEffectImportDeclaration(MiniJSParser.SideEffectImportDeclarationContext ctx) {
        ASTNode source = visit(ctx.source);
        return new ImportDeclaration(Collections.emptyList(), source);
    }

    public ASTNode visitDefaultImportClause(MiniJSParser.DefaultImportClauseContext ctx) {
        return new ImportDefaultSpecifier(visit(ctx.identifierRule()));
    }

    public ASTNode visitNamespaceOnlyImportClause(MiniJSParser.NamespaceOnlyImportClauseContext ctx) {
        return visit(ctx.nameSpaceImport());
    }

    public ASTNode visitNamedOnlyImportClause(MiniJSParser.NamedOnlyImportClauseContext ctx) {
        return visit(ctx.namedImports());
    }

    public ASTNode visitImportNamespaceSpecifier(MiniJSParser.ImportNamespaceSpecifierContext ctx) {
        return new ImportNamespaceSpecifier(visit(ctx.identifierRule()));
    }

    public ASTNode visitNamedImportsList(MiniJSParser.NamedImportsListContext ctx) {
        List<ASTNode> specs = extractNamedImports(ctx);
        return specs.isEmpty() ? null : specs.get(0);
    }

    public ASTNode visitImportSpecifier(MiniJSParser.ImportSpecifierContext ctx) {
        ASTNode imported = visit(ctx.imported);
        ASTNode local = ctx.local != null
                ? visit(ctx.local)
                : new Identifier(ctx.imported.getText());
        return new ImportSpecifier(imported, local);
    }

    private List<ASTNode> extractImportSpecifiers(MiniJSParser.ImportClauseContext clauseCtx) {
        List<ASTNode> specifiers = new ArrayList<>();
        if (clauseCtx instanceof MiniJSParser.DefaultImportClauseContext defCtx) {
            specifiers.add(new ImportDefaultSpecifier(visit(defCtx.identifierRule())));
            if (defCtx.nameSpaceImport() != null) {
                specifiers.add(visit(defCtx.nameSpaceImport()));
            } else if (defCtx.namedImports() instanceof MiniJSParser.NamedImportsListContext namedList) {
                specifiers.addAll(extractNamedImports(namedList));
            }
        } else if (clauseCtx instanceof MiniJSParser.NamespaceOnlyImportClauseContext nsCtx) {
            specifiers.add(visit(nsCtx.nameSpaceImport()));
        } else if (clauseCtx instanceof MiniJSParser.NamedOnlyImportClauseContext namedOnly) {
            if (namedOnly.namedImports() instanceof MiniJSParser.NamedImportsListContext namedList) {
                specifiers.addAll(extractNamedImports(namedList));
            }
        }
        return specifiers;
    }

    private List<ASTNode> extractNamedImports(MiniJSParser.NamedImportsListContext namedList) {
        List<ASTNode> list = new ArrayList<>();
        for (MiniJSParser.ImportSpecifierRuleContext specCtx : namedList.importSpecifierRule()) {
            list.add(visit(specCtx));
        }
        return list;
    }

    // ==================== الوحدات: التصدير (ES Module Exports) ====================

    public ASTNode visitExportDefaultDeclaration(MiniJSParser.ExportDefaultDeclarationContext ctx) {
        ASTNode declaration;
        if (ctx.functionDeclarationRule() != null) {
            declaration = visit(ctx.functionDeclarationRule());
        } else if (ctx.classDeclarationRule() != null) {
            declaration = visit(ctx.classDeclarationRule());
        } else {
            declaration = visit(ctx.expression());
        }
        return new ExportDefaultDeclaration(declaration);
    }

    public ASTNode visitExportDeclDeclaration(MiniJSParser.ExportDeclDeclarationContext ctx) {
        ASTNode declaration;
        if (ctx.variableStatement() != null) {
            declaration = visit(ctx.variableStatement());
        } else if (ctx.functionDeclarationRule() != null) {
            declaration = visit(ctx.functionDeclarationRule());
        } else {
            declaration = visit(ctx.classDeclarationRule());
        }
        return new ExportNamedDeclaration(declaration, Collections.emptyList(), null);
    }

    public ASTNode visitExportAllDeclaration(MiniJSParser.ExportAllDeclarationContext ctx) {
        ASTNode exported = visit(ctx.exported);
        ASTNode source = visit(ctx.source);
        return new ExportAllDeclaration(exported, source);
    }

    public ASTNode visitExportNamedListDeclaration(MiniJSParser.ExportNamedListDeclarationContext ctx) {
        List<ASTNode> specifiers = new ArrayList<>();
        if (ctx.namedExports() instanceof MiniJSParser.NamedExportsListContext listCtx) {
            for (MiniJSParser.ExportSpecifierRuleContext specCtx : listCtx.exportSpecifierRule()) {
                specifiers.add(visit(specCtx));
            }
        }
        ASTNode source = visit(ctx.source);
        return new ExportNamedDeclaration(null, specifiers, source);
    }

    public ASTNode visitNamedExportsList(MiniJSParser.NamedExportsListContext ctx) {
        return ctx.exportSpecifierRule().isEmpty() ? null : visit(ctx.exportSpecifierRule(0));
    }

    public ASTNode visitExportSpecifier(MiniJSParser.ExportSpecifierContext ctx) {
        ASTNode local = visit(ctx.local);
        ASTNode exported = ctx.exported != null
                ? visit(ctx.exported)
                : new Identifier(ctx.local.getText());
        return new ExportSpecifier(local, exported);
    }
}
