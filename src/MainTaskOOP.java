import taskOOP.task1.Book;
import taskOOP.task1.Library;
import taskOOP.task2.*;
import taskOOP.task2.Animal;
import taskOOP.task3.*;
import taskOOP.task4.*;
import taskOOP.task5.*;

import java.util.List;

public class MainTaskOOP {
    /*static void playSound(Animal animal) {
        animal.makeSound();
    }*/

    public static void main(String[] args) {

    /*Library library = new Library();

    Book b1 = new Book("1984", "Orwell", 1949);
    Book b2 = new Book("Clean Code", "Robert Martin", 2008);

    library.addBook(b1);
    library.addBook(b2);

    b1.borrow();
    library.showAvailableBooks();*/

   /* playSound(new Lion());
    playSound(new Elephant());
    playSound(new Monkey());*/

    /*Product phone = new Product("Phone", 800);
    Product laptop = new Product("Laptop", 1500);

    ShoppingCart cart = new ShoppingCart();
    cart.addItem(phone, 1);
    cart.addItem(laptop, 2);

    System.out.println("Total: " + cart.getTotalPrice());*/

       /* List<BankAccount> accounts = List.of(
                new SavingsAccount(4000),
                new CheckingAccount(4000)
        );

        for (BankAccount acc : accounts) {
            acc.withdraw(400);
            System.out.println(acc.balance);
        }
*/

        Student s1 = new UndergraduateStudent("Ali", 80);
        Student s2 = new GraduateStudent("Leyla", 80);

        System.out.println(s1.getFinalGrade());
        System.out.println(s2.getFinalGrade());

}}