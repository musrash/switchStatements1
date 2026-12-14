package com.company;

public class Challange {

    public static void main(String[] args) {
        System.out.println(isLeapYear(2000));
        System.out.println(isLeapYear(2020));
        System.out.println(isLeapYear(1999));
        System.out.println(getDaysInMonth(8,202));
        System.out.println();

    }


    public static boolean isLeapYear(int year) {


        if (year >= 1 && year <= 9999
                && ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)) {
            return true;
        } else if (year < 1 || year > 9999) {
            return false;
        } else {
            return false;
        }


    }

    public static int getDaysInMonth(int month, int year) {

        if (month < 1 || month > 12 || year < 1 || year > 9999) {
            return -1;
        }
        switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> {
                return 31;
            }
            case 2 -> {
                if (isLeapYear(year)) {
                    return 29;
                } else {
                    return 28;
                }
            }
            default -> {
                return 30;
            }
        }

    }


}

