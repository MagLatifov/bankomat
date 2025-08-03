import java.util.*;

public class Main {
    //--- курсы валют, будем хранить в map, как ключ => значиение
   static Map<Currency, Double> cours = Map.of(
            Currency.getInstance("USD"),  91.45,
            Currency.getInstance("CNY"), 11.91,
            Currency.getInstance("KZT"), 0.19,
            Currency.getInstance("TRY"), 2.69,
            Currency.getInstance("RUB"), 1.00
    );

    static Map<Currency, Double> balans = new HashMap<>();

    public static void main(String[] args) {

        // устнавливаем начальный банк имеющей у нас валюты используем HashMap

        balans.put(Currency.getInstance("USD"), 0.00);
        balans.put(Currency.getInstance("CNY"), 0.00);
        balans.put(Currency.getInstance("KZT"), 0.00);
        balans.put(Currency.getInstance("TRY"), 0.00);
        balans.put(Currency.getInstance("RUB"), 0.00);
        //-------
        System.out.println("Приложение Банкомат");
        System.out.println("--------------------");
        glmenu();
        mainmenu();
    }

    public static void mainmenu() {
        int x = 1;
        do {
            Scanner scanner = new Scanner(System.in);

            int menupunkt = Integer.parseInt(scanner.nextLine());

            switch (menupunkt) {
                case 1:
                    showBalance();
                    //System.out.print("Для продолжкние нажмите Enter...");
                    scanner.nextLine();
                    glmenu();
                    break;
                case 2:
                    setInputAccount();
                    glmenu();
                    break;
                case 3:
                    takeoffCurrencyAccount();
                    glmenu();
                    break;
                case 4:
                    changeCurrencyAccount();
                    glmenu();
                    break;
                case 0:
                    System.out.println("Спасибо. До Свидание!!!");
                    x = 2;
                    break;
                default:
                    System.out.println("\n" + "Ошибка Выбора..." + "\n");
                    glmenu();
            }
        } while (x == 1);
    }

    // показать баланс
    public static void showBalance() {
        System.out.println(" ------ ------- -----");
        for (Map.Entry<Currency, Double> entry : balans.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        System.out.println(" ------ ------- -----");
    }

    //внесение средств на счет
    public static void setInputAccount() {
        Scanner comd = new Scanner(System.in);

        System.out.print("Введите сумму и валюту (через пробел): ");
        String comdtxt = comd.nextLine();
        String[] arrStr = comdtxt.split(" ");

        if (arrStr.length == 1) {
            System.out.println("Ошибка! Вы должны ввести два параметра...");
            comd.nextLine();
            //break;
        } else {
            Currency inputCur = Currency.getInstance(arrStr[1]);
            if (balans.containsKey(inputCur)) {
                double c = balans.get(inputCur);
                c = c + Double.parseDouble(arrStr[0]);
                balans.put(inputCur, c);
                // посмотрим сколько денег у нас
                System.out.println(balans);
                comd.nextLine();
            } else {
                System.out.println("Ошибка! Такой валюты нет...");
                comd.nextLine();
            }
        }
    }

    // обмен валюты
    public static void changeCurrencyAccount() {
        Scanner comd = new Scanner(System.in);
        System.out.print("Введите сумму и валюту (RUB, на что то или обратно) (через пробел): ");
        String comdtxt = comd.nextLine();
        String[] arrStr = comdtxt.split(" ");

        if (arrStr.length != 3) {
            System.out.print("Указано либо много или либо меньше параметров для обмена.");
            comd.nextLine();
        } else {
            Currency inputCurFrom = Currency.getInstance(arrStr[1]);
            Currency inputCurTo = Currency.getInstance(arrStr[2]);
            double sum = Double.parseDouble(arrStr[0]);

            if ( !balans.containsKey(inputCurFrom) || !balans.containsKey(inputCurTo)) {
                System.out.print("Не найдена валюта откуда брать или куда закидывать.");
                comd.nextLine();
            } else if (!cours.containsKey(inputCurTo)) {
                System.out.print("Не найден курс, куда переводить.");
                comd.nextLine();
            } else {

                double blFrom = balans.get(inputCurFrom);
                double blTo = balans.get(inputCurTo);
                double crTo = cours.get(inputCurTo);
                double crFrom = cours.get(inputCurFrom);

                if (sum > blFrom) {
                    System.out.print("Не возможно сделать обмен, так как у Вас не достаточно средств.");
                    comd.nextLine();
                } else {
                    double chng = Math.round( ((sum * crFrom) / crTo) * 100.0 ) / 100.0;
                    blFrom = blFrom - sum;
                    blTo = blTo + chng;
                    balans.put(inputCurFrom, blFrom);
                    balans.put(inputCurTo, blTo);
                }
            }
        }
    }

    // снять с баланса
    public static void takeoffCurrencyAccount() {
        Scanner comd = new Scanner(System.in);
        System.out.print("Введите сумму и валюту для снять (через пробел): ");
        String comdtxt = comd.nextLine();
        String[] arrStr = comdtxt.split(" ");

        if (arrStr.length == 1) {
            System.out.println("Ошибка! Вы должны ввести два параметра...");
            comd.nextLine();
        } else {
            Currency inputCur = Currency.getInstance(arrStr[1]);
            if (balans.containsKey(inputCur)) {
                double c = balans.get(inputCur);
                double msum = Double.parseDouble(arrStr[0]);
                if (msum > c) {
                    System.out.println("Недостаточно средств..");
                    comd.nextLine();
                } else {
                    c = Math.round((c - msum) * 100.0) / 100.0;
                    balans.put(inputCur, c);
                    // посмотрим сколько денег у нас
                    System.out.println("Снятие прошло успешно!");
                    comd.nextLine();
                }
            } else {
                System.out.println("Ошибка! Такой валюты нет...");
                comd.nextLine();
            }
        }
    }

    // главное меню
    public static void glmenu() {
        System.out.println("1. Баланс");
        System.out.println("2. Внести");
        System.out.println("3. Снять");
        System.out.println("4. Обменять");
        System.out.println("0. Выйти");
        System.out.print("Выберите вариант: ");
    }
}
