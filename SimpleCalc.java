package com.ka.controlstatement;

import java.util.Scanner;

public class SimpleCalc {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a first number to calculate :-");
		int num1 = sc.nextInt();
		System.out.println("Enter a second number to calculate :- ");
		int num2 = sc.nextInt();
		System.out.println("Enter Operator (+, -, *, /)");
		char op = sc.next().charAt(0);
		
		int result;
		
		switch (op) {
		case '+':
			result = num1 + num2;
			System.out.println("The sum is :- " + result);
			break;
		case '-':
			result = num1 - num2;
			System.out.println("The substraction is :- " + result);
			break;
		case '*':
			result = num1 * num2;
			System.out.println("The multiplication is :- " + result);
			break;
		case '/':
			
			if(num2 == 0) {
				System.out.println("Error : Invalid Division");
			}
			else {
				result = num1 / num2;
				System.out.println("The Division is :- " + result);
			}
			break;
		default:
			System.out.println("The input is wrong");
			break;
		}
		sc.close();
	}

}
