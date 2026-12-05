package io.github.axlgutierrezl26.api_stream;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Exercise02 {

    private void m2getInverse(List<Employee> employees) {

//        List<Integer> numbers = List.of(5, 10, 18, 3, 2, 1);
//        List<Integer> numbersSorted = numbers.stream().sorted(Comparator.comparingInt(Integer::intValue).reversed()).toList();
//        numbersSorted.forEach(System.out::println);

        List<Employee> list = employees.stream()
                .sorted(Comparator.comparing(Employee::getId).reversed())
                .toList();

        list.forEach(System.out::println);

    }

    private void m3getAdults(List<Employee> employees) {
//        Predicate<Employee> isAdult = employee -> {
//            long yearEmployee = ChronoUnit.YEARS.between(employee.getDateBirth(), LocalDate.now());
//            return yearEmployee >= 18;
//        };

        Predicate<Employee> isAdult = employee -> Period.between(employee.getDateBirth(), LocalDate.now()).getYears() >= 18;

        employees.stream()
                .filter(isAdult)
                .forEach(System.out::println);
    }

    private void m4OldestAdult(List<Employee> employees) {
        employees.stream()
                .min(Comparator.comparing(Employee::getDateBirth))
                .ifPresent(System.out::println);

//        Employee empl = employees.stream()
//                .sorted(Comparator.comparing(Employee::getDateBirth))
//                .findFirst()
//                .orElse(null);

    }

    private void m5getMaxMixSalary(List<Employee> employees) {
        employees.stream()
                .max(Comparator.comparing(Employee::getSalary))
                .ifPresent(System.out::println);

        Double maxValueSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .max()
                .orElse(0.00);

        System.out.println(maxValueSalary);

        employees.stream()
                .min(Comparator.comparing(Employee::getSalary))
                .ifPresent(System.out::println);

        Double minValueSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .min()
                .orElse(0.00);

        System.out.println(minValueSalary);

//        DoubleSummaryStatistics result = employees.stream()
//                .collect(Collectors.summarizingDouble(Employee::getSalary));

        DoubleSummaryStatistics result = employees.stream()
                .mapToDouble(Employee::getSalary)
                .summaryStatistics();

        System.out.println(result.getMax());
        System.out.println(result.getMin());

    }

    private void m6getAverage(List<Employee> employees) {
        double average = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average().orElse(0.00);
        System.out.println("Average " + average);
    }

    private void m7getSummary(List<Employee> employees) {
        DoubleSummaryStatistics result = employees.stream()
                .mapToDouble(Employee::getSalary)
                .summaryStatistics();

        System.out.println(result.getMax());
        System.out.println(result.getMin());
        System.out.println(result.getAverage());
        System.out.println(result.getSum());
    }

    private void m8getDistinct(List<Employee> employees) {
        List<Employee> result = employees.stream()
                .distinct()
                .toList();

        System.out.println(result);
    }

    private void m9getCount(List<Employee> employees) {
        long count = employees.stream()
                .filter(employee -> employee.getSalary() > 1000)
                .count();
        int count2 = employees.size();

        System.out.println(count);
        System.out.println(count2);
    }

    private void m10skipLimit(List<Employee> employees) {

        int pageNumber = 1;
        int pageSize = 5;

        employees.stream()
                .skip(pageNumber * pageSize)
                .limit(pageSize)
                .forEach(System.out::println);

    }

    private void m11getAnyYounger(List<Employee> employees) {
        boolean result = employees.stream()
                .anyMatch(employee -> Period.between(employee.getDateBirth(), LocalDate.now()).getYears() >= 18);

        System.out.println("exists any employee mayor that 18 " + result);
    }

    private void m12Map(List<Employee> employees) {
        List<Double> salaryEmployees = employees.stream()
                .map(employee -> employee.getSalary() * 1.18)
                .toList();

//        employees.stream()
//                .mapToDouble(employee -> employee.getSalary() * 1.18)
//                        .forEach(System.out::println);

        System.out.println(salaryEmployees);
    }

    private void m13FlatMap(List<Employee> employees) {
        List<String> salaryEmployees = employees.stream()
                .flatMap(employee -> Stream.of(employee.getSalary(), employee.getSalary() * 1.18, "test"))
                .map(String::valueOf)
                .toList();

//        employees.stream()
//                .mapToDouble(employee -> employee.getSalary() * 1.18)
//                        .forEach(System.out::println);

        System.out.println(salaryEmployees);
    }

    private void m14GroupBy(List<Employee> employees) {
        Map<String, List<Employee>> employeeGroup = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        // System.out.println(employeeGroup);


        Map<String, Map<String,List<Employee>>> byDepartmentAndJob = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.groupingBy(Employee::getJob)));

        System.out.println(byDepartmentAndJob);

    }


    private void m15Order(){
        Stream<String> fx = Stream.of("a", "x", "f");

        fx.sorted(Comparator.reverseOrder())
                .forEach(System.out::println);
    }

    public static void main(String[] args) {

        Exercise02 ex = new Exercise02();

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Mito1", "Developer", LocalDate.of(1991, 1, 1), 1000.00, "TI"),
                new Employee(2, "Mito2", "QA", LocalDate.of(1993, 2, 1), 2000.00, "TI"),
                new Employee(3, "Mito3", "Architect", LocalDate.of(1995, 3, 1), 3000.00, "TI"),
                new Employee(4, "Mito4", "Cloud Engineer", LocalDate.of(1987, 4, 1), 4000.00, "TI"),
                new Employee(5, "Mito5", "Cobol Engineer", LocalDate.of(1956, 1, 1), 5000.00, "TI"),
                new Employee(6, "Mito6", "Scrum Master", LocalDate.of(2002, 11, 1), 4500.00, "TI"),
                new Employee(7, "Mito7", "Leader Project", LocalDate.of(1998, 12, 1), 10000.00, "TI"),
                new Employee(8, "Mito8", "Senior Developer", LocalDate.of(1996, 7, 1), 7000.00, "TI"),
                new Employee(9, "Mito9", "Junior Developer", LocalDate.of(2008, 8, 1), 500.00, "TI"),
                new Employee(10, "Mito10", "Mobile Developer", LocalDate.of(1975, 9, 1), 3000.00, "TI"),
                new Employee(11, "Mito11", "Salesman", LocalDate.of(1993, 9, 1), 2000.00, "Comercial"),
                new Employee(12, "Mito12", "Salesman", LocalDate.of(1992, 1, 1), 2000.00, "Comercial"),
                new Employee(12, "Mito12", "Salesman", LocalDate.of(1992, 1, 1), 2000.00, "Comercial")
        );

        // ex.m2getInverse(employees);
        // ex.m3getAdults(employees);
        // ex.m4OldestAdult(employees);
        // ex.m5getMaxMixSalary(employees);
        // ex.m6getAverage(employees);
        // ex.m7getSummary(employees);
        // ex.m8getDistinct(employees); // 11|28:16
        // ex.m9getCount(employees);
        // ex.m10skipLimit(employees); // 11|39:29
        // ex.m11getAnyYounger(employees);
        // ex.m12Map(employees);
        // ex.m13FlatMap(employees);
        // ex.m14GroupBy(employees);

        ex.m15Order(); // 12

    }

    static class Employee {
        private final Integer id;
        private final String name;
        private final String job;
        private final LocalDate dateBirth;
        private final Double salary;
        private final String department;

        public Employee(Integer id, String name, String job, LocalDate dateBirth, Double salary, String department) {
            this.id = id;
            this.name = name;
            this.job = job;
            this.dateBirth = dateBirth;
            this.salary = salary;
            this.department = department;
        }

        public Integer getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getJob() {
            return job;
        }

        public LocalDate getDateBirth() {
            return dateBirth;
        }

        public Double getSalary() {
            return salary;
        }

        public String getDepartment() {
            return department;
        }

        @Override
        public String toString() {
            return "Employee{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", job='" + job + '\'' +
                    ", dateBirth=" + dateBirth +
                    ", salary=" + salary +
                    ", department='" + department + '\'' +
                    '}';
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Employee employee = (Employee) o;
            return Objects.equals(id, employee.id) && Objects.equals(name, employee.name) && Objects.equals(job, employee.job) && Objects.equals(dateBirth, employee.dateBirth) && Objects.equals(salary, employee.salary) && Objects.equals(department, employee.department);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, name, job, dateBirth, salary, department);
        }
    }

}
