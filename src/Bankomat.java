import java.util.Scanner;

public class Bankomat {
    private double balance;
    public Bankomat(double inBalance) {
        this.balance = inBalance;
    }
    public void start() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            menu();
            System.out.print(" Выберите действие: ");
            int action = scanner.nextInt();
            if (action == 5) {
                System.out.println(" До свидания!");
                break;
            }
            processAction(action, scanner);
            System.out.println();
        }
        scanner.close();
    }
    private void menu() {
        System.out.println("1. Проверять баланс");
        System.out.println("2. Внести дипозит");
        System.out.println("3. Перевести деньги");
        System.out.println("4. Снять деньги");
        System.out.println("5. Выйти с программы");
        System.out.println();
    }
    private void processAction(int action, Scanner scanner) {
        switch (action) {
            case 1:
                checkBalance();
                break;
            case 4:
                withdrawMoney(scanner);
                break;
            default:
                System.out.println(" Эта функция в разработке");
        }
    }
    private void checkBalance() {
        System.out.println(" Ваш баланс: " + balance + " руб");
    }
    private void withdrawMoney(Scanner scanner) {
        System.out.print(" Введите сумму которую хотите вывести  ");
        int amount = scanner.nextInt();
        if (amount > balance) {
            System.out.println(" Недостаточно средств!");
            return;
        }
        if (amount % 10 != 0) {
            System.out.println(" Сумма должна быть кратной 10!");
            return;
        }
        showWithdrawalOptions(amount, scanner);
    }
    private void showWithdrawalOptions(int amount, Scanner scanner) {
        System.out.println();
        System.out.println(" Выберите способ вывода денег:");
        System.out.println();
        int option = 1;
        if (amount % 1000 == 0) {
            int count = amount / 1000;
            System.out.println( option+ " : Вывести " + amount + " по 1000 руб " + count + " штук "  );
            option++;
        }
        if (amount % 500 == 0) {
            int count = amount / 500;
            System.out.println( option+" : Вывести " + amount + " по 500 руб " + count + " штук " );
            option++;
        }
        if (amount % 200 == 0) {
            int count = amount / 200;
            System.out.println( option+ " : Вывести " + amount + " по 200 руб " + count + " штук " );
            option++;
        }
        if (amount % 100 == 0) {
            int count = amount / 100;
            System.out.println(  option+" : Вывести " + amount + " по 100 руб " + count + " штук  " );
            option++;
        }
        if (amount % 50 == 0) {
            int count = amount / 50;
            System.out.println(option+ " : Вывести " + amount + " по 50 руб " + count + " штук " );
            option++;
        }
        if (amount % 10 == 0) {
            int count = amount / 10;
            System.out.println(option+ " : Вывести " + amount + " по 10 руб " + count + " штук " );
        }
        System.out.println();
        System.out.print(" : Выберите способ вывода денег  ");
        int choice = scanner.nextInt();
        processWithdrawal(amount, choice);
    }
    private void processWithdrawal(int amount, int choice) {
        System.out.println();
        System.out.println(" Операция выполняется...");
        balance -= amount;
        System.out.println(" Успешно выведено: " + amount + " руб");
        System.out.println(" Остаток на счете: " + balance + " руб");
        System.out.println();
        dispenseCash(amount, choice);
    }
    private void dispenseCash(int amount, int choice) {
        System.out.println(" Выданы купюры:");
        int[] denominations = {1000, 500, 200, 100, 50, 10};
        if (choice >= 1 && choice <= 6) {
            int selectedDenom = denominations[choice - 1];
            int count = amount / selectedDenom;
            System.out.println("- " + count + " x " + selectedDenom + " руб");
        } else {
            System.out.println("- Смешанные купюры");
        }
        System.out.println();
        System.out.println(" Спасибо за использование нашего банкомата!");
    }
}
