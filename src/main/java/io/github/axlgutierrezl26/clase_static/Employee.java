package io.github.axlgutierrezl26.clase_static;

public class Employee {

    private final String name;
    private final int age;
    private static int totalEmployees = 0; // variable estatica

    public Employee(String name, int age) {
        this.name = name;
        this.age= age;
        totalEmployees++;
    }

    public static int getTotalEmployees() {
        return totalEmployees;
    }

    public int getAge() {
        return this.age;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
