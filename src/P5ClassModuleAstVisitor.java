import ast.ASTNode;
import org.antlr.v4.runtime.tree.ParseTree;

/**
 * ملف الزائر الخاص بالشخص الخامس فقط (فرع ast/p5-classes-modules).
 * ضع صفوف عقد الصفوف والوحدات في src/ast/classes/ واستوردها هنا.
 */
public class P5ClassModuleAstVisitor {

    private final ASTBuilderVisitor root;

    public P5ClassModuleAstVisitor(ASTBuilderVisitor root) {
        this.root = root;
    }

    private ASTNode visit(ParseTree tree) {
        return root.visitChild(tree);
    }

    public ASTNode visitRegularMethodDef(MiniJSParser.RegularMethodDefContext ctx) {
        // TODO (P5): ابنِ MethodDefinition (kind = "constructor" أو "method")
        return root.todoNode("P5_RegularMethodDef", ctx);
    }

    public ASTNode visitGetterMethodDef(MiniJSParser.GetterMethodDefContext ctx) {
        // TODO (P5): ابنِ MethodDefinition (kind = "get")
        return root.todoNode("P5_GetterMethodDef", ctx);
    }

    public ASTNode visitSetterMethodDef(MiniJSParser.SetterMethodDefContext ctx) {
        // TODO (P5): ابنِ MethodDefinition (kind = "set")
        return root.todoNode("P5_SetterMethodDef", ctx);
    }

    public ASTNode visitClassDeclaration(MiniJSParser.ClassDeclarationContext ctx) {
        // TODO (P5): return new ClassDeclaration(visit(ctx.identifierRule()), visit(ctx.superClass), visit(ctx.classBodyRule()));
        return root.todoNode("P5_ClassDeclaration", ctx);
    }

    public ASTNode visitClassExpression(MiniJSParser.ClassExpressionContext ctx) {
        // TODO (P5): return new ClassExpression(visit(ctx.identifierRule()), visit(ctx.superClass), visit(ctx.classBodyRule()));
        return root.todoNode("P5_ClassExpression", ctx);
    }

    public ASTNode visitClassBody(MiniJSParser.ClassBodyContext ctx) {
        // TODO (P5): اجمع عناصر ctx.classElement() وتجاهل العناصر الـ null (الفواصل المنقوطة الفارغة)
        return root.todoNode("P5_ClassBody", ctx);
    }

    public ASTNode visitClassMethodElem(MiniJSParser.ClassMethodElemContext ctx) {
        // TODO (P5): مرّر خاصية ctx.STATIC() != null إلى MethodDefinition
        return root.todoNode("P5_ClassMethodElem", ctx);
    }

    public ASTNode visitClassFieldElem(MiniJSParser.ClassFieldElemContext ctx) {
        // TODO (P5): ابنِ PropertyDefinition للحقل الساكن أو العادي أو الخاص (#field)
        return root.todoNode("P5_PropertyDefinition", ctx);
    }

    public ASTNode visitClassStaticBlockElem(MiniJSParser.ClassStaticBlockElemContext ctx) {
        // TODO (P5): ابنِ StaticBlock من ctx.block()
        return root.todoNode("P5_StaticBlock", ctx);
    }

    public ASTNode visitImportDeclaration(MiniJSParser.ImportDeclarationContext ctx) {
        // TODO (P5): ابنِ ImportDeclaration مع قائمة الـ specifiers و visit(ctx.source)
        return root.todoNode("P5_ImportDeclaration", ctx);
    }

    public ASTNode visitSideEffectImportDeclaration(MiniJSParser.SideEffectImportDeclarationContext ctx) {
        // TODO (P5): import "./poly.js" -> ImportDeclaration بقائمة specifiers فارغة و visit(ctx.source)
        return root.todoNode("P5_SideEffectImport", ctx);
    }

    public ASTNode visitDefaultImportClause(MiniJSParser.DefaultImportClauseContext ctx) {
        return root.todoNode("P5_DefaultImportClause", ctx);
    }

    public ASTNode visitNamespaceOnlyImportClause(MiniJSParser.NamespaceOnlyImportClauseContext ctx) {
        return root.todoNode("P5_NamespaceOnlyImportClause", ctx);
    }

    public ASTNode visitNamedOnlyImportClause(MiniJSParser.NamedOnlyImportClauseContext ctx) {
        return root.todoNode("P5_NamedOnlyImportClause", ctx);
    }

    public ASTNode visitImportNamespaceSpecifier(MiniJSParser.ImportNamespaceSpecifierContext ctx) {
        // TODO (P5): return new ImportNamespaceSpecifier(visit(ctx.identifierRule()));
        return root.todoNode("P5_ImportNamespaceSpecifier", ctx);
    }

    public ASTNode visitNamedImportsList(MiniJSParser.NamedImportsListContext ctx) {
        return root.todoNode("P5_NamedImportsList", ctx);
    }

    public ASTNode visitImportSpecifier(MiniJSParser.ImportSpecifierContext ctx) {
        // TODO (P5): return new ImportSpecifier(visit(ctx.imported), ctx.local != null ? visit(ctx.local) : visit(ctx.imported));
        return root.todoNode("P5_ImportSpecifier", ctx);
    }

    public ASTNode visitExportDefaultDeclaration(MiniJSParser.ExportDefaultDeclarationContext ctx) {
        // TODO (P5): return new ExportDefaultDeclaration(declarationOrExpr);
        return root.todoNode("P5_ExportDefaultDeclaration", ctx);
    }

    public ASTNode visitExportDeclDeclaration(MiniJSParser.ExportDeclDeclarationContext ctx) {
        // TODO (P5): return new ExportNamedDeclaration(decl, List.of(), null);
        return root.todoNode("P5_ExportDeclDeclaration", ctx);
    }

    public ASTNode visitExportAllDeclaration(MiniJSParser.ExportAllDeclarationContext ctx) {
        // TODO (P5): return new ExportAllDeclaration(visit(ctx.exported), visit(ctx.source));
        return root.todoNode("P5_ExportAllDeclaration", ctx);
    }

    public ASTNode visitExportNamedListDeclaration(MiniJSParser.ExportNamedListDeclarationContext ctx) {
        // TODO (P5): return new ExportNamedDeclaration(null, specifiers, visit(ctx.source));
        return root.todoNode("P5_ExportNamedListDeclaration", ctx);
    }

    public ASTNode visitNamedExportsList(MiniJSParser.NamedExportsListContext ctx) {
        return root.todoNode("P5_NamedExportsList", ctx);
    }

    public ASTNode visitExportSpecifier(MiniJSParser.ExportSpecifierContext ctx) {
        // TODO (P5): return new ExportSpecifier(visit(ctx.local), ctx.exported != null ? visit(ctx.exported) : visit(ctx.local));
        return root.todoNode("P5_ExportSpecifier", ctx);
    }
}
