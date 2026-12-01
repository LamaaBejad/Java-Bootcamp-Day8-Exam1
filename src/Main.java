import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
//1. Write a Java program that accept three numbers from the user and print
//the largest number
        System.out.println("Enter first number");
        Scanner input = new Scanner(System.in);
        int num1 = input.nextInt();
        System.out.println("Enter second number");
        int num2 = input.nextInt();
        System.out.println("Enter third number");
        int num3 = input.nextInt();

        if (num1 >= num2 && num1 >= num3) {
            System.out.println("the largest number is : " + num1);
        } else if (num2 >= num1 && num2 >= num3) {
            System.out.println("the largest number is : " + num2);
        } else {
            System.out.println("the largest number is : " + num3);
        }

        //2. Write a Java program that accept a String and a number from the user,
        //then print the character at the given index( the number)
        System.out.println("Enter string :");
        input.nextLine();
        String word = input.nextLine();

        System.out.println("Enter number :");
        int index = input.nextInt();

        System.out.println(word.charAt(index));


        //3. Write a Java program that allows the user to enter numbers repeatedly
        //until they choose to stop, then displays the total sum of all entered2
        //numbers.
        int sum = 0;
        System.out.println("enter numbers , -1 to stop");
        int num = input.nextInt();
        while (num != -1) {
            sum += num;
            System.out.println("enter numbers , -1 to stop");
            num = input.nextInt();
        }
        System.out.println("sum =" + num);

//4. Write a Java program to determine whether each number in a given
//array is positive or negative.
//
//Original Array:
//
//[10,-21, 30, 31, -25]
        int[] numbers1 = {10, -21, 30, 31, -25};
        for (int i = 0; i > numbers1.length; i++) {
            if (numbers1[i] > 0) {
                int array1 = 0;
                System.out.println(array1 + "is a positive number");
                int array2 = 0;
                if (0 < numbers1[i]) {
                    System.out.println(array2 + "is a positive number");

                }
            }


//5. Write a Java program to find the shortest word in a given array of strings
//
//Original Array:
//
//["Tuwaiq", "Bootcamp", "Student","JAVA"]

            String[] array = {"Tuwaiq", "Bootcamp", "Student", "JAVA"};
            String word1 = "";
            for (i = 1; i < word1.length(); i++) ;
            String shortest = word1;
            System.out.println("shortest word is :" + shortest);
        }
    }
}