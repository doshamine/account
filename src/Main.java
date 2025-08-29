import account.Account;
import account.CreditAccount;
import account.SimpleAccount;
import logger.Logger;
import logger.SimpleLogger;
import logger.SmartLogger;

public class Main {
    public static void main(String[] args) {

        Account simple = new SimpleAccount(1000);
        Account credit = new CreditAccount(500, -500);

        System.out.println("Исходный баланс SimpleAccount: " + simple.getBalance());
        System.out.println("Исходный баланс CreditAccount: " + credit.getBalance());

        simple.add(300);
        credit.add(200);

        System.out.println("SimpleAccount после пополнения: " + simple.getBalance());
        System.out.println("CreditAccount после пополнения: " + credit.getBalance());

        boolean paidSimple = simple.pay(700);
        boolean paidCredit = credit.pay(1900);

        System.out.println("Оплата 700 с SimpleAccount: " + paidSimple + ", баланс: " + simple.getBalance());
        System.out.println("Оплата 900 с CreditAccount: " + paidCredit + ", баланс: " + credit.getBalance());

        boolean transferred = simple.transfer(credit, 200);
        System.out.println("Перевод 200 с SimpleAccount на CreditAccount: " + transferred);
        System.out.println("Баланс SimpleAccount: " + simple.getBalance());
        System.out.println("Баланс CreditAccount: " + credit.getBalance());

        /*-----------------------------*/

        Logger simpleLogger = new SimpleLogger();
        Logger smartLogger = new SmartLogger();

        System.out.println("Тест SimpleLogger:");
        simpleLogger.log("Запуск приложения");
        simpleLogger.log("Ошибка при чтении файла");

        System.out.println("\nТест SmartLogger:");
        smartLogger.log("Запуск приложения");
        smartLogger.log("Ошибка при чтении файла");
        smartLogger.log("Операция завершена успешно");
        smartLogger.log("Critical error: Out of memory");
    }
}