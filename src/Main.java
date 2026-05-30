import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        System.out.println();

        // Задание 1
        taskBorder(1, true);

        isLeapYear(2000);
        isLeapYear(2001);

        // Задание 2
        taskBorder(2, false);

        suggestAppVersion(0, 2014);
        suggestAppVersion(1, 2026);

        // Задание 3
        taskBorder(3, false);

        System.out.println("Потребуется дней: " + calculateDeliveryDays(15));
        System.out.println("Потребуется дней: " + calculateDeliveryDays(95));
    }

    public static void isLeapYear(int year) {
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println(year + " год — високосный год");
        } else {
            System.out.println(year + " год — невисокосный год");
        }
    }

    public static void suggestAppVersion(int clientOS, int clientDeviceYear) {
        int currentYear = LocalDate.now().getYear();

        if (clientOS == 0 && clientDeviceYear == currentYear) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear == currentYear) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else if (clientOS == 0 && clientDeviceYear < currentYear) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear < currentYear) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        }
    }

    public static int calculateDeliveryDays(int deliveryDistance) {
        if (deliveryDistance > 100) {
            return -1;
        } else if (deliveryDistance < 20) {
            return 1;
        } else if (deliveryDistance < 60) {
            return 2;
        } else {
            return 3;
        }
    }

    public static void taskBorder(int taskNum, boolean isStart) {
        if (!isStart) {
            System.out.println("-------------------------------");
        }

        System.out.println("ЗАДАЧА " + taskNum);
    }
}