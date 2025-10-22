package org.example;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;



public class Main {



    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        //Q1
//        operationsTable(input);

        //Q2
//        int num = 0;
//            try {
//                num = readIntInRange(1, 100, "Input a number: ");
//                multTable(num);
//            } catch (ArithmeticException e) {
//                System.out.println(e.getMessage());
//            }

        //Q3
//        while (true) {
//            try {
//                circleAreaAndPerimeter(readDoubleNumber("Please enter radius: "));
//                break;
//            } catch (ArithmeticException e) {
//                System.out.println(e.getMessage());
//            } catch (Exception e) {
//                System.out.println(e.getMessage());
//            }
//        }


        //Q4
//        int countOfNumbers = 0;
//        double avgSum = 0;
//        while (true) {
//            try {
//                countOfNumbers = readIntNumber("Enter the count of numbers: ");
//                if (countOfNumbers <= 0)
//                    throw new ArithmeticException("The count must be more than 0.");
//                break;
//            } catch (ArithmeticException e) {
//                System.out.println(e.getMessage());
//            }
//        }
//
//        for(int i = 0; i < countOfNumbers; i++)
//            avgSum += readIntNumber("Enter an integer: ");
//
//        avgSum = (avgSum/countOfNumbers);
//        System.out.println("The average is: "+ avgSum);

        //Q5
//        int number1 = readIntNumber("Input the first number: ");
//        int number2 = readIntNumber("Input the second number: ");
//        int number3 = readIntNumber("Input the third number: ");
//        int twoNumSum = number1 + number2;
//        boolean sumCompair = (twoNumSum == number3);
//        System.out.println("The result is: "+ sumCompair);

        //Q6
//        String word = readString("Enter a word: ");
//        System.out.print("Reverse word: ");
//        for (int i = word.length()-1; i >= 0; i--) {
//            System.out.print(word.charAt(i));
//        }

        //Q7
//        int testNum = readIntNumber("Enter a number: ");
//        if (testNum % 2 == 0)
//            System.out.println("The number is Even");
//        else
//            System.out.println("The number is Odd");

        //Q8
//        double centigrade = readDoubleNumber("Enter temperature in Centigrade: ");
//        double fahrenheit = ((centigrade * (9.0/5.0)) + 32);
//        System.out.println("Temperature in Fahrenheit is: "+ fahrenheit);

        //Q9
//        String testString = readString("Input a String: ");
//        int stringIndex = readIntNumber("Input a number: ");
//        System.out.println(testString.charAt(stringIndex));

        //Q10
//        while (true) {
//            try {
//                double width = readDoubleNumber("Enter Width = ");
//                double height = readDoubleNumber("Enter Height = ");
//                rectangleAreaAndPerimeter(width, height);
//                break;
//            } catch (ArithmeticException e) {
//                System.out.println(e.getMessage());
//            }
//        }


        //Q11
//        int num1 = readIntNumber("Input First integer: ");
//        int num2 = readIntNumber("Input Second integer: ");
//        validComparisons(num1, num2);


        //Q12
//        int inputInSeconds = readIntInRange(0, 99999999,"Input Seconds: ");
//        secondsToFullTime(inputInSeconds);


        //Q13
//        int num1 = readIntNumber("Input first number: ");
//        int num2 = readIntNumber("Input second number: ");
//        int num = readIntNumber("Input third number: ");
//        int num4 = readIntNumber("Input fourth number: ");
//        if(num1 == num2 && num1 == num && num1 == num4)
//            System.out.println("Numbers are equal!!");
//        else
//            System.out.println("Numbers are not equal!!");

        //Q14
//        posOrNegOrZero(readIntNumber("Input a number: "));


        //Q15
//        countOfSigns(input);

        //Q16
//        int num = readIntNumber("Input a number: ");
//        printReversedNumber(num);

        //Q17
//        findBiggestAndSmallest();

        //Q18
//        countNumberOfA();

    }

    public static void countNumberOfA() {
        String string = readString("Input a String: ");
        int aCount = 0;
        for(int i = 0; i < string.length(); i++){
            if(string.toLowerCase().charAt(i) == 'a'){
                aCount++;
            }
        }
        System.out.println("Number of a's: "+aCount);
    }

    public static void findBiggestAndSmallest() {
        int num = readIntNumber("Input a number or enter 0 to exit: ");
        if (num == 0) {
            System.out.println("Exiting the program....");
            return;
        }

        int biggest = num, smallest = num;

        while(true) {
            num = readIntNumber("Input a number or enter 0 to exit: ");
            if (num == 0)
                break;
            else if (num < smallest)
                smallest = num;
            else if (num > biggest)
                biggest = num;

        }
        System.out.println("The large number: "+ biggest);
        System.out.println("The small number: "+ smallest);
    }

    public static void printReversedNumber(int num) {
        while(num != 0){
            System.out.print(num%10);
            num = num / 10;
        }
    }

    public static void countOfSigns(Scanner input) {
        int positiveCount = 0, negativeCount = 0, zeroCount = 0;
        while(true) {
            int num = readIntNumber("Input a number: ");
            if (num == -1)
                break;
            else if (num > 0)
                positiveCount++;
            else if (num < 0)
                negativeCount++;
            else
                zeroCount++;
        }
        System.out.println(positiveCount+" Positives");
        System.out.println(zeroCount+" Zeros");
        System.out.println(negativeCount+" Negatives");
    }

    public static void posOrNegOrZero(int num) {
        if(num > 0)
            System.out.println("Number is Positive");
        else if(num < 0)
            System.out.println("Number is Negative");
        else
            System.out.println("Number is zero");
    }

    public static void secondsToFullTime(int inputInSeconds) {
        int hours =  inputInSeconds / 3600;
        inputInSeconds = inputInSeconds % 3600;
        int minutes =  inputInSeconds / 60;
        inputInSeconds = inputInSeconds % 60;
        System.out.println(hours+":"+minutes+":"+inputInSeconds);
    }

    public static void validComparisons(int num1, int num2) {
        if(num1 == num2)
            System.out.println(num1+" == "+num2);
        if(num1 != num2)
            System.out.println(num1+" != "+num2);
        if(num1 > num2)
            System.out.println(num1+" > "+num2);
        if(num1 >= num2)
            System.out.println(num1+" >= "+num2);
        if(num1 < num2)
            System.out.println(num1+" < "+num2);
        if(num1 <= num2)
            System.out.println(num1+" <= "+num2);
    }

    public static void rectangleAreaAndPerimeter(double width, double height) throws ArithmeticException {

        if(height == 0 || width == 0)
            throw new ArithmeticException("Height and Width can't be 0");
        double area = width * height;
        double perimeter  = 2 * (width + height);
        System.out.println("Area is "+ width +" * "+ height +" = "+ area);
        System.out.println("Perimeter is 2*("+width+" + "+height+")  = "+ perimeter);
    }

    public static void circleAreaAndPerimeter(double radius) throws ArithmeticException {
        if (radius <= 0)
            throw new ArithmeticException("Radius can't be negative or zero, try again");
        double area = (Math.PI * (radius*radius));
        double perimeter  = (2 * Math.PI * radius);
        System.out.println("Perimeter is = "+ perimeter);
        System.out.println("Area is = "+ area);
    }

    public static void multTable(int num) {
        for(int i = 1; i <= 10; i++){
            System.out.println(num +" x "+ i +" = "+(num *i));
        }
    }

    public static void operationsTable(Scanner input) {

        int num1 = 0;
        int num2 = 0;

            try {
                num1 = readIntInRange(1,1000,"Enter first number: ");
                num2 = readIntInRange(1,1000,"Enter second number: ");;
            } catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            }

            int sum = num1 + num2;
            int sub = num1 - num2;
            int multi = num1 * num2;
            int division = num1 / num2;
            int mod = num1 % num2;

            System.out.println(num1 + " + " + num2 + " = " + sum);
            System.out.println(num1 + " - " + num2 + " = " + sub);
            System.out.println(num1 + " x " + num2 + " = " + multi);
            System.out.println(num1 + " / " + num2 + " = " + division);
            System.out.println(num1 + " mod " + num2 + " = " + mod);

    }

    public static int readIntNumber(String message){
        Scanner input = new Scanner(System.in);

        boolean valid = false;
        int number = 0;
        do {
            try {
                System.out.print(message);
                number = input.nextInt();
                valid = true;
            } catch (InputMismatchException e) {
                System.out.println("Not a number, try again.");
                input.next();
            }
        } while (!valid);

        return number;
    }

    public static int readIntInRange(int from, int to, String message) throws ArithmeticException{
        Scanner input = new Scanner(System.in);

        if(from > to)
            throw new ArithmeticException("Invalid Range");

        boolean valid = false;
        int number = 0;
        do {
            try {
                System.out.print(message);
                number = input.nextInt();
                if(number < from || number > to)
                    throw new ArithmeticException("Number is not in range ("+from+"-"+to+"), try again.");
                valid = true;
            }
            catch (InputMismatchException e) {
                System.out.println("Not a number, try again.");
                input.next();
            }
            catch (ArithmeticException e){
                System.out.println(e.getMessage());
            }
        } while (!valid);

        return number;
    }

    public static double readDoubleNumber(String message){
        Scanner input = new Scanner(System.in);

        boolean valid = false;
        double number = 0;
        do {
            try {
                System.out.print(message);
                number = input.nextDouble();
                valid = true;
            } catch (InputMismatchException e) {
                System.out.println("Not a number, try again.");
                input.next();
            }
        } while (!valid);

        return number;
    }

    public static String readString(String message) {

        Scanner input = new Scanner(System.in);

        boolean valid = false;
        String string = "";
        do {
            try {
                System.out.print(message);
                string = input.nextLine();
                if (string.isBlank())
                    throw new IOException("The string is empty");
                valid = true;
            } catch (IOException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } while (!valid);

        return string;
    }


}