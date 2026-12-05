package io.github.axlgutierrezl26.clase_static;

public class StaticVariable {

    private String name; // variable de instancia
    private static String company = "toyota"; // variable estatica

    public StaticVariable(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static String getCompany() {
        return company;
    }
}
