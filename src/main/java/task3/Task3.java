package task3;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Task3
{
    public static void main(String[] args){
        List<Employee> employees=new ArrayList<>();
        Employee e1=new Employee("Иванов Иван Иванови",35,"Oтдел образования",500000.00);
        Employee e2 =new Employee("Алешина Мария Николаевна", 40,"Отдел социальной политики", 450000.00);
        Employee e3=new Employee("Федотова Анастасия Петровна", 34,"Отдел образования",378000.00);
        Employee e4=new Employee("Васильев Антон Михайлович", 42, "Отдел спорта", 278000.00);
        Employee e5=new Employee("Глинка Мария Вячеславовна",29,"Отдел культуры", 350000.00);
        employees.add(e1);
        employees.add(e2);
        employees.add(e3);
        employees.add(e4);
        employees.add(e5);
        List<String> str=employees.stream().map(e->e.getFullName()+" - "+e.getDepartment()).toList();
        System.out.println(str);
    }
}
