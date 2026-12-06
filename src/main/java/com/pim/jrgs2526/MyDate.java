package com.pim.jrgs2526;

import java.security.InvalidParameterException;

public class MyDate {

    public static final String ERR_INVALID_YEAR = "Year value not valid";
    public static final String ERR_INVALID_MONTH = "Month value not valid";
    public static final String ERR_INVALID_DAY = "Day value not valid";
    public static final String ERR_INVALID_DATE = "Invalid date";


    private int day;
    private Months month;
    private int year;

    public MyDate(int day, Months month, int year){
        if (month == null) {
            throw new IllegalArgumentException(ERR_INVALID_MONTH);
        }

        try {
            validateDate(day, month, year);
        }catch(IllegalArgumentException e){
            throw new IllegalArgumentException(ERR_INVALID_DATE);
        }

        this.day = day;
        this.month = month;
        this.year = year;
    }

    public MyDate(){
        this(1, Months.JANUARY, 0);
    }

    public boolean isLeapYear(int year){
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }

    private int daysInMonth(Months month, int year){
        switch(month) {
            case FEBRUARY:
                return isLeapYear(year) ? 29 : 28;
            case APRIL:
            case JUNE:
            case SEPTEMBER:
            case NOVEMBER:
                return 30;
            default:
                return 31;
        }
    }

    public int getDay(){
        return day;
    }

    public void setDay(int day){
        try{
            validateDate(day, this.month, this.year);
        } catch(IllegalArgumentException e){
            throw new IllegalArgumentException(ERR_INVALID_DAY);
        }
        this.day = day;
    }

    public Months getMonth(){
        return this.month;
    }

    public void setMonth(Months month){
        try{
            validateDate(this.day, month, this.year);
        } catch(IllegalArgumentException e){
            throw new IllegalArgumentException(ERR_INVALID_MONTH);
        }

        this.month = month;
    }

    public int getYear(){
        return this.year;
    }

    public void setYear(int year){
        try{
            validateDate(this.day, this.month, year);
        } catch(IllegalArgumentException e){
            throw new IllegalArgumentException(ERR_INVALID_YEAR);

        }
        this.year = year;
    }

    public void validateDate(int day, Months month, int year){
        if(day < 1 || day > daysInMonth(month, year)){
            throw new IllegalArgumentException();
        }
    }

    public enum Months {
        JANUARY(1),
        FEBRUARY(2),
        MARCH(3),
        APRIL(4),
        MAY(5),
        JUNE(6),
        JULY(7),
        AUGUST(8),
        SEPTEMBER(9),
        OCTOBER(10),
        NOVEMBER(11),
        DECEMBER(12);

        public final int monthNumber;

        private Months(int monthNumber) {
            this.monthNumber = monthNumber;
        }

        public static Months toMonth( int monthNumber ) {
            for (Months m : values())
                if (m.monthNumber == monthNumber)
                    return m;
            return null;
        }
    }
}
