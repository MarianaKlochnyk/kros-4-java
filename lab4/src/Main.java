import model.Payment;
import repository.FileManager;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static FileManager repository;

    public static void main(String[] args) {

        repository = new FileManager("payments.dat");
        Scanner input = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Додати платіж");
            System.out.println("2. Показати всі платежі");
            System.out.println("3. Пошук за адресою");
            System.out.println("4. Підсумки по користувачу та послузі");
            System.out.println("0. Вихід");

            choice = Integer.parseInt(input.nextLine());

            switch (choice) {
                case 1:
                    Payment payment = inputNewPayment();
                    List<Payment> list = repository.getAll();
                    list.add(payment);
                    repository.save(list);
                    System.out.println("Додано!");
                    break;

                case 2:
                    showAllPayments();
                    break;

                case 3:
                    searchByAddress();
                    break;

                case 4:
                    showTotals();
                    break;

                case 0:
                    System.out.println("Вихід...");
                    return;

                default:
                    System.out.println("Невірний вибір");
            }
        }
    }

    private static Payment inputNewPayment() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введіть прізвище:");
        String surname = scanner.nextLine();

        System.out.println("Введіть адресу:");
        String address = scanner.nextLine();

        // Меню вибору послуги
        String[] services = {"Вода", "Газ", "Світло", "Інтернет"};
        System.out.println("Виберіть послугу:");
        for (int i = 0; i < services.length; i++) {
            System.out.println((i + 1) + ". " + services[i]);
        }

        int serviceChoice;
        while (true) {
            System.out.print("Ваш вибір (1-" + services.length + "): ");
            serviceChoice = Integer.parseInt(scanner.nextLine());
            if (serviceChoice >= 1 && serviceChoice <= services.length) break;
            System.out.println("Невірний вибір, спробуйте ще раз.");
        }
        String service = services[serviceChoice - 1];

        System.out.println("Введіть дату (yyyy-MM-dd):");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        System.out.println("Введіть суму:");
        int amount = Integer.parseInt(scanner.nextLine());

        return new Payment(surname, address, service, date, amount);
    }

    private static void showAllPayments() {
        List<Payment> payments = repository.getAll();

        if (payments.isEmpty()) {
            System.out.println("Список платежів порожній.");
            return;
        }

        System.out.println("\n===== СПИСОК ПЛАТЕЖІВ =====");
        System.out.printf("%-3s %-15s %-15s %-15s %-12s %-8s\n",
                "№", "Користувач", "Адреса", "Послуга", "Дата", "Сума");
        System.out.println("------------------------------------------------------------------");

        int i = 1;
        for (Payment p : payments) {
            System.out.printf("%-3d %-15s %-15s %-15s %-12s %-8d\n",
                    i++,
                    p.getSurname(),
                    p.getAddress(),
                    p.getService(),
                    p.getDate(),
                    p.getAmount());
        }
    }

    private static void searchByAddress() {
        Scanner input = new Scanner(System.in);
        System.out.println("Введіть адресу:");
        String address = input.nextLine();

        List<Payment> payments = repository.getAll();
        boolean found = false;

        System.out.println("\n===== РЕЗУЛЬТАТ ПОШУКУ =====");

        for (Payment p : payments) {
            if (p.getAddress().equalsIgnoreCase(address)) {
                System.out.printf("%-15s %-15s %-15s %-12s %-8d\n",
                        p.getSurname(),
                        p.getAddress(),
                        p.getService(),
                        p.getDate(),
                        p.getAmount());
                found = true;
            }
        }

        if (!found) {
            System.out.println("За цією адресою платежів не знайдено.");
        }
    }

    private static void showTotals() {
        List<Payment> payments = repository.getAll();

        if (payments.isEmpty()) {
            System.out.println("Немає даних.");
            return;
        }

        Map<String, Double> totals = new java.util.HashMap<>();
        for (Payment p : payments) {
            String key = p.getSurname() + " | " + p.getService();
            totals.put(key, totals.getOrDefault(key, 0.0) + p.getAmount());
        }

        System.out.println("\n========= ПІДСУМКИ =========");
        System.out.printf("%-20s %-10s\n", "Користувач | Послуга", "Сума");
        System.out.println("---------------------------------------");

        for (Map.Entry<String, Double> entry : totals.entrySet()) {
            System.out.printf("%-20s %.2f грн\n",
                    entry.getKey(),
                    entry.getValue());
        }
    }
}