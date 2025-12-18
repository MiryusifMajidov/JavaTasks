import task1.*;
import task2.*;
import Task3.*;
import task4.*;
import task4.Employee;


public class Main {
    public static void main(String[] args) {
        /*Animal dog = new Dog();
        Animal cat = new Cat();

        dog.sound();
        cat.sound();*/

        /*Employee emp = new Employee("Yusif", 22, 1500);
        emp.display();*/
        /*Shape c = new Circle(5);
        Shape s = new Square(4);

        System.out.println("Circle Area: " + c.area());
        System.out.println("Square Area: " + s.area());*/

        /*ElectricCar tesla = new ElectricCar();
        tesla.start();
        tesla.drive();
        tesla.charge();*/
        Employee[] employees = {
                new Manager(),
                new Developer(),
                new Manager()
        };

        for (Employee emp : employees) {
            System.out.println("Salary: " + emp.calculateSalary());
        }
    }
}