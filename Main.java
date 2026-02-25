import java.util.Scanner;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        TreeMap<String, String> phoneBook = new TreeMap<>();
        Scanner scan = new Scanner(System.in);

        phoneBook.put("Игорь", "89999999999");
        phoneBook.put("89999999999", "Игорь");

        for (;;) {
            System.out.println("Нажмите 0 - показать всех абонентов");
            System.out.println("Введите номер телефона (8XXXXXXXXXX) или имя:");

            String choice = scan.nextLine();

            if (choice.equals("0")) {
                int number = 1;
                System.out.println("ВСЕ АБОНЕНТЫ:");
                for (String key : phoneBook.keySet()) {
                    if (!key.startsWith("8")) {
                        String phone = phoneBook.get(key);
                        System.out.println(number + ") " + key + " - " + phone);
                        number++;
                    }
                }
                continue;
            }

            boolean isPhone = choice.startsWith("8") && choice.length() == 11;

            if (isPhone) {
                if (phoneBook.containsKey(choice)) {
                    String name = phoneBook.get(choice);
                    System.out.println(choice + " - " + name);
                } else {
                    System.out.println("Такого телефона нет в базе! Добавить? (да/нет)");
                    String answer = scan.nextLine();

                    if (answer.equals("да")) {
                        System.out.println("Введите имя:");
                        String newName = scan.nextLine();
                        phoneBook.put(newName, choice);
                        phoneBook.put(choice, newName);
                        System.out.println("Контакт добавлен");
                    } else if (answer.equals("нет")) {
                        System.out.println("Отмена");
                    } else {
                        System.out.println("Не понял вас");
                    }
                }
            }
            else if (phoneBook.containsKey(choice)) {
                String phone = phoneBook.get(choice);
                System.out.println(choice + " - " + phone);
            }
            else {
                System.out.println("Имя не найдено! Добавить? (да/нет)");
                String answer = scan.nextLine();

                if (answer.equals("да")) {
                    System.out.println("Введите номер телефона (8XXXXXXXXXX):");
                    String newPhone = scan.nextLine();

                    if (newPhone.startsWith("8") && newPhone.length() == 11) {
                        phoneBook.put(choice, newPhone);
                        phoneBook.put(newPhone, choice);
                        System.out.println("Контакт добавлен");
                    } else {
                        System.out.println("Неверный формат телефона");
                    }
                } else if (answer.equals("нет")) {
                    System.out.println("Отмена");
                } else {
                    System.out.println("Не понял вас");
                }
            }
        }
    }
}