package io.github.axlgutierrezl26.api_stream;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


public class Exercise01 {

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee(1L, "Axel Gutierrez", "IT", "Peru", "Lima", 28, 6500, LocalDate.of(2020, 3, 15), true,
                        List.of(
                                new Project(1L, "ERP", 12, 120000),
                                new Project(2L, "CRM", 8, 80000))),

                new Employee(2L, "Luis Torres", "Finance", "Peru", "Lima", 41, 9200, LocalDate.of(2015, 6, 20), true,
                        List.of(
                                new Project(1L, "ERP", 12, 120000),
                                new Project(3L, "Payments", 15, 250000))),

                new Employee(3L, "Maria Lopez", "HR", "Colombia", "Bogota", 33, 4700, LocalDate.of(2021, 2, 10), true,
                        List.of(
                                new Project(4L, "Recruitment", 6, 30000))),

                new Employee(4L, "Carlos Ramirez", "IT", "Colombia", "Bogota", 38, 8100, LocalDate.of(2017, 8, 3), true,
                        List.of(
                                new Project(2L, "CRM", 8, 80000),
                                new Project(5L, "POS", 10, 150000),
                                new Project(6L, "Inventory", 7, 90000))),

                new Employee(5L, "Ana Flores", "Marketing", "Chile", "Santiago", 29, 5200, LocalDate.of(2022, 1, 5), true,
                        List.of(
                                new Project(7L, "Website", 5, 45000),
                                new Project(8L, "SEO", 4, 20000))),

                new Employee(6L, "Pedro Diaz", "Finance", "Chile", "Santiago", 45, 9800, LocalDate.of(2013, 11, 18), false,
                        List.of(
                                new Project(3L, "Payments", 15, 250000),
                                new Project(9L, "Audit", 6, 50000))),

                new Employee(7L, "Lucia Gomez", "IT", "Peru", "Arequipa", 25, 4300, LocalDate.of(2024, 4, 12), true,
                        List.of(
                                new Project(5L, "POS", 10, 150000))),

                new Employee(8L, "Jorge Castillo", "Operations", "Colombia", "Medellin", 37, 6100, LocalDate.of(2018, 9, 30), true,
                        List.of(
                                new Project(10L, "Logistics", 18, 180000),
                                new Project(6L, "Inventory", 7, 90000))),

                new Employee(9L, "Diana Perez", "HR", "Peru", "Cusco", 31, 5100, LocalDate.of(2019, 12, 1), false,
                        List.of(
                                new Project(4L, "Recruitment", 6, 30000))),

                new Employee(10L, "Miguel Herrera", "IT", "Mexico", "Monterrey", 36, 10500, LocalDate.of(2014, 5, 14), true,
                        List.of(
                                new Project(11L, "Cloud Migration", 24, 500000),
                                new Project(1L, "ERP", 12, 120000), new Project(2L, "CRM", 8, 80000),
                                new Project(5L, "POS", 10, 150000)))
        );


        // 01
        Map<String, List<Double>> filterEmployee1 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream().map(Employee::getSalary).toList()
                        )
                ));

        Map<String, Double> filterEmployee1_1 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.summingDouble(Employee::getSalary)
                ));

        System.out.println(filterEmployee1);
        System.out.println(filterEmployee1_1);

        // 02
        Map<String, Double> filterEmployee2 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                                Collectors.collectingAndThen(
                                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
                                        optional -> optional.map(Employee::getSalary).orElse(0.00)
                                )
                        )
                );

        Map<String, Double> filterEmployee2_1 = employees.stream()
                .collect(Collectors.toMap(
                        Employee::getDepartment,
                        Employee::getSalary,
                        Math::max
                ));

        System.out.println(filterEmployee2);
        System.out.println(filterEmployee2_1);

        // 03

        Map<String, Double> filterEmployee3_1 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.flatMapping(employee -> employee.getProjects().stream(), Collectors.summingDouble(Project::getBudget)),
                                budget -> budget * 0.18
                        )
                ));

        Map<String, List<String>> filterEmployee3_2 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                                Collectors.collectingAndThen(
                                        Collectors.toList(),
                                        list -> list.stream()
                                                .flatMap(empl -> empl.getProjects().stream())
                                                .sorted(Comparator.comparingDouble(Project::getBudget).reversed())
                                                .map(project -> project.getName() + " " + project.getBudget())
                                                .toList()
                                )
                        )
                );

        Map<String, Double> filterEmployee3 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.flatMapping(employee -> employee.getProjects().stream(), Collectors.summingDouble(Project::getBudget))
                ));

        System.out.println(filterEmployee3_2);
        System.out.println(filterEmployee3);

        // 04
        List<String> filterEmployee4_1 = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .map(employee -> employee.getName() + " " + employee.getSalary())
                .limit(3)
                .toList();

        Map<String, List<String>> filterEmployee4 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                                        .map(employee -> employee.getName() + " " + employee.getSalary())
                                        .limit(3)
                                        .toList()
                        )));


        System.out.println(filterEmployee4);

        // 05

        Map<String, List<String>> filterEmployee5_1 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                                        .map(employee -> employee.getName() + " " + employee.getSalary() + " " + employee.getAge() + " " + employee.getProjects().size())
                                        .toList()
                        )
                ));


        List<String> filterEmployee5 = employees.stream()
                .filter(employee -> employee.getAge() > 30 &&
                        employee.getSalary() > 5000 &&
                        (employee.getDepartment().equals("IT") || employee.getDepartment().equals("Finance")) &&
                        employee.getProjects().size() > 2)
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .map(Employee::getName)
                .toList();

        System.out.println(filterEmployee5_1);
        System.out.println(filterEmployee5);

        // 06
        Map<String, List<Double>> filterEmployee6_1 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .flatMap(employee -> employee.getProjects().stream())
                                        .sorted(Comparator.comparingDouble(Project::getBudget))
                                        .map(Project::getBudget)
                                        .toList()
                        )
                ));

        Map<String, Double> filterEmployee6 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.flatMapping(employee -> employee.getProjects().stream(), Collectors.averagingDouble(Project::getBudget))
                ));

        System.out.println(filterEmployee6_1);
        System.out.println(filterEmployee6);

        //07

        Map<String, List<String>> filterEmployee7_2 = employees.stream()
                .filter(Employee::isActive)
                .collect(Collectors.groupingBy(Employee::getCity,
                        TreeMap::new,
                        Collectors.mapping(Employee::getName, Collectors.toList())
                ));

        Map<String, Long> filterEmployee7_1 = employees.stream()
                .filter(Employee::isActive)
                .collect(Collectors.groupingBy(Employee::getCity,
                        () -> new TreeMap<>(Comparator.reverseOrder()),
                        Collectors.counting()
                ));


        System.out.println(filterEmployee7_2);
        System.out.println(filterEmployee7_1);

        // 08
        Map<String, List<String>> filterEmployee8_2 = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getCountry,
                        () -> new TreeMap<>(Comparator.reverseOrder()),
                        Collectors.mapping(employee -> employee.getName() + " " + employee.getProjects().size(), Collectors.toList())
                ));

        Map<String, List<Double>> filterEmployee8_1 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getCountry,
                        () -> new TreeMap<>(Comparator.reverseOrder()),
                        Collectors.flatMapping(employee -> employee.getProjects().stream(),
                                Collectors.mapping(Project::getBudget, Collectors.toList()))
                ));

        Map<String, Double> filterEmployee8 = employees.stream()
                .collect(Collectors.groupingBy(
                                Employee::getCountry,
                                () -> new TreeMap<>(Comparator.reverseOrder()),
                                Collectors.flatMapping(emp -> emp.getProjects().stream(), Collectors.averagingDouble(Project::getBudget))
                        )
                );

        System.out.println(filterEmployee8_1);
        System.out.println(filterEmployee8_2);
        System.out.println(filterEmployee8);

        // 09

        Map<String, Long> filterEmployee9_1 = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getName,
                        TreeMap::new,
                        Collectors.flatMapping(employee -> employee.getProjects().stream(), Collectors.counting())
                ));

        String filterEmployee9 = employees.stream()
                .max(Comparator.comparingInt(emp -> emp.getProjects().size()))
                .map(employee -> employee.getName() + " " + employee.getProjects().size())
                .orElse("");


        System.out.println(filterEmployee9_1);
        System.out.println(filterEmployee9);

        // 10

        Map<String, String> filterEmployee10_1 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getName,
                        Collectors.collectingAndThen(
                                Collectors.flatMapping(emp -> emp.getProjects().stream(), Collectors.maxBy(Comparator.comparingDouble(Project::getBudget))),
                                optional -> optional.map(project -> project.getName() + " " + project.getBudget()).orElse("")
                        )
                ));

        String filterEmployee10 = employees.stream()
                .collect(Collectors.collectingAndThen(
                        Collectors.flatMapping(employee -> employee.getProjects().stream(), Collectors.maxBy(Comparator.comparingDouble(Project::getBudget))),
                        optional -> optional.map(project -> project.getName() + " " + project.getBudget()).orElse("")
                ));

        System.out.println(filterEmployee10_1);
        System.out.println(filterEmployee10);

        // 11

        List<String> filterEmployee11_1 = employees.stream()
                .flatMap(employee -> employee.getProjects().stream())
                .map(Project::getName)
                .toList();

        Map<String, List<String>> filterEmployee11 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getName,
                        Collectors.collectingAndThen(
                                Collectors.flatMapping(employee -> employee.getProjects().stream(), Collectors.toList()),
                                list -> list.stream()
                                        .map(Project::getName)
                                        .toList()
                        )
                ));

        System.out.println(filterEmployee11_1);
        System.out.println(filterEmployee11);

        // 12
        List<String> filterEmployee12 = employees.stream()
                .flatMap(employee -> employee.getProjects().stream())
                .map(Project::getName)
                .distinct()
                .toList();

        System.out.println(filterEmployee12);

        // 13
        Map<String, Integer> filterEmployee13_1 = employees.stream()
                .flatMap(employee -> employee.getProjects().stream())
                .map(Project::getName)
                .distinct()
                .collect(Collectors.toMap(
                        Function.identity(),
                        String::length
                ));

        Map<String, Long> filterEmployee13 = employees.stream()
                .flatMap(employee -> employee.getProjects().stream())
                .map(Project::getName)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        System.out.println(filterEmployee13_1);
        System.out.println(filterEmployee13);

        // 14

        List<String> filterEmployee14_1 = employees.stream()
                .flatMap(employee -> employee.getProjects().stream())
                .map(Project::getName)
                .distinct()
                .toList();

        Map<String, List<Double>> filterEmployee14_2 = employees.stream()
                .flatMap(employee -> employee.getProjects().stream())
                .collect(Collectors.groupingBy(
                        Project::getName,
                        Collectors.mapping(Project::getBudget, Collectors.toList())

                ));

        Map<String, Double> filterEmployee14 = employees.stream()
                .flatMap(employee -> employee.getProjects().stream())
                .collect(Collectors.groupingBy(
                        Project::getName,
                        Collectors.summingDouble(Project::getBudget)
                ));

        System.out.println(filterEmployee14_1);
        System.out.println(filterEmployee14_2);
        System.out.println(filterEmployee14);

        // 15

        Map<String, List<String>> filterEmployee15_1 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.flatMapping(employee -> employee.getProjects().stream(), Collectors.toList()),
                                list -> list.stream()
                                        .map(project -> project.getName() + " " + project.getBudget())
                                        .toList()

                        )
                ));

        Map<String, String> filterEmployee15 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.flatMapping(employee -> employee.getProjects().stream(), Collectors.toList()),
                                list -> list.stream().max(Comparator.comparingDouble(Project::getBudget))
                                        .map(project -> project.getName() + " " + project.getBudget())
                                        .orElse("")

                        )
                ));


        System.out.println(filterEmployee15_1);
        System.out.println(filterEmployee15);

        // 16

        List<String> filterEmployee16 = employees.stream()
                .flatMap(employee -> employee.getProjects().stream())
                .sorted(Comparator.comparingDouble(Project::getBudget).reversed())
                .map(project -> project.getName() + " " + project.getBudget())
                .distinct()
                .limit(5)
                .toList();


        System.out.println(filterEmployee16);

        // 17
        Map<String, List<Employee>> filterEmployee17 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getCity,
                        Collectors.toList()
                ));

        System.out.println(filterEmployee17);

        // 18

        Map<String, List<Double>> filterEmployee18_1 = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.mapping(Employee::getSalary, Collectors.toList())
                ));

        Map<String, Double> filterEmployee18 = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)
                ));

        System.out.println(filterEmployee18_1);
        System.out.println(filterEmployee18);

        // 19

        Map<String, List<String>> filterEmployee19_1 = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getCountry,
                        Collectors.mapping(Employee::getName, Collectors.toList())
                ));

        // No optimum
        Map<String, List<String>> filterEmployee19_2 = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getCountry,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream().map(Employee::getName).toList()
                        )
                ));

        Map<String, Long> filterEmployee19 = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getCountry,
                        Collectors.counting()
                ));


        System.out.println(filterEmployee19_1);
        System.out.println(filterEmployee19_2);
        System.out.println(filterEmployee19);


        // 20
        Map<Boolean, List<String>> filterEmployee20 = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::isActive,
                        Collectors.mapping(employee -> employee.getName() + " " + employee.isActive(), Collectors.toList())
                ));

        System.out.println(filterEmployee20);

        // 21
        Map<Boolean, List<String>> filterEmployee21 = employees.stream()
                .collect(Collectors.partitioningBy(
                        emp -> emp.getSalary() <= 6000,
                        Collectors.mapping(employee -> employee.getName() + " - " + employee.getSalary(), Collectors.toList())
                ));


        System.out.println(filterEmployee21.get(true));
        System.out.println(filterEmployee21.get(false));

        // 22

        Map<String, List<Double>> filterEmployee22_1 = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getCity,
                        () -> new TreeMap<>(Comparator.reverseOrder()),
                        Collectors.collectingAndThen(
                                Collectors.mapping(Employee::getSalary, Collectors.toList()),
                                list -> list.stream()
                                        .sorted(Comparator.comparingDouble(Double::doubleValue).reversed())
                                        .toList()

                        )
                ));


        Map<String, List<String>> filterEmployee22_2 = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getCity,
                        () -> new TreeMap<>(Comparator.reverseOrder()),
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                                        .map(employee -> employee.getName() + " " + employee.getSalary())
                                        .toList()
                        )
                ));

        Map<String, Double> filterEmployee22 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getCity,
                        () -> new TreeMap<>(Comparator.reverseOrder()),
                        Collectors.summingDouble(Employee::getSalary)
                ));

        System.out.println(filterEmployee22_1);
        System.out.println(filterEmployee22_2);
        System.out.println(filterEmployee22);


        // 23

        String filterEmployee23_1 = employees.stream()
                .min(Comparator.comparing(Employee::getHireDate))
                .map(Employee::getName)
                .orElse("");

        List<String> filterEmployee23 = employees.stream()
                .sorted(Comparator.comparing(Employee::getHireDate))
                .map(employee -> employee.getName() + " " + employee.getHireDate())
                .toList();

        System.out.println(filterEmployee23_1);
        System.out.println(filterEmployee23);

        // 24

        String filterEmployee24_1 = employees.stream()
                .max(Comparator.comparing(Employee::getHireDate))
                .map(Employee::getName)
                .orElse("");

        List<String> filterEmployee24 = employees.stream()
                .sorted(Comparator.comparing(Employee::getHireDate).reversed())
                .map(employee -> employee.getName() + " " + employee.getHireDate())
                .toList();

        System.out.println(filterEmployee24_1);
        System.out.println(filterEmployee24);

        // 25

        List<String> filterEmployee25 = employees.stream()
                .map(employee -> {
                    int yearsToJob = LocalDate.now().getYear() - employee.getHireDate().getYear();
                    return employee.getName() + " - " + employee.getHireDate() + " " + yearsToJob;
                })
                .toList();

        Double filterEmployee25_1 = employees.stream()
                .map(employee -> LocalDate.now().getYear() - employee.getHireDate().getYear())
                .collect(Collectors.averagingInt(Integer::intValue));


        List<String> filterEmployee25_2 = employees.stream()
                .map(employee -> {
                    long yearsToJob = ChronoUnit.YEARS.between(employee.getHireDate(), LocalDate.now());
                    return employee.getName() + " - " + employee.getHireDate() + " (" + yearsToJob + " años)";
                })
                .toList();


        Double filterEmployee25_3 = employees.stream()
                .mapToInt(employee -> (int) ChronoUnit.YEARS.between(employee.getHireDate(), LocalDate.now()))
                .average()
                .orElse(0.0);

        System.out.println(filterEmployee25);
        System.out.println(filterEmployee25_1);


        System.out.println(filterEmployee25_2);
        System.out.println(filterEmployee25_3);

        // 26

        Employee filterEmployee26 = employees.stream()
                .filter(employee -> employee.getName().startsWith("A"))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
//                .orElseThrow(() -> EmployeeNotFoundException::new);

        System.out.println(filterEmployee26);

        // 27

        Employee filterEmployee27_1 = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));

        Employee filterEmployee27 = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary))
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));

        List<String> filterEmployee27_2 = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .map(employee -> employee.getName() + " - " + employee.getSalary())
                .toList();


        System.out.println(filterEmployee27_1);
        System.out.println(filterEmployee27);
        System.out.println(filterEmployee27_2);

        // 28

        DoubleSummaryStatistics filterEmployee28 = employees.stream()
                .collect(Collectors.summarizingDouble(Employee::getSalary));

        System.out.println(filterEmployee28.getMax() - filterEmployee28.getMin());

        // 29

        double totalFilterEmployee29 = employees.stream().filter(Employee::isActive).mapToDouble(Employee::getSalary).sum();

        List<Double> filterEmployee29 = employees.stream()
                .filter(Employee::isActive)
                .map(employee -> (employee.getSalary() / totalFilterEmployee29) * 100)
                .toList();

        System.out.println(filterEmployee29);


        List<Double> filterEmployee29_1 = employees.stream()
                .filter(Employee::isActive)
                .collect(Collectors.teeing(
                        Collectors.toList(),
                        Collectors.summingDouble(Employee::getSalary),
                        (activeList, totalSalary) -> activeList.stream()
                                .map(emp -> totalSalary == 0.0 ? 0.00 : ((emp.getSalary() / totalSalary) * 100))
                                .toList()
                ));

        System.out.println(filterEmployee29_1);

        // 30

        Map<String, Long> filterEmployee30 = employees.stream()
                .collect(Collectors.teeing(
                        Collectors.groupingBy(Employee::getDepartment, Collectors.counting()),
                        Collectors.counting(),
                        (mapByDepartment, total) -> mapByDepartment.entrySet().stream()
                                .collect(Collectors.toMap(
                                        Map.Entry::getKey, // entry -> entry.getKey()
                                        entry -> total == 0 ? 0 : ((entry.getValue() * 100) / total)
                                ))
                ));

        System.out.println(filterEmployee30);

        // 31

        Double filterEmployee31 = employees.stream()
                .flatMap(employee -> employee.getProjects().stream())
                .reduce(
                        0.0,
                        (acc, project) -> acc + project.getBudget(),
                        Double::sum
                );

        System.out.println(filterEmployee31);

        // 32

        Double filterEmployee32 = employees.stream()
                .reduce(
                        0.0,
                        (acc, emp) -> acc + emp.getSalary(),
                        Double::sum
                );

        System.out.println(filterEmployee32);

        // 33

        String filterEmployee33 = employees.stream()
                .reduce((emp1, emp2) -> emp1.getProjects().size() > emp2.getProjects().size() ? emp1 : emp2)
                .map(employee -> employee.getName() + " - " + employee.getProjects().size())
                .orElse("");

        System.out.println(filterEmployee33);

        // 34

        String filterEmployee34 = employees.stream()
                .map(Employee::getName)
                .reduce((emp1, emp2) -> emp1.concat(", ").concat(emp2))
                .orElse("");

        System.out.println(filterEmployee34);

        // 35

        Map<String, List<Double>> filterEmployee35_1 = employees.stream()
                .flatMap(employee -> employee.getProjects().stream())
                .collect(Collectors.groupingBy(Project::getName,
                        Collectors.mapping(Project::getBudget, Collectors.toList())
                ));

        Map<String, Double> filterEmployee35 = employees.stream()
                .flatMap(employee -> employee.getProjects().stream())
                .collect(Collectors.groupingBy(Project::getName,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .reduce(
                                                0.0,
                                                (acc, value) -> acc + value.getBudget(),
                                                Double::sum
                                        )
                        )

                ));

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);

        List<Integer> numbersPar = numbers.stream()
                .filter(number -> number % 2 == 0)
                .toList();

        Integer numbersParTotal = numbers.stream()
                .filter(number -> number % 2 == 0)
                .reduce(
                        0,
                        Integer::sum, // (acc, number1) -> acc + number1
                        Integer::sum
                );

        System.out.println(numbersPar);
        System.out.println(numbersParTotal);


        System.out.println(filterEmployee35_1);
        System.out.println(filterEmployee35);

        // 36

        Map<String, Map<String, List<String>>> filterEmployee36 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getCountry,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .collect(Collectors.groupingBy(Employee::getCity,
                                                Collectors.mapping(Employee::getName, Collectors.toList())
                                        ))
                        )
                ));

        System.out.println(filterEmployee36);

        // 37
        Map<String, DoubleSummaryStatistics> filterEmployee37 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.summarizingDouble(Employee::getSalary)

                ));
        System.out.println(filterEmployee37);

        // 38

        Map<String, List<Double>> filterEmployee38_1 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                                        .map(Employee::getSalary)
                                        .toList()
                        )
                ));

        System.out.println(filterEmployee38_1);

        Map<String, Double> filterEmployee38_2 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,

                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .reduce(
                                                0.0,
                                                (acc, empl) -> acc + empl.getSalary(),
                                                Double::sum
                                        ) / list.size()
                        )


                ));

        Map<String, Double> filterEmployee38_3 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .mapToDouble(Employee::getSalary)
                                        .average()
                                        .orElse(0.00)
                        )
                ));

        Map<String, Double> filterEmployee38_4 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)
                ));

        System.out.println(filterEmployee38_3);
        System.out.println(filterEmployee38_4);


        Map.Entry<String, Double> filterEmployee38 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)
                ))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .orElse(null);

        // 39
        Map<String, List<Double>> filterEmployee39_1 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getName,
                                Collectors.flatMapping(
                                        employee -> employee.getProjects().stream()
                                                .map(Project::getBudget),
                                        Collectors.toList())
                        )
                );

        Map<String, Double> filterEmployee39_2 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getName,
                                Collectors.collectingAndThen(
                                        Collectors.toList(),
                                        list -> list.stream()
                                                // .flatMap(employee -> employee.getProjects().stream())
                                                // .mapToDouble(Project::getBudget)
                                                .flatMapToDouble(employee -> employee.getProjects().stream().mapToDouble(Project::getBudget))
                                                .average()
                                                .orElse(0.00)
                                )
                        )
                );

        System.out.println(filterEmployee39_1);
        System.out.println(filterEmployee39_2);

    }

    static class Employee {
        private final Long id;
        private final String name;
        private final String department;
        private final String country;
        private final String city;
        private final int age;
        private final double salary;
        private final LocalDate hireDate;
        private final boolean active;
        private final List<Project> projects;

        public Employee(Long id, String name, String department, String country, String city, int age, double salary, LocalDate hireDate, boolean active, List<Project> projects) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.country = country;
            this.city = city;
            this.age = age;
            this.salary = salary;
            this.hireDate = hireDate;
            this.active = active;
            this.projects = projects;
        }

        public Long getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getDepartment() {
            return department;
        }

        public String getCountry() {
            return country;
        }

        public String getCity() {
            return city;
        }

        public int getAge() {
            return age;
        }

        public double getSalary() {
            return salary;
        }

        public LocalDate getHireDate() {
            return hireDate;
        }

        public boolean isActive() {
            return active;
        }

        public List<Project> getProjects() {
            return projects;
        }

        @Override
        public String toString() {
            return "Employee{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", department='" + department + '\'' +
                    ", country='" + country + '\'' +
                    ", city='" + city + '\'' +
                    ", age=" + age +
                    ", salary=" + salary +
                    ", hireDate=" + hireDate +
                    ", active=" + active +
                    ", projects=" + projects +
                    '}';
        }
    }

    static class Project {
        private final Long id;
        private final String name;
        private final int durationMonths;
        private final double budget;

        public Project(Long id, String name, int durationMonths, double budget) {
            this.id = id;
            this.name = name;
            this.durationMonths = durationMonths;
            this.budget = budget;
        }

        public Long getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public int getDurationMonths() {
            return durationMonths;
        }

        public double getBudget() {
            return budget;
        }

        @Override
        public String toString() {
            return "Project{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", durationMonths=" + durationMonths +
                    ", budget=" + budget +
                    '}';
        }
    }
}
