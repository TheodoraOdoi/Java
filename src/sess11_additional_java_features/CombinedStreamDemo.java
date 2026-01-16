package sess11_additional_java_features;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/** 
 * Java program to demonstrate all the major stream operations.
 * 
 * @author Window
 */
public class CombinedStreamDemo
{
    
    //=======================================
    // Simple Student Class
    //=======================================
    static class Student
    {
        private String name;
        private int age;
        private List<Integer> grades;

        //===================================
        //Constructors
        //===================================
        public Student(String name, int age, List<Integer> grades)
        {
            this.name = name;
            this.age = age;
            this.grades = grades;
        }
        
        //====================================
        // Getters
        //====================================
        public String getName()
        {
            return name;
        }

        public int getAge()
        {
            return age;
        }

        public List<Integer> getGrades()
        {
            return grades;
        }
        
        //============================
        //Overridden Method
        //============================
        @Override
        public String toString()
        {
            return "name = " + name + ", age = " + age + ",grades = " + grades;
        }
         
    }
    
    //=======================================
    // Simple Employee Class
    //=======================================
    static class Employee
    {
        private String name;
        private String department;
        private double salary;
        
        //===================================
        // Constructors
        //===================================
        public Employee(String name, String department, double salary)
        {
            this.name = name;
            this.department = department;
            this.salary = salary;
        }
        
        //==================================
        //Getters
        //==================================
        public String getName()
        {
            return name;
        }

        public String getDepartment()
        {
            return department;
        }

        public double getSalary()
        {
            return salary;
        }
        
        //=================================
        //Overridden methods
        //==================================
        @Override
        public String toString()
        {
            return "Employee " + "name = " + name + ", department = " + department + ", salary = " + salary + '.';
        }
        
    }
    
    // main method begins program execution
    public static void main(String[] args)
    {
        //==========================================
        // 1. Create dummy Student & Employee data
        //==========================================
        
        List<Student> students = Arrays.asList(
                new Student("Jane Kamau", 20, Arrays.asList(78,85,90)),
                new Student("Aria Hassan", 19, Arrays.asList(88,92,79)),
                new Student("Theo Dora", 22, Arrays.asList(95,90,100)),
                new Student("Nana Ama", 20, Arrays.asList(55,60,65))
        );
        
        List<Employee> employees = Arrays.asList(
                new Employee("Abena Addo", "HR", 65000),
                new Employee("Kwabena Nana", "IT", 80000),
                new Employee("Ajoa Kojo", "Finance", 85000),
                new Employee("Amaka Indo", "IT", 90000),
                new Employee("Emeka Nnamdi", "Finance", 75000)
        );
        
        //===============================================
        // 2. map(): convert Student names to uppercase
        //===============================================
        List<String> upperCaseStudentNames = students.stream().map(s-> s.getName().toUpperCase()).toList();
        
        System.out.println("Using map() to convert student names to upper case.");
        System.out.println(upperCaseStudentNames);
        
        //============================================
        // 3. sorted(): Sort Student by age ascending
        //============================================
        List<Student> sortedByAge = students.stream().sorted(Comparator.comparingInt(Student::getAge)).toList();
        
        System.out.println("\nUsing sorted() to arrange students by age.");
        sortedByAge.forEach(System.out::println);
        
        //=================================================
        // 4. filter(): filter Students with a mean > 80
        //=================================================
        List<Student> meanAbove80 = students.stream().filter(s-> s.getGrades().stream().mapToInt(i-> i).average().orElse(0) > 80).toList();
        
        System.out.println("\nUsing filter() to get students with a mean grade above 80.");
        meanAbove80.forEach(System.out::println);
        
        //======================================================
        // 5. flatMap(): put(flatten) all grades into one list
        //======================================================
        List<Integer> allGrades  = students.stream().flatMap(s-> s.getGrades().stream()).toList();
        
        System.out.println("\nUsing flatMap() to merge all grades into one list.");
        System.out.println(allGrades);
        
        //=======================================================
        // 6. reduce(): use reduce to get the sum of all grades
        //=======================================================
        int classTotal = allGrades.stream().reduce(0, Integer::sum);
        
        System.out.println("\nreduce() - sum of all student grade is: " + classTotal);
        
        //================================================================
        // 7. collect(): use collect to convert employee names to a set
        //================================================================
        Set<String> employeeNames = employees.stream().map(Employee::getName).collect(Collectors.toSet());
        
        System.out.println("\nUse collect() to get a set of employee names");
        System.out.println(employeeNames);
        
        //===================================================
        // 8. groupingBy(): Group employees by department
        //===================================================
        Map<String, List<Employee>> groupedByDept = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));
        
        System.out.println("\nUse collect() to group employees by department");
        groupedByDept.forEach((dept, empList) -> {
                System.out.println(dept + ": " + empList);
                
        // =======================================================
        // 9. groupingBy + reducing: Total salary per department
        // =======================================================
        Map<String, Double> salaryTotals = employees.stream()
            .collect(Collectors.groupingBy(
                    Employee::getDepartment,
                    Collectors.summingDouble(Employee::getSalary)
            ));
 
        System.out.println("\ngroupingBy() + summingDouble() – Salary cost per department:");
        salaryTotals.forEach((dept, total) ->
                System.out.println(dept + ": $" + total)
        );
 
 
        // =======================================================
        // 10. Combined stream pipeline example
        // =======================================================
        System.out.println("\nCombined Example – Names of students older than 20, sorted, uppercase:");
 
        List<String> finalList = students.stream()
                .filter(s -> s.getAge() > 20)          // keep students older than 20
                .sorted(Comparator.comparing(Student::getName))
                .map(Student::getName)                // extract names
                .map(String::toUpperCase)             // uppercase
                .collect(Collectors.toList());
 
        System.out.println(finalList);
    });
        
    }
}
