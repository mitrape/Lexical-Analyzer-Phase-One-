// Generated from grammar/javaMinusMinus2.g4 by ANTLR 4.13.2


package generated.grammar;


import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link javaMinusMinus2Parser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface javaMinusMinus2Visitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(javaMinusMinus2Parser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#importDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportDecl(javaMinusMinus2Parser.ImportDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#mainClass}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMainClass(javaMinusMinus2Parser.MainClassContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#classDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDecl(javaMinusMinus2Parser.ClassDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#interfaceDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceDecl(javaMinusMinus2Parser.InterfaceDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#interfaceMethodDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceMethodDecl(javaMinusMinus2Parser.InterfaceMethodDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#interfaceFieldDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceFieldDecl(javaMinusMinus2Parser.InterfaceFieldDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#fieldDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFieldDecl(javaMinusMinus2Parser.FieldDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#localDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLocalDecl(javaMinusMinus2Parser.LocalDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#varDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDecl(javaMinusMinus2Parser.VarDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#methodDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodDecl(javaMinusMinus2Parser.MethodDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#ctorDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCtorDecl(javaMinusMinus2Parser.CtorDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#abstractMethodDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAbstractMethodDecl(javaMinusMinus2Parser.AbstractMethodDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#parameterList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameterList(javaMinusMinus2Parser.ParameterListContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter(javaMinusMinus2Parser.ParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#methodBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodBody(javaMinusMinus2Parser.MethodBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(javaMinusMinus2Parser.TypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#javaType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJavaType(javaMinusMinus2Parser.JavaTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#accessModifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAccessModifier(javaMinusMinus2Parser.AccessModifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code blockStmt}
	 * labeled alternative in {@link javaMinusMinus2Parser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlockStmt(javaMinusMinus2Parser.BlockStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ifElseStmt}
	 * labeled alternative in {@link javaMinusMinus2Parser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfElseStmt(javaMinusMinus2Parser.IfElseStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code whileStmt}
	 * labeled alternative in {@link javaMinusMinus2Parser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStmt(javaMinusMinus2Parser.WhileStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code forStatement}
	 * labeled alternative in {@link javaMinusMinus2Parser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStatement(javaMinusMinus2Parser.ForStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code printStatement}
	 * labeled alternative in {@link javaMinusMinus2Parser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintStatement(javaMinusMinus2Parser.PrintStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code readStmt}
	 * labeled alternative in {@link javaMinusMinus2Parser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReadStmt(javaMinusMinus2Parser.ReadStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code exprOnlyStmt}
	 * labeled alternative in {@link javaMinusMinus2Parser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprOnlyStmt(javaMinusMinus2Parser.ExprOnlyStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code localDeclStmt}
	 * labeled alternative in {@link javaMinusMinus2Parser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLocalDeclStmt(javaMinusMinus2Parser.LocalDeclStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code breakStmt}
	 * labeled alternative in {@link javaMinusMinus2Parser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBreakStmt(javaMinusMinus2Parser.BreakStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code continueStmt}
	 * labeled alternative in {@link javaMinusMinus2Parser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContinueStmt(javaMinusMinus2Parser.ContinueStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#forStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStmt(javaMinusMinus2Parser.ForStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#forInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForInit(javaMinusMinus2Parser.ForInitContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#forUpdate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForUpdate(javaMinusMinus2Parser.ForUpdateContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#localDeclNoSemi}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLocalDeclNoSemi(javaMinusMinus2Parser.LocalDeclNoSemiContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#printStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintStmt(javaMinusMinus2Parser.PrintStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#exprStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprStmt(javaMinusMinus2Parser.ExprStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(javaMinusMinus2Parser.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#designator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDesignator(javaMinusMinus2Parser.DesignatorContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#primaryDesignator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryDesignator(javaMinusMinus2Parser.PrimaryDesignatorContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#designatorPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDesignatorPrime(javaMinusMinus2Parser.DesignatorPrimeContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#expressionOrString}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionOrString(javaMinusMinus2Parser.ExpressionOrStringContext ctx);
	/**
	 * Visit a parse tree produced by {@link javaMinusMinus2Parser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(javaMinusMinus2Parser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code arrayAccessExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayAccessExpr(javaMinusMinus2Parser.ArrayAccessExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code arrayLengthExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayLengthExpr(javaMinusMinus2Parser.ArrayLengthExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code methodCallExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodCallExpr(javaMinusMinus2Parser.MethodCallExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code powExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPowExpr(javaMinusMinus2Parser.PowExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code mulExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMulExpr(javaMinusMinus2Parser.MulExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code divExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDivExpr(javaMinusMinus2Parser.DivExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code modExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModExpr(javaMinusMinus2Parser.ModExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code addExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddExpr(javaMinusMinus2Parser.AddExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code subExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubExpr(javaMinusMinus2Parser.SubExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ltExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLtExpr(javaMinusMinus2Parser.LtExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code leExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLeExpr(javaMinusMinus2Parser.LeExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code gtExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGtExpr(javaMinusMinus2Parser.GtExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code geExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGeExpr(javaMinusMinus2Parser.GeExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code eqExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEqExpr(javaMinusMinus2Parser.EqExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code neqExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNeqExpr(javaMinusMinus2Parser.NeqExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code andExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAndExpr(javaMinusMinus2Parser.AndExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code orExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrExpr(javaMinusMinus2Parser.OrExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code emptyExprTail}
	 * labeled alternative in {@link javaMinusMinus2Parser#expressionPrime}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEmptyExprTail(javaMinusMinus2Parser.EmptyExprTailContext ctx);
	/**
	 * Visit a parse tree produced by the {@code notExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNotExpr(javaMinusMinus2Parser.NotExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code unaryMinusExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryMinusExpr(javaMinusMinus2Parser.UnaryMinusExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code newObjectExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNewObjectExpr(javaMinusMinus2Parser.NewObjectExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code newArrayExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNewArrayExpr(javaMinusMinus2Parser.NewArrayExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code intArrayLiteralExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntArrayLiteralExpr(javaMinusMinus2Parser.IntArrayLiteralExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code intLitExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntLitExpr(javaMinusMinus2Parser.IntLitExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code charLitExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCharLitExpr(javaMinusMinus2Parser.CharLitExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code boolLitExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBoolLitExpr(javaMinusMinus2Parser.BoolLitExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code nullLitExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNullLitExpr(javaMinusMinus2Parser.NullLitExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code stringLitExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringLitExpr(javaMinusMinus2Parser.StringLitExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code thisExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThisExpr(javaMinusMinus2Parser.ThisExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code parenExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenExpr(javaMinusMinus2Parser.ParenExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code identExpr}
	 * labeled alternative in {@link javaMinusMinus2Parser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentExpr(javaMinusMinus2Parser.IdentExprContext ctx);
}