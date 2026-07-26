package ru.netology.stats;

public class StatsService {

    //1. Сумма всех продаж;
    public long sum(long[] sales) {

        long total = 0;
        for (int i = 0; i < sales.length; i++) {
            total += sales[i];
        }
        return total;
    }

    // 2. Средняя сумма продаж в месяц;
    public double average(long[] sales) {

        return (double) sum(sales) / sales.length;
    }

    //3.Номер месяца, в котором был максимум продаж
    // (продажи на максимальную сумму)

    public int maxSales(long[] sales) {
        int maxMonth = 0; // номер месяца с максимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) {
                maxMonth = i;
            }
        }

        return maxMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }


    //4.Номер месяца, в котором был минимум продаж
    // (продажи на минимальную сумму)

    public int minSales(long[] sales) {
        int minMonth = 0; // номер месяца с минимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) { // значит, в рассматриваемом i-м месяце продаж меньше
                minMonth = i; // запомним его как минимальный
            }
        }

        return minMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    // 5. количество месяцев, в которых продажи были ниже среднего
    public int belowAverage(long[] sales) {
        double avg = average(sales);
        int count = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] < avg) {
                count++;
            }
        }
        return count;
    }

    // 6. количество месяцев, в которых продажи были выше среднего
    public int aboveAverage(long[] sales) {
        double avg = average(sales);
        int count = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] > avg) {
                count++;
            }
        }
        return count;
    }


}
