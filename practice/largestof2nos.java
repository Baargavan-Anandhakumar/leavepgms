/*
1. Write a program to find the largest of two numbers. ?
2. Write a program to find the largest of three numbers. ?
3. Write a program to check whether a number is even or odd.? 
4. Write a program to check whether the input number is a neon number. ?
5. Write a program to display all prime numbers from 1 to N ?
6. Write a program to print the factorial of a number. ?
7. Write a program to check leap year. ?
8. Write a program to print the Fibonacci series up to n terms. ?
9. Write a program to reverse a number. ?
10. Write a program to check whether a number is palindrome or not. ?
11. Write a program to check whether a number is Armstrong or not. ?
12. Write a program to find the sum of digits of a number. ?
13. Write a program to swap two numbers without using a third variable.? 
14. Write a program to find the largest element in an array. ?
15. Write a program to sort an array in ascending order. ?
16. Write a program to search an element in an array (Linear Search).? 
17. Write a program to search an element in an array (Binary Search). ?
18. Write a program to calculate simple interest and compound interest.?
19. Write a program to count the number of vowels and consonants in a string.? 
20. Write a program to print multiplication table of a number. ? */

package practice;

import java.util.Scanner;

public class largestof2nos {
public static void main(String []args)
{
	Scanner sc=new Scanner(System.in);
	int x=sc.nextInt();
	int y=sc.nextInt();
	System.out.println(x<y?x:y);
}
}
