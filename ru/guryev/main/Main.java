package ru.guryev.main;

import ru.guryev.geometry.Point;
import ru.guryev.weapon.Pistol;
import ru.guryev.weapon.Weapon;
import ru.guryev.weapon.MachineGun;
import ru.guryev.people.Name;
import ru.guryev.people.Shooter;
import ru.guryev.phone.PhoneBook;

import java.util.Scanner;
import java.util.NoSuchElementException;
import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) {
                    System.out.println("Ошибка: введите целое число!");
                    continue;
                }
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число!");
            } catch (NoSuchElementException e) {
                System.out.println("Ошибка ввода. Программа завершена.");
                System.exit(1);
            }
        }
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            int v = readInt(prompt);
            if (v > 0) return v;
            System.out.println("Ошибка: число должно быть положительным!");
        }
    }

    private static int readNonNegativeInt(String prompt) {
        while (true) {
            int v = readInt(prompt);
            if (v >= 0) return v;
            System.out.println("Ошибка: число не может быть отрицательным!");
        }
    }

    private static String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String line = sc.nextLine().trim();
                if (!line.isEmpty()) return line;
                System.out.println("Ошибка: строка не должна быть пустой!");
            } catch (NoSuchElementException e) {
                System.out.println("Ошибка ввода. Программа завершена.");
                System.exit(1);
            }
        }
    }

    private static String readOptionalString(String prompt) {
        System.out.print(prompt);
        try {
            return sc.nextLine().trim();
        } catch (NoSuchElementException e) {
            System.out.println("Ошибка ввода. Программа завершена.");
            System.exit(1);
            return "";
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Лабораторная №3 (Вариант 4) ===\n");

        demoNames();
        demoPistol();
        demoPhoneBook();
        demoMachineGun();
        demoShooters();
        demoPoints();
        demoPow(args);

        System.out.println("Все задания выполнены");
        sc.close();
    }

    private static void demoNames() {
        System.out.println("1.7 Непустые Имена");
        Name name = null;

        while (name == null) {
            String surname = readOptionalString("Фамилия (Enter - пропустить): ");
            String firstName = readOptionalString("Имя (Enter - пропустить): ");
            String patronymic = readOptionalString("Отчество (Enter - пропустить): ");

            try {
                name = new Name(
                        surname.isEmpty() ? null : surname,
                        firstName.isEmpty() ? null : firstName,
                        patronymic.isEmpty() ? null : patronymic
                );
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage() + " Повторите ввод.");
            }
        }

        System.out.println("Результат: " + name);
        System.out.println();
    }

    private static void demoPistol() {
        System.out.println("1.5 Перезарядка Пистолета");
        Pistol pistol = new Pistol(readPositiveInt("Вместимость: "));
        System.out.println("Создан: " + pistol);

        int ret = pistol.load(readNonNegativeInt("Зарядить патронов: "));
        if (ret > 0) System.out.println("Вернули лишних: " + ret);

        int shots = readNonNegativeInt("Сколько выстрелов: ");
        for (int i = 0; i < shots; i++) pistol.shoot();

        ret = pistol.load(readNonNegativeInt("Снова зарядить: "));
        if (ret > 0) System.out.println("Вернули лишних: " + ret);

        shots = readNonNegativeInt("Сколько выстрелов: ");
        for (int i = 0; i < shots; i++) pistol.shoot();

        System.out.print("Разрядить? (yes/no): ");
        String ans = sc.nextLine().trim().toLowerCase();
        if (ans.equals("yes") || ans.equals("y")) {
            System.out.println("Извлечено: " + pistol.unload());
        }
        System.out.println("Сейчас патронов: " + pistol.currentAmmo());
        System.out.println("Заряжен? " + pistol.isCharged());
        System.out.println("Контрольный выстрел:");
        pistol.shoot(); 
        
    }

    private static void demoPhoneBook() {
    System.out.println("2.3 Телефонный справочник");
    PhoneBook book = new PhoneBook();

    int n = readNonNegativeInt("Сколько контактов добавить: ");
    for (int i = 0; i < n; i++) {
        String phone;
        while (true) {
            phone = readString("  Телефон (только цифры): ");
            if (phone.matches("\\d+")) break;
            System.out.println("Ошибка: телефон должен состоять только из цифр!");
        }

        String name;
        while (true) {
            name = readString("  Имя: ");
            if (!name.matches("-?\\d+([.,]\\d+)?") && name.matches(".*\\p{L}.*")) break;
            System.out.println("Ошибка: введите имя (строку с буквами), а не число!");
        }

        String old = book.add(phone, name);
        if (old != null) System.out.println("  (заменён старый: " + old + ")");
    }

    System.out.println("Справочник: " + book);
    System.out.println("Количество контактов: " + book.size());

    // проверка наличия
    String checkName;
    while (true) {
        checkName = readString("Проверить имя (есть ли): ");
        if (!checkName.matches("-?\\d+([.,]\\d+)?") && checkName.matches(".*\\p{L}.*")) break;
        System.out.println("Ошибка: введите имя, а не число!");
    }
    System.out.println("Имя есть? " + book.containsName(checkName));

    String checkPhone;
    while (true) {
        checkPhone = readString("Проверить телефон (только цифры): ");
        if (checkPhone.matches("\\d+")) break;
        System.out.println("Ошибка: телефон должен состоять только из цифр!");
    }
    System.out.println("Телефон есть? " + book.containsPhone(checkPhone));
    // массивы
    System.out.println("Все пары: " + java.util.Arrays.toString(book.allPairs()));
    System.out.println("Все телефоны: " + java.util.Arrays.toString(book.allPhones()));
    System.out.println("Все имена: " + java.util.Arrays.toString(book.allNames()));

    String prefix = readString("Имена, начинающиеся с: ");
    System.out.println("Подходящие имена: " + java.util.Arrays.toString(book.namesStartingWith(prefix)));

    // удаление только по имени
    String toRemove;
    while (true) {
        toRemove = readName("Какое имя удалить: ");
        if (!toRemove.matches("-?\\d+([.,]\\d+)?")) break;
        System.out.println("Ошибка: введите имя, а не число!");
    }
    if (book.remove(toRemove)) {
        System.out.println("Контакт \"" + toRemove + "\" удалён.");
    } else {
    System.out.println("Ошибка: имя \"" + toRemove + "\" не найдено в справочнике.");
   }

   System.out.println("После удаления: " + book);
   System.out.println("Количество контактов: " + book.size());
 }

    private static void demoMachineGun() {
        System.out.println("3.4 Автомат");
        System.out.println("1 - по умолчанию (30/30)");
        System.out.println("2 - только вместимость");
        System.out.println("3 - вместимость + скорострельность");
        int mode = readInt("Выбор: ");

        MachineGun mg;
        switch (mode) {
            case 2:
                mg = new MachineGun(readPositiveInt("Вместимость: "));
                break;
            case 3:
                mg = new MachineGun(
                        readPositiveInt("Вместимость: "),
                        readPositiveInt("Скорострельность: ")
                );
                break;
            default:
                mg = new MachineGun();
        }
        System.out.println("Создан: " + mg);

        int ret = mg.load(readNonNegativeInt("Зарядить: "));
        if (ret > 0) System.out.println("Вернули лишних: " + ret);

        System.out.println("1 - просто стрелять (очередь по скорострельности)");
        System.out.println("2 - стрелять N секунд");
        int action = readInt("Выбор: ");

        if (action == 2) {
            int sec = readNonNegativeInt("Сколько секунд стрелять: ");
            System.out.println("Выстрелы (" + sec + " сек.):");
            mg.shoot(sec);
        } else {
            System.out.println("Выстрел:");
            mg.shoot();
        }
        System.out.println();
    }

   private static void demoShooters() {
    System.out.println("5.8 Лучший стрелок");

    Shooter s1 = new Shooter(readString("Имя 1-го стрелка (без оружия): "));
    Shooter s2 = new Shooter(readString("Имя 2-го стрелка (с пистолетом): "));
    Shooter s3 = new Shooter(readString("Имя 3-го стрелка (с автоматом): "));

    //смена имени 
    System.out.print("Поменять имя какому-то стрелку? (yes/no): ");
    if (isYes(sc.nextLine())) {
        int who = readShooterNumber("Кому поменять имя (1, 2 или 3): ");
        String newName = readString("Новое имя: ");
        if (who == 1) s1.setName(newName);
        else if (who == 2) s2.setName(newName);
        else s3.setName(newName);
    }

    // оружие 2-му (пистолет)
    Pistol p = new Pistol(readPositiveInt("Вместимость пистолета: "));
    p.load(readNonNegativeInt("Патронов в пистолет: "));
    s2.setWeapon(p);

    //оружие 3-му (автомат)
    MachineGun mg = new MachineGun(
            readPositiveInt("Вместимость автомата: "),
            readPositiveInt("Скорострельность: ")
    );
    mg.load(readNonNegativeInt("Патронов в автомат: "));
    s3.setWeapon(mg);

    //смена / снятие оружия
    System.out.print("Поменять или забрать оружие? (yes/no): ");
    if (isYes(sc.nextLine())) {
        int who = readShooterNumber("Кому (1, 2 или 3): ");
        System.out.println("1 — забрать оружие");
        System.out.println("2 — дать пистолет");
        System.out.println("3 — дать автомат");
        int action = readInt("Выбор: ");

        Weapon weapon = null;
        if (action == 2) {
            Pistol np = new Pistol(readPositiveInt("Вместимость пистолета: "));
            np.load(readNonNegativeInt("Патронов: "));
            weapon = np;
        } else if (action == 3) {
            MachineGun nmg = new MachineGun(
                    readPositiveInt("Вместимость автомата: "),
                    readPositiveInt("Скорострельность: ")
            );
            nmg.load(readNonNegativeInt("Патронов: "));
            weapon = nmg;
        }

        if (who == 1) s1.setWeapon(weapon);
        else if (who == 2) s2.setWeapon(weapon);
        else s3.setWeapon(weapon);
    }

    System.out.println("\nТекущее состояние:");
    System.out.println("1) " + s1);
    System.out.println("2) " + s2);
    System.out.println("3) " + s3);

    System.out.println("\nВыстрелы:");
    s1.shoot();
    s2.shoot();
    s3.shoot();
    System.out.println();
}

//вспомогательные методы

private static String readName(String prompt) {
    while (true) {
        String s = readString(prompt);
        // если строка целиком число — ошибка
        if (s.matches("-?\\d+")) {
            System.out.println("Ошибка: нужно ввести имя (не число)!");
            continue;
        }
        return s;
    }
}

private static boolean isYes(String s) {
    s = s.trim().toLowerCase();
    return s.equals("да") || s.equals("y") || s.equals("yes");
}

private static int readShooterNumber(String prompt) {
    while (true) {
        int n = readInt(prompt);
        if (n >= 1 && n <= 3) return n;
        System.out.println("Ошибка: введите 1, 2 или 3!");
    }
}

    private static void demoPoints() {
        System.out.println("--- 6.2 Сравнение точек ---");
        Point a = new Point(readInt("Точка A - X: "), readInt("Точка A - Y: "));
        Point b = new Point(readInt("Точка B - X: "), readInt("Точка B - Y: "));
        System.out.println(a + " equals " + b + " ? " + a.equals(b));
        System.out.println();
    }

    private static void demoPow(String[] args) {
        System.out.println("--- 7.3 Возведение в степень ---");
        String xStr, yStr;
        if (args.length >= 2) {
            xStr = args[0];
            yStr = args[1];
            System.out.println("Из аргументов: " + xStr + " ^ " + yStr);
        } else {
            xStr = readString("Основание X: ");
            yStr = readString("Степень Y: ");
        }
        try {
            System.out.println(xStr + " ^ " + yStr + " = " + powFromStrings(xStr, yStr));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: нужны целые числа!");
        }
    }

    //Задание 7.3
    public static double powFromStrings(String xStr, String yStr) {
        int x = parseInt(xStr);
        int y = parseInt(yStr);
        return pow(x, y);
    }
}