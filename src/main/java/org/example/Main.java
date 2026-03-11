package org.example;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Employees> employees=List.of(
            new Employees(1, "khadir", 1, 10000),
            new Employees(2, "basheer",null, 20000),
            new Employees(3, "ibrahim", 1, 30000),
            new Employees(4, "ravi", 2, 15000),
            new Employees(5, "shashi", 2, 21000),
            new Employees(6, "sidda", 2, 17000)
        );
        // employee map to manager
        Map<Integer,List<Employees>> managerToEmployee=employees.stream()
                                .filter(e->e.getManagerId()!=null)
                                .collect(Collectors.groupingBy(e->e.getManagerId()));
        managerToEmployee.forEach((k,v)->System.out.println("Manager id : "+k+" -> "+v.stream().map(e->e.getName()).toList()));

        //employee not map to manager

        List<Employees> noManager=employees.stream()
                            .filter(e->e.getManagerId()==null)
                            .toList();
        noManager.forEach(e->System.out.println("Employee not map to Manager : "+e.getName()));

        //Manager with largest Team

        Optional<Map.Entry<Integer,List<Employees>>> largestTeam=managerToEmployee.entrySet().stream()
                                            .max(Comparator.comparingInt(e->e.getValue().size()));
                                            
        largestTeam.ifPresent(e->System.out.println("Manager with largest team : "+e.getKey()+" Size : "+e.getValue().size()));

        //Avrage salary of employee of each manager

        Map<Integer,Double> avgSalary=employees.stream()
                            .filter(e->e.getManagerId()!=null)
                            .collect(Collectors.groupingBy(e->e.getManagerId(),Collectors.averagingDouble(e->e.getSalary())));
        avgSalary.forEach((k,v)->System.out.println("manager "+ k +" Avg Salary "+ v));

        Optional<Employees> higestSalary=employees.stream()
                            .max(Comparator.comparingInt(e->e.getSalary()));

        System.out.println(higestSalary.get());

        Employees SecondHigestSalary=employees.stream()
                        .sorted(Comparator.comparingInt(Employees::getSalary).reversed())
                        .skip(1)
                        .findFirst().orElse(null);
        System.out.println(SecondHigestSalary);
        
        Map<Integer,String> emp=employees.stream()
        .collect(Collectors.toMap(
            e->e.getId(),
            e->e.getName()
        ));
        emp.forEach((k,v)->System.out.println(k+" -> "+v));
    }
}