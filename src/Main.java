//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    int savings = 0;
    int total = 0;
    while (savings < 2459000) {
        total++;
        savings = savings + 15000;
        System.out.println("Месяц " + total + " , сумма накоплений равна " + savings + " рублей");
    }
    int i = 1;
    while (i <= 10) {
        System.out.print(i + " ");
        i++;
    }
    System.out.println();
    for (int j = 10; j > 0; j--) {
        System.out.print(j + " ");
    }
    int y = 12000000;
    int year = 0;
    while (year <= 10) {
        y = y + y * (17 - 8) / 1000;
        System.out.println("Год " + year + " численность населения составляет " + y);
        year++;
    }
    double savings2 = 15000;
    int month = 0;

    while (savings2 < 12000000) {
        month++;
        savings2 = savings2 + savings2 * 0.07;

        System.out.println("Месяц " + month + ", сумма накоплений равна " + savings2 + " рублей");
    }
    double savings3 = 15000;
    int month2 = 0;

    while (savings3 < 12000000) {
        month2++;
        savings3 = savings3 + savings3 * 0.07;
        if (month2 % 6 == 0) {
            System.out.println("Месяц " + month2 + ", сумма накоплений равна " + savings3 + " рублей");
        }
    }
    double savings4 = 15000;
    int month3 = 0;

    while (month3<9*12) {
        month3++;
        savings4 = savings4 + savings4 * 0.07;
        if (month3 % 6 == 0) {
            System.out.println("Месяц " + month3 + ", сумма накоплений равна " + savings4 + " рублей");
        }
    }
    int firstFriday = 3;
    int day = firstFriday;

    while (day <= 31) {
        System.out.println("Сегодня пятница, " + day + "-е число. Необходимо подготовить отчет");
        day += 7;
    }
    int currentYear = 2024;

    int startYear = currentYear - 200;
    int endYear = currentYear + 100;

    int cometYear = 0;

    while (cometYear <= endYear) {
        if (cometYear >= startYear) {
            System.out.println(cometYear);
        }
        cometYear += 79;
    }
}
