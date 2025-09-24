//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Cycles_2");
        System.out.println("HW_9");
        System.out.println("Задача 1");
        int firstFriday = 1;
        for (int i = 1; i < 31; i = i + 7) {
            System.out.println("Сегодня пятница " + i + ". Необходимо подготовить отчет");

        }
        System.out.println("Задача 2");
        System.out.println("Вариант первый с циклом do-while");
        int distance = 42195;
        int meters = 500;
        do {
            System.out.println("Держитесь!Осталось " + distance + " метров");
            distance = distance - meters;
        } while (distance >= 0);
        System.out.println("Вариант второй с циклом for");
        for (distance = 0; distance < 42195; distance += 500) {
            System.out.println("Держитесь! Осталось " + (42195 - distance) + " метров");
        }

        System.out.println("Задача 3");
        System.out.println("Первый вариант с циклом while ");
        int currentDay = 0;
        int budget = 1000;
        while (budget > 0) {
            currentDay++;
            if (currentDay % 5 == 0) {
                continue;
            } else {
                budget -= 100;

            }
        }
        System.out.println(currentDay);
        System.out.println("Второй вариант с циклом for ");
        budget = 1000;
        currentDay = 0;
        for (int days = 1; budget >= 100; days++) {
            if (days % 5 == 0) {
                currentDay++;
                continue;
            } else {
                budget -= 100;
            }
            currentDay++;
        }
        System.out.println(currentDay);
        System.out.println("Задача 4");
        int month = 0;
        double total = 0;
        while (total < 12_000_000) {
            total = total + 15000;
            month++;
            if (total >= 12_000_000)
                if (month % 6 == 0) {
                    total = total * 1.07;
                    break;
                }
            System.out.println(" Месяц " + month + " Сумма " + (int) total);
        }

        System.out.println("Задача 5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats <= 3) {
            minute++;

            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Перегрев! Зарядка приостановлена.");
                if (overheats > 3) {
                    break;
                }
                minute += 2;
            } else {
                charge += 2;
            }
        }

        if (overheats > 3) {
            System.out.println("Досрочное завершение зарядки из-за превышения количества перегревов. ");

        }
        System.out.println("Время зарядки составило " + minute + " минут. ");
        }
    }
