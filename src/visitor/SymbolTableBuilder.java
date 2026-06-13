package visitor;

import generated.grammar.javaMinusMinus2BaseVisitor;
import generated.grammar.javaMinusMinus2Parser;

import model.ScopeType;
import model.Symbol;
import model.SymbolKind;

import symboltable.ScopeManager;
import symboltable.SymbolTable;

public class SymbolTableBuilder extends javaMinusMinus2BaseVisitor<Void> {

    private SymbolTable symbolTable;
    private ScopeManager scopeManager;

    public SymbolTableBuilder() {

        symbolTable = new SymbolTable();

        scopeManager = new ScopeManager(
                symbolTable.getGlobalScope()
        );
    }

    public SymbolTable getSymbolTable() {
        return symbolTable;
    }

    @Override
    public Void visitImportDecl(javaMinusMinus2Parser.ImportDeclContext ctx) {

        String importName = ctx.getText();

        Symbol symbol = new Symbol(
                importName,
                SymbolKind.IMPORT,
                "import",
                scopeManager.getCurrentScope().getName()
        );

        symbolTable.addSymbol(symbol, scopeManager.getCurrentScope());

        return null;
    }




    @Override
    public Void visitMainClass(javaMinusMinus2Parser.MainClassContext ctx) {
        String className = ctx.Identifier(0).getText();

        Symbol classSymbol = new Symbol(
                className,
                SymbolKind.CLASS,
                "N/A",
                "GLOBAL"
        );
        symbolTable.addSymbol(classSymbol, scopeManager.getCurrentScope());
        scopeManager.enterScope(className, ScopeType.CLASS);


        Symbol mainMethodSymbol = new Symbol(
                "main",
                SymbolKind.METHOD,
                "void",
                className
        );
        symbolTable.addSymbol(mainMethodSymbol, scopeManager.getCurrentScope());
        scopeManager.enterScope("main", ScopeType.METHOD);


        String parameterName = ctx.Identifier(1).getText();
        Symbol parameterSymbol = new Symbol(
                parameterName,
                SymbolKind.PARAMETER,
                "String[]",
                className + "::main"
        );

        symbolTable.addSymbol(parameterSymbol, scopeManager.getCurrentScope());

        visitChildren(ctx);

        scopeManager.exitScope();
        scopeManager.exitScope();

        return null;
    }


    @Override
    public Void visitClassDecl(javaMinusMinus2Parser.ClassDeclContext ctx) {

        String className = ctx.Identifier(0).getText();

        Symbol classSymbol = new Symbol(
                className,
                SymbolKind.CLASS,
                "class",
                scopeManager.getCurrentScope().getName()
        );

        if (ctx.getText().contains("abstract")) {
            classSymbol.setAbstract(true);
        }

        symbolTable.addSymbol(classSymbol, scopeManager.getCurrentScope());

        scopeManager.enterScope(className, ScopeType.CLASS);

        visitChildren(ctx);

        scopeManager.exitScope();

        return null;
    }

    @Override
    public Void visitInterfaceDecl(javaMinusMinus2Parser.InterfaceDeclContext ctx) {

        String interfaceName = ctx.Identifier().getText();

        Symbol symbol = new Symbol(
                interfaceName,
                SymbolKind.INTERFACE,
                "interface",
                scopeManager.getCurrentScope().getName()
        );

        symbolTable.addSymbol(symbol, scopeManager.getCurrentScope());

        scopeManager.enterScope(interfaceName, ScopeType.CLASS);

        visitChildren(ctx);

        scopeManager.exitScope();

        return null;
    }

    @Override
    public Void visitVarDecl(javaMinusMinus2Parser.VarDeclContext ctx) {

        String type = ctx.type().getText();
        String name = ctx.Identifier().getText();

        Symbol symbol = new Symbol(
                name,
                SymbolKind.FIELD,
                type,
                scopeManager.getCurrentScope().getName()
        );

        if (ctx.accessModifier() != null) {
            symbol.setAccessModifier(ctx.accessModifier().getText());
        }

        symbolTable.addSymbol(symbol, scopeManager.getCurrentScope());

        return null;
    }

    @Override
    public Void visitLocalDecl(javaMinusMinus2Parser.LocalDeclContext ctx) {

        String type = ctx.type().getText();
        String name = ctx.Identifier().getText();

        Symbol symbol = new Symbol(
                name,
                SymbolKind.VARIABLE,
                type,
                scopeManager.getCurrentScope().getName()
        );

        if (ctx.expression() != null) {
            symbol.setInitialValue(ctx.expression().getText());
        }

        symbolTable.addSymbol(symbol, scopeManager.getCurrentScope());

        return null;
    }

    @Override
    public Void visitMethodDecl(javaMinusMinus2Parser.MethodDeclContext ctx) {

        String methodName = ctx.Identifier().getText();

        String returnType;

        if (ctx.type() != null)
            returnType = ctx.type().getText();
        else
            returnType = "void";

        Symbol methodSymbol = new Symbol(
                methodName,
                SymbolKind.METHOD,
                returnType,
                scopeManager.getCurrentScope().getName()
        );


        if (ctx.accessModifier() != null) {
            methodSymbol.setAccessModifier(
                    ctx.accessModifier().getText()
            );
        }

        if (ctx.getText().contains("@Override")) {
            methodSymbol.setOverride(true);
        }

        symbolTable.addSymbol(methodSymbol, scopeManager.getCurrentScope());

        scopeManager.enterScope(methodName, ScopeType.METHOD);

        if (ctx.parameterList() != null) {
            visit(ctx.parameterList());
        }

        visit(ctx.methodBody());

        scopeManager.exitScope();

        return null;
    }

    @Override
    public Void visitCtorDecl(javaMinusMinus2Parser.CtorDeclContext ctx) {

        String ctorName = ctx.Identifier().getText();

        Symbol ctorSymbol = new Symbol(
                ctorName,
                SymbolKind.CONSTRUCTOR,
                ctorName,
                scopeManager.getCurrentScope().getName()
        );

        symbolTable.addSymbol(ctorSymbol, scopeManager.getCurrentScope());

        scopeManager.enterScope(ctorName, ScopeType.METHOD);

        if (ctx.parameterList() != null) {
            visit(ctx.parameterList());
        }

        visit(ctx.methodBody());

        scopeManager.exitScope();

        return null;
    }

    @Override
    public Void visitParameter(javaMinusMinus2Parser.ParameterContext ctx) {

        String type = ctx.type().getText();
        String name = ctx.Identifier().getText();

        Symbol symbol = new Symbol(
                name,
                SymbolKind.PARAMETER,
                type,
                scopeManager.getCurrentScope().getName()
        );

        symbolTable.addSymbol(symbol, scopeManager.getCurrentScope());

        return null;
    }

    @Override
    public Void visitBlockStmt(javaMinusMinus2Parser.BlockStmtContext ctx) {

        scopeManager.enterScope("BLOCK", ScopeType.BLOCK);

        visitChildren(ctx);

        scopeManager.exitScope();

        return null;
    }
    @Override
    public Void visitInterfaceMethodDecl(
            javaMinusMinus2Parser.InterfaceMethodDeclContext ctx) {

        String returnType =
                (ctx.type() != null)
                        ? ctx.type().getText()
                        : "void";

        String methodName = ctx.Identifier().getText();

        Symbol symbol = new Symbol(
                methodName,
                SymbolKind.METHOD,
                returnType,
                scopeManager.getCurrentScope().getName()
        );

        symbolTable.addSymbol(
                symbol,
                scopeManager.getCurrentScope()
        );

        return null;
    }
    @Override
    public Void visitInterfaceFieldDecl(
            javaMinusMinus2Parser.InterfaceFieldDeclContext ctx) {

        String type = ctx.type().getText();
        String name = ctx.Identifier().getText();

        Symbol symbol = new Symbol(
                name,
                SymbolKind.FIELD,
                type,
                scopeManager.getCurrentScope().getName()
        );

        if (ctx.expression() != null) {
            symbol.setInitialValue(ctx.expression().getText());
        }

        symbolTable.addSymbol(
                symbol,
                scopeManager.getCurrentScope()
        );

        return null;
    }
    @Override
    public Void visitAbstractMethodDecl(
            javaMinusMinus2Parser.AbstractMethodDeclContext ctx) {

        String methodName = ctx.Identifier().getText();

        String returnType =
                (ctx.type() != null)
                        ? ctx.type().getText()
                        : "void";

        Symbol symbol = new Symbol(
                methodName,
                SymbolKind.METHOD,
                returnType,
                scopeManager.getCurrentScope().getName()
        );

        symbol.setAbstract(true);

        if (ctx.accessModifier() != null) {
            symbol.setAccessModifier(
                    ctx.accessModifier().getText()
            );
        }

        symbolTable.addSymbol(
                symbol,
                scopeManager.getCurrentScope()
        );

        return null;
    }
}