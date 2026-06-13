package symboltable;

import model.Scope;
import model.ScopeType;
import model.Symbol;
import model.SymbolKind;

import java.util.ArrayList;
import java.util.List;

public class SymbolTable {

    private Scope globalScope;

    private List<Symbol> allSymbols;

    public SymbolTable() {
        globalScope = new Scope("GLOBAL", ScopeType.GLOBAL, null);
        allSymbols = new ArrayList<>();
    }

    public Scope getGlobalScope() {
        return globalScope;
    }

    public void addSymbol(Symbol symbol, Scope scope) {
        scope.define(symbol);
        allSymbols.add(symbol);
    }

    public void print() {
        System.out.println("Symbol Table");
        System.out.println("=====================================================================");
        System.out.printf(
                "%-5s %-15s %-15s %-15s %-15s %-15s\n",
                "Index", "Name", "Kind", "Type", "Scope", "Initial Value"
        );
        System.out.println("---------------------------------------------------------------------");

        for (int i = 0; i < allSymbols.size(); i++) {
            Symbol s = allSymbols.get(i);
            String initValue = (s.getInitialValue() != null) ? s.getInitialValue() : "N/A";

            System.out.printf(
                    "%-5d %-15s %-15s %-15s %-15s %-15s\n",
                    i,
                    s.getName(),
                    s.getKind().toString().toLowerCase(),
                    s.getType(),
                    s.getScope(),
                    initValue
            );
        }
        System.out.println("=====================================================================");
        System.out.println("Symbol Table Scope Structure");
        System.out.println("=====================================================================");
        printScope(globalScope, "");
    }


    private void printScope(Scope scope, String indent) {


        String fullName;

        if (scope.getType() == ScopeType.GLOBAL) {
            fullName = "GLOBAL";
        }
        else if (scope.getParent() != null &&
                scope.getParent().getType() == ScopeType.GLOBAL) {


            fullName = scope.getName();
        }
        else {

            fullName = scope.getParent().getName() + "::" + scope.getName();
        }


        System.out.println(
                indent + "Scope: " +
                        scope.getName() +
                        " (full: " + fullName + ")"
        );


        for (Symbol symbol : scope.getSymbols().values()) {

            // CLASS
            if (symbol.getKind() == SymbolKind.CLASS) {

                System.out.println(
                        indent +
                                " - [class] " +
                                symbol.getName() +
                                " (scope: " +
                                symbol.getScope() +
                                ")"
                );
            }
            else if (symbol.getKind() == SymbolKind.INTERFACE) {

                System.out.println(
                        indent +
                                " - [interface] " +
                                symbol.getName() +
                                " (scope: " +
                                symbol.getScope() +
                                ")"
                );
            }

            // METHOD
            else if (symbol.getKind() == SymbolKind.METHOD) {

                System.out.println(
                        indent +
                                "     - [method] " +
                                symbol.getName() +
                                " -> " +
                                symbol.getType() +
                                " (scope: " +
                                symbol.getScope() +
                                ") (public)"
                );

                // Print parameters manually from child scope
                for (Scope child : scope.getChildren()) {

                    if (child.getName().equals(symbol.getName())) {

                        boolean hasParameters = false;

                        for (Symbol childSymbol : child.getSymbols().values()) {

                            if (childSymbol.getKind() == SymbolKind.PARAMETER) {

                                if (!hasParameters) {
                                    System.out.println(indent + "          Parameters:");
                                    hasParameters = true;
                                }

                                System.out.println(
                                        indent +
                                                "              -" +
                                                childSymbol.getName() +
                                                " : " +
                                                childSymbol.getType()
                                );
                            }
                        }
                    }
                }
            }

            // PARAMETER
            else if (symbol.getKind() == SymbolKind.PARAMETER) {

                int index = allSymbols.indexOf(symbol);

                System.out.println(
                        indent +
                                "         - [parameter] "+
                                symbol.getName() +
                                " : " +
                                symbol.getType() +
                                " (scope: " +
                                fullName +
                                ") (index in symbol table : " +
                                index +
                                ") (local)"
                );
            }
        }


        for (Scope child : scope.getChildren()) {

            String childIndent;

            if (scope.getType() == ScopeType.GLOBAL) {
                childIndent = indent + "  ";
            }
            else {
                childIndent = indent + "      ";
            }

            printScope(child, childIndent);
        }
    }

    private String getFullScopeName(Scope scope) {

        if (scope.getParent() == null) {
            return scope.getName();
        }

        return getFullScopeName(scope.getParent()) +
                "::" +
                scope.getName();
    }
}
