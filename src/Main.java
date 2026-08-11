import java.util.SortedMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.public class Main {
public class Main {
    public static void main(String[] args) {
        System.out.println("Task 1");

        int firstFriday = 3;
        for (int day = 1; day <= 31; day++) {
            if ((day - firstFriday) % 7 == 0 && day >= firstFriday) {
                System.out.println("Сегодня пятница, " + day + " -е число. Необходимо подготовить отчет");
            }
            System.out.println("Task 2");
        }

        int distance = 0;
        do {
            int left = 42195 - distance;
            if (left < 0) left = 0;
            System.out.println("Держитесь! Осталось " + left + " метров");
            distance += 500;
        } while (distance <= 42195);

        System.out.println("Task 2-1");

        for (int dist = 0; dist <= 42195; dist += 500) {
            int left = 42195 - dist;
            if (left < 0) left = 0;
            System.out.println("Держитесь! Осталось " + left + " метров");
        }

        System.out.println("Task 3");
        System.out.println("Task 3 - while");
        int budget = 1000; // Например, пользователь ввёл 1000 рублей
        int day = 0;
        int daysCount = 0;
        int tempBudget = budget;

        while (tempBudget >= 0) {
            day++;
            if (day % 5 == 0) { // каждый пятый день — бесплатный
                daysCount++;
                continue;
            }
            if (tempBudget < 100) break; // если денег меньше 100, больше не получится оплатить
            tempBudget -= 100;
            daysCount++;
        }
        System.out.println("Всего дней по while: " + daysCount);

        System.out.println("Task 3 - for");
        budget = 1000;
        day = 0;
        daysCount = 0;
        tempBudget = budget;

        for (day = 1; ; day++) {
            if (day % 5 == 0) {
                daysCount++;
                continue;
            }
            if (tempBudget < 100) break;
            tempBudget -= 100;
            daysCount++;
        }
        System.out.println("Всего дней по for: " + daysCount);

        System.out.println("Task 4");
        int month = 0;
        int goal = 12_000_000;
        int addition = 15_000;
        double total = 0;

        while (true) {
            month++;
            total += addition;
            if (month % 6 == 0) {
                total += total * 0.07;
            }
            System.out.println("Месяц " + month + ". Сумма накоплений: " + (int)total + " руб.");
            if (total >= goal) {
                break;
            }
        }

        System.out.println("Task 5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;

        while (charge < 100 && overheats <= 3) {
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Перегрев! Зарядка прервана на 2 минуты. Перегревов: " + overheats);
                minute += 2;
                if (overheats > 3) {
                    System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                    break;
                }
                continue;
            }
            charge += 2;
            if (charge > 100) charge = 100;
        }
        System.out.println("Время зарядки составило " + minute + " минут");
    }
}



