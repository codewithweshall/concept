package streamAPI;

import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "John", "HR", 40000, List.of("Excel", "PowerPoint"), LocalDate.parse("2022-01-01")));
        employees.add(new Employee(2, "Alice", "IT", 70000, List.of("Java", "Spring Boot"), LocalDate.parse("2025-05-15")));
        employees.add(new Employee(3, "Bob", "Finance", 50000, List.of("Excel", "QuickBooks"), LocalDate.parse("2020-09-10")));
        employees.add(new Employee(4, "Diana", "Marketing", 45000, List.of("SEO", "Google Analytics"), LocalDate.parse("2023-03-20"), Optional.of(10)));
        employees.add(new Employee(5, "Ethan", "IT", 72000, List.of("Python", "AWS", "Java"), LocalDate.parse("2019-12-01"), Optional.of(2)));
        employees.add(new Employee(6, "Fiona", "HR", 43000, List.of("Recruitment", "Communication"), LocalDate.parse("2022-06-18"), Optional.of(1)));
        employees.add(new Employee(7, "George", "Sales", 47000, List.of("Negotiation", "CRM"), LocalDate.parse("2023-01-10")));
        employees.add(new Employee(8, "Hannah", "IT", 69000, List.of("Docker", "Kubernetes"), LocalDate.parse("2020-02-25"), Optional.of(2)));
        employees.add(new Employee(9, "Ivan", "Finance", 51000, List.of("Accounting", "Excel"), LocalDate.parse("2021-11-05")));
        employees.add(new Employee(10, "Julia", "Marketing", 46000, List.of("Content Creation", "Photoshop"), LocalDate.parse("2025-07-01")));



        //Department wise sencond highest salary
        Map<String, Double> map  = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.collectingAndThen(Collectors.toList() , list -> {
        list.sort(Comparator.comparing(Employee::getSalary).reversed());
        return list.size()> 1 ?  list.get(1).getSalary(): list.get(0).getSalary();
        })));
        System.out.println("Department wise sencond highest salary");
        for(Map.Entry<String, Double> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        String highestSalaryDepartment = map.entrySet().stream().max(Comparator.comparing(Map.Entry::getValue)).get().getKey();
        System.out.println("Highest salary department : " + highestSalaryDepartment);


        // Longest-Serving Employee per Department
        //First approach
//      Map<String, String > longestServingEmployeeMap =   employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.collectingAndThen(
//                Collectors.toList(),
//                list->
//                    list.stream().min(Comparator.comparing(Employee::getHireDate)).map(Employee::getName)
//                            .orElse("N/A")
//        )));

// second approach
        Map<String, String > longestServingEmployeeMap =   employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.collectingAndThen(
                Collectors.toList(),
                list->{
                    list.sort(Comparator.comparing(Employee::getHireDate));
                    return list.get(0).getName();
                }

        )));
        System.out.println("Longest-Serving Employee per Department");
      for(Map.Entry<String, String > longestServingEmployee: longestServingEmployeeMap.entrySet()) {
          System.out.println(longestServingEmployee.getKey() + " : " + longestServingEmployee.getValue());
      }



      //List Employees Whose Manager Earns Less

//        employees.stream()
//                .filter(e -> e.getManagerId() != null && e.getManagerId().isPresent())
//                .filter(e -> {
//                    Optional<Employee> manager = employees.stream()
//                            .filter(m -> m.getId() == e.getManagerId().get())
//                            .findFirst();
//                    return manager.isPresent() && e.getSalary() > manager.get().getSalary();
//                })
//                .forEach(System.out::println);



//List Employees Whose Manager Earns Less
        //
        // Step 1: Build a lookup map for managerId → Employee
        Map<Integer, Employee> employeeById = employees.stream()
                .collect(Collectors.toMap(Employee::getId, Function.identity()));

// Step 2: Filter employees whose manager exists and earns less
        System.out.println("Filter employees whose manager exists and earns less");
        employees.stream()
                .filter(e -> e.getManagerId()!=null &&  e.getManagerId().isPresent())
                .filter(e -> {
                    Employee manager = employeeById.get(e.getManagerId().get());
                    return manager != null && manager.getSalary() < e.getSalary();
                })
                .forEach(e-> System.out.println(e.toString()));



//Department Skill Diversity Score
 Map<String, List<String>> departSkills=        employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.collectingAndThen(Collectors.toList()
                , list ->{
                   List ls =  list.stream().flatMap(e -> e.getSkills().stream()).distinct().collect(Collectors.toList());
                    return ls;
                })));
        System.out.println("Department Skill Diversity Score");
        for(Map.Entry<String, List<String>> entry : departSkills.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue().toString());
        }



        //Top N Earners in the Company
       List<Employee> top3EarnerList= employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).limit(3).collect(Collectors.toList());
        System.out.println("Top 3 Earner List");
        for(Employee employee : top3EarnerList) {
            System.out.println(employee.toString());
        }

        //Which skill appears most frequently across all employees?
         employees.stream().flatMap(e-> e.getSkills().stream())
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue())
                 .ifPresent(e -> {System.out.println("Skill: " +e.getKey() +" Count: "+ e.getValue());});


        List<String> top3Skills = employees.stream()
                .flatMap(e -> e.getSkills().stream())
                .collect(Collectors.collectingAndThen(
                        Collectors.groupingBy(Function.identity(), Collectors.counting()),
                        map1 -> map1.entrySet()
                                .stream()
                                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                                .limit(3)
                                .map(Map.Entry::getKey)
                                .collect(Collectors.toList())
                ));
        System.out.println("Top 3 Skill Diversity Score"+ Arrays.toString(top3Skills.toArray()));




        // Compute the average salary of each manager’s team.
        Map<Optional<Integer>, Double> avgSalaryByManager = employees.stream()
                .filter(e -> e.getManagerId() != null) // Prevent null keys!
                .collect(Collectors.groupingBy(
                        Employee::getManagerId,
                        Collectors.averagingDouble(Employee::getSalary)
                ));

        avgSalaryByManager.forEach((managerId, avgSalary) ->
                System.out.println("ManagerId: " + managerId + " → Avg Salary: " + avgSalary)
        );

        //Filter employees who joined within the last 6 months.
        List<Employee> employeeListHireRecently = employees.stream()
                .filter(e-> e.getHireDate().isAfter(LocalDate.now().minusMonths(6)))
                .collect(Collectors.toList());

        for(Employee employee : employeeListHireRecently) {
            System.out.println(employee.getName() + " is hired on "+ employee.getHireDate());
        }
    }

}
