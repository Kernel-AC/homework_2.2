import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1");
        checkTheLeapYear(1959);
        checkTheLeapYear(2000);
        checkTheLeapYear(2001);
        System.out.println();
        System.out.println("Задание 2");
        defineAppVersion(0, 2026);
        defineAppVersion(1, 1999);
        defineAppVersion(2, 2026);
        defineAppVersion(2, 1600);
        System.out.println();
        System.out.println("задание 3");
        printCardDeliveryDays(0);
        printCardDeliveryDays(23);
        printCardDeliveryDays(89);
        printCardDeliveryDays(103);

    }

    public static void checkTheLeapYear(int year) {
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println(year + " Високосный год.");
        } else {
            System.out.println(year + " Не високосный год.");
        }
    }

    public static void defineAppVersion(int mobileOs, int mobileYear) {
        int currentYear = LocalDate.now().getYear();
        String mobileOsName = switch (mobileOs) {
            case 0 -> "IOS";
            case 1 -> "Android";
            case 2 -> "Неизвестная OS";
            default -> "Неподдерживаемая операционная система";
        };
        if (mobileYear != currentYear) {
            System.out.println("Установите облегченную версию приложения для " + mobileOsName + " по ссылке.");
        } else {
            System.out.println("Установите обычную версию приложения для " + mobileOsName + " по ссылке.");
        }
    }

    public static int calculateDeliveryDays(int distance) {
        if (distance <= 0) {
            return 0; // Некорректное расстояние
        } else if (distance <= 20) {
            return 1; // Доставка в пределах 20 км — 1 день
        } else if (distance <= 60) {
            return 2; // 20–60 км — 2 дня
        } else if (distance <= 100) {
            return 3; // 60–100 км — 3 дня
        } else {
            return -1; // Свыше 100 км — доставка невозможна
        }
    }

    public static void printCardDeliveryDays(int distance) {
        int days = calculateDeliveryDays(distance);

        if (days == 0) {
            System.out.println("Указано некорректное расстояние.");
        } else if (days == -1) {
            System.out.println("Доставка на расстояние более 100 км не осуществляется.");
        } else {
            System.out.println("Потребуется дней: " + days);
        }

    }
}