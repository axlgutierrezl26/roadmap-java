package io.github.axlgutierrezl26.clase_static;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Static Variable
        StaticVariable sv = new StaticVariable("Axel");
        System.out.println(sv.getName() + " - " + StaticVariable.getCompany());

        StaticVariable sv2 = new StaticVariable("Gaston");
        System.out.println(sv2.getName() + " - " + StaticVariable.getCompany());

        new Employee("Axel",7);
        new Employee("Gaston",6);
        new Employee("Kevin",7);

        System.out.println(Employee.getTotalEmployees());

        // Static Method
        int result = StaticMethod.calculator(5, 2); // Se llama al metodo sin crear el objeto
        System.out.println(result);

        List<Employee> employees = List.of(
                new Employee("Axel", 18),
                new Employee("Gaston", 22),
                new Employee("Kevin", 13));

        System.out.println(Employee.getTotalEmployees());

        employees.stream()
                .filter(StaticMethod::isAdult)
                .forEach(System.out::println);

        // Static Constant
        double total = 100 * StaticConstant.TAX;
        System.out.println(total);

        // Static Block
        StaticBlock configuration = new StaticBlock();
        StaticBlock configuration2 = new StaticBlock();
        StaticBlock configuration3 = new StaticBlock();

        // Static Class Internal

        boolean isValid = StaticClassInternal.Validator.isValid();
        System.out.println(isValid);

    }
}
