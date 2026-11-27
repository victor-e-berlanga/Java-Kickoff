import com.paymentsystem.model.*;
import com.paymentsystem.service.*;

public class App {

    public static void main(String[] args) {

        System.out.println("=== ENCAPSULATION ===");

        BankAccount account = new BankAccount(1000);

        account.deposit(500);
        account.withdraw(200);

        System.out.println("Current balance: $" + account.getBalance());


        System.out.println("\n=== INHERITANCE ===");

        Developer developer = new Developer(1, "John", 5000);
        Manager manager = new Manager(2, "Alice", 7000);

        System.out.println(developer);
        System.out.println(manager);


        System.out.println("\n=== POLYMORPHISM ===");

        Employee employee1 = developer;
        Employee employee2 = manager;

        employee1.work();
        employee2.work();


        System.out.println("\n=== ABSTRACTION ===");

        Payment creditCard = new CreditCardPayment(
            150, "123456789"
        );

        Payment paypal = new PayPalPayment(
            200, "example@gmail.com"
        );

        Payment bank = new BankTransferPayment(
            300, account
        );


        System.out.println("\n=== PAYMENT SYSTEM ===");

        PaymentProcessor processor = new PaymentProcessor();

        processor.process(creditCard);
        processor.process(paypal);
        processor.process(bank);

        System.out.println("Final bank balance: $" + account.getBalance());
    }
}
