import ast.ASTNode;
import ast.Identifier;
import org.antlr.v4.runtime.tree.ParseTree;

/**
 * ملف الزائر الخاص بالشخص الثاني فقط (فرع ast/p2-literals-decls).
 * ضع صفوف عقد القيم وهياكل البيانات والتفكيك والتصريحات في src/ast/data/ واستوردها هنا.
 */
public class P2DataDeclAstVisitor {

    private final ASTBuilderVisitor root;

    public P2DataDeclAstVisitor(ASTBuilderVisitor root) {
        this.root = root;
    }

    private ASTNode visit(ParseTree tree) {
        return root.visitChild(tree);
    }

    public ASTNode visitLiteral(MiniJSParser.LiteralContext ctx) {
        // TODO (P2): return new Literal(ctx.getText());
        return root.todoNode("P2_Literal", ctx);
    }

    public ASTNode visitModuleSourceLiteral(MiniJSParser.ModuleSourceLiteralContext ctx) {
        // TODO (P2): return new Literal(ctx.STRING().getText());
        return root.todoNode("P2_ModuleSourceLiteral", ctx);
    }

    public ASTNode visitTemplateLiteral(MiniJSParser.TemplateLiteralContext ctx) {
        // TODO (P2): ابنِ TemplateLiteral من ctx.templatePart()
        return root.todoNode("P2_TemplateLiteral", ctx);
    }

    public ASTNode visitTemplateChunkPart(MiniJSParser.TemplateChunkPartContext ctx) {
        // TODO (P2): return new TemplateElement(ctx.TEMPLATE_CHUNK().getText(), ...);
        return root.todoNode("P2_TemplateElement", ctx);
    }

    public ASTNode visitSpreadElement(MiniJSParser.SpreadElementContext ctx) {
        // TODO (P2): return new SpreadElement(visit(ctx.expression()));
        return root.todoNode("P2_SpreadElement", ctx);
    }

    public ASTNode visitArrayExpression(MiniJSParser.ArrayExpressionContext ctx) {
        // TODO (P2): ابنِ ArrayExpression مع مراعاة الفجوات في ctx.arraySlot()
        return root.todoNode("P2_ArrayExpression", ctx);
    }

    public ASTNode visitObjectExpression(MiniJSParser.ObjectExpressionContext ctx) {
        // TODO (P2): ابنِ ObjectExpression من ctx.propertyDefinition()
        return root.todoNode("P2_ObjectExpression", ctx);
    }

    public ASTNode visitKeyValueProperty(MiniJSParser.KeyValuePropertyContext ctx) {
        // TODO (P2): ابنِ Property (تحقق إن كان ctx.propertyName() محسوباً ComputedPropertyNameContext)
        return root.todoNode("P2_Property", ctx);
    }

    public ASTNode visitMethodProperty(MiniJSParser.MethodPropertyContext ctx) {
        // TODO (P2): تابع مختصر داخل كائن { f(x) {} } -> Property(method = true) أو تفويض لـ visit(ctx.methodDefinition())
        return visit(ctx.methodDefinition());
    }

    public ASTNode visitShorthandProperty(MiniJSParser.ShorthandPropertyContext ctx) {
        // TODO (P2): اختصار { x } -> Property(key = id, value = id, shorthand = true)
        return root.todoNode("P2_ShorthandProperty", ctx);
    }

    public ASTNode visitReservedPropertyName(MiniJSParser.ReservedPropertyNameContext ctx) {
        return new Identifier(ctx.getText());
    }

    public ASTNode visitLiteralPropertyName(MiniJSParser.LiteralPropertyNameContext ctx) {
        // TODO (P2): return new Literal(ctx.getText());
        return root.todoNode("P2_LiteralPropertyName", ctx);
    }

    public ASTNode visitArrayPattern(MiniJSParser.ArrayPatternContext ctx) {
        // TODO (P2): ابنِ ArrayPattern للتفكيك
        return root.todoNode("P2_ArrayPattern", ctx);
    }

    public ASTNode visitObjectPattern(MiniJSParser.ObjectPatternContext ctx) {
        // TODO (P2): ابنِ ObjectPattern للتفكيك
        return root.todoNode("P2_ObjectPattern", ctx);
    }

    public ASTNode visitBindingDefaultElem(MiniJSParser.BindingDefaultElemContext ctx) {
        ASTNode left = visit(ctx.bindingElement());
        if (ctx.expression() == null) {
            return left;
        }
        // TODO (P2): return new AssignmentPattern(left, visit(ctx.expression()));
        return root.todoNode("P2_AssignmentPattern", ctx);
    }

    public ASTNode visitKeyValueBindingProperty(MiniJSParser.KeyValueBindingPropertyContext ctx) {
        // TODO (P2): خاصية تفكيك { a: b = 1 } -> Property
        return root.todoNode("P2_KeyValueBindingProperty", ctx);
    }

    public ASTNode visitShorthandBindingProperty(MiniJSParser.ShorthandBindingPropertyContext ctx) {
        // TODO (P2): خاصية تفكيك مختصرة { a = 1 } -> Property مع AssignmentPattern عند وجود قيمة افتراضية
        return root.todoNode("P2_ShorthandBindingProperty", ctx);
    }

    public ASTNode visitVarLetDeclaration(MiniJSParser.VarLetDeclarationContext ctx) {
        // TODO (P2): return new VariableDeclaration(ctx.kind.getText(), declarations);
        return root.todoNode("P2_VariableDeclaration", ctx);
    }

    public ASTNode visitConstVariableDeclaration(MiniJSParser.ConstVariableDeclarationContext ctx) {
        // TODO (P2): return new VariableDeclaration("const", declarations);
        return root.todoNode("P2_ConstVariableDeclaration", ctx);
    }

    public ASTNode visitIdVariableDeclarator(MiniJSParser.IdVariableDeclaratorContext ctx) {
        // TODO (P2): return new VariableDeclarator(visit(ctx.identifierRule()), visit(ctx.expression()));
        return root.todoNode("P2_VariableDeclarator", ctx);
    }

    public ASTNode visitPatternVariableDeclarator(MiniJSParser.PatternVariableDeclaratorContext ctx) {
        // TODO (P2): return new VariableDeclarator(visit(ctx.bindingPattern()), visit(ctx.expression()));
        return root.todoNode("P2_PatternVariableDeclarator", ctx);
    }

    public ASTNode visitConstVariableDeclarator(MiniJSParser.ConstVariableDeclaratorContext ctx) {
        // TODO (P2): return new VariableDeclarator(idOrPattern, visit(ctx.expression()));
        return root.todoNode("P2_ConstVariableDeclarator", ctx);
    }

    public ASTNode visitForEachVarDecl(MiniJSParser.ForEachVarDeclContext ctx) {
        // TODO (P2): تصريح المتغير داخل for (let x of arr) -> VariableDeclaration يحوي VariableDeclarator واحد (init = null)
        return root.todoNode("P2_ForEachVarDecl", ctx);
    }
}
