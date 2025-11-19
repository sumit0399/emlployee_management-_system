//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public static void main(String [] args)
{

    List<Employee> employees=  Array.asList(
            new Employee(101,"Alice","IT", 85000, LocalDate.of(2021,5,10)),
            new Employee(102,"Bob","HR",60000, LocalDate.of(2020, 03,02)),
            new Employee(103,"charlie", "finance", 75000, LocalDate.of(2019,11,05)),
            new Employee(104,"David","IT", 90000, LocalDate.of(2022,02,14)),
            new Employee(105,"eve", "finance",55000, LocalDate.of(2023,06,25))
    );

    System.out.println(" All Employee are");

    employees.forEach(System.out::println);

    System.out.println("\n eployee earning > 70000");

    employees.stream().filter(e-> e.getSalary() >70000 ).forEach(System.out:: println);

    System.out.println("all employee name");

    employees.stream().map(Employee: : getName).forEach(System.out:: println);

    System.out.println(" sorted salary by descending");

    employees.stream().sorted((e1, e2) -> Double.compare(e2.getSalary(), e2.getSalary())).
            forEach(System.out:: println);

    // functional interface
    BonousCalculator calc = e-> getSalary() * 0.1;
    BonousCalculator.compnyPolicy(); // staitic method;
    calc.printmessage(); //default maethod

    System.out.println(" bonous for alice" + calc.calculateBonous(employees.get(0)));

    // Optioonal Example

    System.out.println(" find employee by id");

    Optional<Employee> empout = employees.stream().filter(e-> e.getId(103)).findFirst();

    empout.ifPresent(e-> System.out.println(" found" + e.getName()));
    // date and time api

    System.out.println(" employee joined after 2020");

    employees.stream().filter(e-> getjoiningDate().isAfter(LocalDate.of(2020 1))).forEach(System.out:: println);

    // Collector group  by department.
    System.out.println("employee group by department");

    Map<String, List<Employee>> byDept= employees.stream().collect(Collector.groupingBy(Employee::getDepartment));
    bydept forEach((dept, list)->
        System.out.println(dept + " " + list.size() +" employees"));

    // group by fepartment average

    Map(String, Double) avgSalary = employees.stream().collect(Collectors.groupingBy(Employee:: getDepartment, Collectors.averagingDouble(Employee::getSalary)));
     avgSalary.forEach((dept, avg)->
             System.out.println(dept. + " rup" + String.format("%2f",avg));

    // reduce total salary
     double totalExpenses= employees.stream().map(EmployeeManagement.Employee::getSalary).reduce(0.0, Double :: sum);
     System.out.println( totalExpenses);

     Predicate<EmployeeManagement.Employee> itdept= e -> e.getDepartment().equalIgnoreCase("IT");
     System.out.println(" it department employees");
     employees.stream().filter(itdept).forEach(System.out::println);


}