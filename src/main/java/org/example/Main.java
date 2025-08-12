package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("HowOldAreYou?");
        int age = scanner.nextInt();
        if (age < 18) {
            System.out.println("idiNahuiIdiot");
        } else if (age >= 18) {
            System.out.println("ComeHereBaby");
        }

        System.out.println("###########################################################################################");

        System.out.print("Введите текущую температуру (°C): ");
        int temperature = scanner.nextInt();
        System.out.println("Сейчас " + temperature + "°C");
        if (temperature < 5) {
            System.out.println("На улице " + temperature + "°C. Рекомендуется надеть шапку!");
        } else {
            System.out.println("На улице " + temperature + "°C. Шапка не требуется.");
        }

        System.out.println("###########################################################################################");

        System.out.print("Введите скорость (км/ч): ");
        int speed = scanner.nextInt();
        if (speed > 60) {
            System.out.println("Если ты дал тапку  " + speed + "км/ч , то ахуеть ты гонишь, красава");
        } else {
            System.out.println("Если скорость " + speed + "км/ч, то пиздец ты валенок");
        }

        System.out.println("###########################################################################################");

        String place;
        System.out.println(" Whod W haty k blatnyaky");
        System.out.println("Skolko years tebe?");
        int ages = scanner.nextInt();
        if (ages >= 2 && ages <= 6) {
            place = "Yagodka";
        } else if (ages >= 7 && ages <= 17) {
            place = "Na zavod Myzhikom";
        } else if (ages >= 18 && ages <= 24) {
            place = "V boevikov";
        } else if (ages >= 25) {
            place = " V SLON";
        } else {
            place = "V IDI V KALYASKY BARMALEY";
        }
        System.out.println("Если возраст " + age + ", opredelili " + place);

        System.out.println("###########################################################################################");

        int passengers = 85;

        int SITTING_SEATS = 60;
        int STANDING_SEATS = 42;
        int TOTAL_SEATS = SITTING_SEATS + STANDING_SEATS;

        if (passengers < SITTING_SEATS) {
            System.out.println("Есть сидячие места");
        } else if (passengers < TOTAL_SEATS) {
            System.out.println("Остались только стоячие места");
        } else {
            System.out.println("Вагон полон");
        }

        System.out.println("###########################################################################################");

        int one = 5;
        int two = 12;
        int three = 7;

        int max = one;

        if (two > max) {
            max = two;
        }

        if (three > max) {
            max = three;
        }

        System.out.println("Наибольшее число: " + max);

        System.out.println("###########################################################################################");

        //  int clientOS = 0;

        //switch (clientOS) {
        //  case 0:
        //    System.out.println("Установите версию приложения для iOS по ссылке");
        //  break;
        //case 1:
        //   System.out.println("Установите версию приложения для Android по ссылке");
        // break;
        //default:
        //  System.out.println("Некорректная операционная система");
        //}

        System.out.println("###########################################################################################");

        int clientOS = 0;
        int clientDeviceYear = 2016;

        String osName;
        if (clientOS == 0) {
            osName = "iOS";
        } else {
            osName = "Android";
        }

        String versionType;
        if (clientDeviceYear < 2015) {
            versionType = "облегченную";
        } else {
            versionType = "";
        }

        System.out.println("Установите " + versionType + " версию приложения для " + osName + " по ссылке");

        System.out.println("###########################################################################################");

        int year = 2058;

        boolean isLeap = (year % 400 == 0) || (year % 100 != 0 && year % 4 == 0);

        System.out.println(year + " год " + (isLeap ? "является" : "не является") + " високосным");
        int monthNumber = 7;
        String season;

        if (monthNumber == 12 || monthNumber == 1 || monthNumber == 2) {
            season = "зима";
        } else if (monthNumber >= 3 && monthNumber <= 5) {
            season = "весна";
        } else if (monthNumber >= 6 && monthNumber <= 8) {
            season = "лето";
        } else if (monthNumber >= 9 && monthNumber <= 11) {
            season = "осень";
        } else {
            System.out.println("Некорректный номер месяца");
            return;
        }

        System.out.println(monthNumber + " месяц принадлежит к сезону " + season);

    }
//Konec
}