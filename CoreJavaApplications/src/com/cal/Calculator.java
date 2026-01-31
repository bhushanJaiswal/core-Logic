package com.cal;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculator {

	public static void calculatorApplication() {
	Scanner sc=new Scanner(System.in);
	boolean contineuOperation=true;
	int choice;
	while(contineuOperation) {
		
		System.out.println("Select option from given menu");
		System.out.println("1. Addition");
		System.out.println("2. Substarction");
		System.out.println("3. Multiplication");
		System.out.println("4. Division");
		System.out.println("5. Exit app");
		
		
		
		try {
		System.out.println("Enter your choice");
		choice=sc.nextInt();
		
		if(choice==5)
		{
			contineuOperation=false;
			System.out.println("Exiting application");
			break;
		}
		
		
		
		System.out.println("Enter First value");
		double num1=sc.nextDouble();
		
		System.out.println("Enter second value");
		double num2=sc.nextDouble();
		
		double result=0;
		boolean validOperation=true;
		
		
		switch(choice) {
		
		case 1:
			result=CalMethod.add(num1, num2);
		    break;
		
		case 2:
			result=CalMethod.sub(num1, num2);
		    break;
		    
		case 3:
			result=CalMethod.mul(num1, num2);
		    break;   
		  
		case 4:
			if(num2==0)
			{
				validOperation=false;
				throw new ArithmeticException("Divide by zero not possible");
				
			}else {
			result=CalMethod.div(num1, num2);
			}
		    break;   
	
		    default:
		    	System.out.println("Invalid input");
		        validOperation=false;
		    
		}
		
		if(validOperation) {
		System.out.println("result = "+result);
		}
		
		}catch(InputMismatchException e) {
			System.out.println("InputMismatchException");
			sc.next();
		}catch(ArithmeticException e) {
			System.out.println("ArithmeticException "+e.getMessage());
		}catch(Exception e) {
			System.out.println("Error "+e.getMessage());
		}
		
	}
	
	}
	
	
}
