package com.pluralsight;

public class MathApp {
    public static void main(String[] args) {
        long bobsalary = 5000;
        long garysalary = 8500;
        long hightestsalary = Math.max(bobsalary,garysalary);
        System.out.println("Highest Salary is : " + hightestsalary);

        long carprice = 22995;
        long truckprice = 101995;
        long lowestprice = Math.min (carprice,truckprice);
        System.out.println ("lowest price of our dealership is: " + lowestprice);

        double radius = 7.25;
        double area = Math.PI * Math.pow(radius, 2 );
        System.out.println("The Area is:"+ area);

        double x1 = 5;
        double x2 = 85;
        double y1 = 10;
        double y2 = 50;
        double distance = Math.sqrt(Math.pow( x2 - x1 ,2 )) + (Math.pow(y2 - y1 ,2 ));
        System.out.println("The distance between the points is :" + distance);

        double absolutevalue = - 3.8;
        double positivevalue = Math.abs(absolutevalue);
        System.out.println("the positive absolute value is "+ positivevalue);

        double numberone = 0;
        double numbertwo = 1;
        double rand = Math.random();
        System.out.println("the random number is :"+ rand);

  //Stuck on the last question did the rest math ex














    }
}


