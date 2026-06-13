package model;

import java.util.ArrayList;
import java.util.List;

public class Symbol {

    private static int counter = 0;

    private int index;
    private String name;
    private SymbolKind kind;
    private String type;
    private String scope;
    private String accessModifier;
    private String initialValue;
    private boolean isAbstract;
    private boolean isOverride;

    private List<String> parameters;

    public Symbol(
            String name,
            SymbolKind kind,
            String type,
            String scope
    ) {
        this.index = counter++;
        this.name = name;
        this.kind = kind;
        this.type = type;
        this.scope = scope;
        this.parameters = new ArrayList<>();
        this.accessModifier = "default";
        this.initialValue = "N/A";
    }

    public int getIndex() {
        return index;
    }

    public String getName() {
        return name;
    }

    public SymbolKind getKind() {
        return kind;
    }

    public String getType() {
        return type;
    }

    public String getScope() {
        return scope;
    }

    public String getAccessModifier() {
        return accessModifier;
    }

    public void setAccessModifier(String accessModifier) {
        this.accessModifier = accessModifier;
    }

    public String getInitialValue() {
        return initialValue;
    }

    public void setInitialValue(String initialValue) {
        this.initialValue = initialValue;
    }

    public boolean isAbstract() {
        return isAbstract;
    }

    public void setAbstract(boolean anAbstract) {
        isAbstract = anAbstract;
    }

    public boolean isOverride() {
        return isOverride;
    }

    public void setOverride(boolean override) {
        isOverride = override;
    }

    public List<String> getParameters() {
        return parameters;
    }

    public void addParameter(String param) {
        parameters.add(param);
    }

    @Override
    public String toString() {
        return String.format(
                "%-5d %-15s %-15s %-15s %-20s %-10s %-10s",
                index,
                name,
                kind,
                type,
                scope,
                accessModifier,
                initialValue
        );
    }
}