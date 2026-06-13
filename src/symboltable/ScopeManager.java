package symboltable;

import model.Scope;
import model.ScopeType;

public class ScopeManager {

    private Scope currentScope;

    public ScopeManager(Scope globalScope) {
        this.currentScope = globalScope;
    }

    public Scope getCurrentScope() {
        return currentScope;
    }

    public void enterScope(String name, ScopeType type) {

        Scope newScope = new Scope(
                name,
                type,
                currentScope
        );

        currentScope = newScope;
    }

    public void exitScope() {

        if (currentScope.getParent() != null) {
            currentScope = currentScope.getParent();
        }
    }
}