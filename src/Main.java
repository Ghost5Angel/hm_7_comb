public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");
        int clientOS = 0; //(0 — iOS, 1 — Android).
        if(clientOS == 0){
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Что-то пошло не так");
        }
        System.out.println("Задача 2");
        int clientDeviceYear = 2014;
        if (clientOS == 0 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS == 0 && clientDeviceYear >= 2015) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (clientOS == 1 && clientDeviceYear >= 2015) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Что-то пошло не так");
        }

        System.out.println("Задача 3");
        int year = 2012;
        if (((year % 4) == 0) || (((year % 400 == 0)) && ((year % 100) != 0))){
            System.out.println(year + "год является високосным");
        } else {
            System.out.println(year + " год не является високосным");
        }
        System.out.println("Задача 4");
        int deliveryDistance = 155;
        int deliveryTime = 1;
        if (deliveryDistance > 20){
            deliveryTime ++;
        }
        if (deliveryDistance > 60) {
            deliveryTime ++;
        }
        if (deliveryDistance > 100) {
            System.out.println("Доставки нет");
            deliveryTime = 0;
        }
        if (deliveryTime> 0){
            System.out.println("Потребуется дней: " + deliveryTime);
        }

         System.out.println("Задача 5");
        int  monthNumber = 11;
        switch (monthNumber) {
            case 1, 2, 12:
                System.out.println("Месяц " + monthNumber+ " пренадлежит к сезону ЗИМА");
                break;
            case 3, 4, 5:
                System.out.println("Месяц " + monthNumber+ " пренадлежит к сезону ВЕСНА");
                break;
            case 6, 7, 8:
                System.out.println("Месяц " + monthNumber+ " пренадлежит к сезону ЛЕТО");
                break;
            case 9, 10, 11:
                System.out.println("Месяц " + monthNumber+ " пренадлежит к сезону ОСЕНЬ");
                break;
            default:
                System.out.println("Номер месяца больше 12");
        }
    }
}