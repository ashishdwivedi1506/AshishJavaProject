package calci;

import java.util.Scanner;
public class StringComparison {
	
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.println("Enter first string:");
	        String str1 = scanner.nextLine();

	        System.out.println("Enter second string:");
	        String str2 = scanner.nextLine();

	        if (str1.equals(str2)) {
	            System.out.println("Strings are same");
	        } else {
	            System.out.println("Strings are not same");
	        }

	        scanner.close();
	    }
	}

