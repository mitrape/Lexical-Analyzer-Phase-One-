package model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Scope {

    private String name;
    private ScopeType type;
    private Scope parent;
    private Map<String, Symbol> symbols;
    private List<Scope> children;

    public Scope(String name, ScopeType type, Scope parent) {
        this.name = name;
        this.type = type;
        this.parent = parent;
        this.symbols = new LinkedHashMap<>();
        this.children = new ArrayList<>();
        if (parent != null) {
            parent.addChild(this);
        }
    }

    public void define(Symbol symbol) {
        if (symbols.containsKey(symbol.getName())) {
            System.err.println(
                    "Semantic Error: Duplicate identifier -> "
                            + symbol.getName()
            );
            return;
        }
        symbols.put(symbol.getName(), symbol);
    }

    public Symbol resolve(String name) {
        Symbol symbol = symbols.get(name);
        if (symbol != null) return symbol;
        if (parent != null) return parent.resolve(name);
        return null;
    }


    public void addChild(Scope child) {
        this.children.add(child);
    }


    public List<Scope> getChildren() {
        return children;
    }

    public Map<String, Symbol> getSymbols() {
        return symbols;
    }

    public Scope getParent() {
        return parent;
    }

    public String getName() {
        return name;
    }

    public ScopeType getType() {
        return type;
    }
}
