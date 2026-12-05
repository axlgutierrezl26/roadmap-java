package io.github.axlgutierrezl26.clase_static;

public class StaticMethod {

    public static int calculator(int a, int b) {
        return a + b;
    }

    public static boolean isAdult(Employee employee) {
        return employee.getAge() >= 18;
    }

}
