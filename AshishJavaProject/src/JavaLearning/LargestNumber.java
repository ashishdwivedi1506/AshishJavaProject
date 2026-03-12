package JavaLearning;

import java.util.Scanner;

public class LargestNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = scanner.nextInt();

        int largestDigit = findLargestDigit(number);
        System.out.println("Largest digit: " + largestDigit);
        scanner.close();
    }

    public static int findLargestDigit(int number) {
        int largest = 0;
        number = Math.abs(number); // handle negative numbers

        while (number != 0) {
            int digit = number % 10;
adsf
            if (digit > largest) {
                largest = digit;
            }

            number /= 10;
        }

        return largest;
    }
}