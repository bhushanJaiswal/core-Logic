package com.bhushan;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CalApp {

	public static  void calculator() {
	
	Scanner sc=new Scanner(System.in);
	boolean continueCalculating = true;
	
	
    while(continueCalculating) {
    	System.out.println("Simple Java Console Calculator");
        System.out.println("Select an operation:");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.println("5. Exit");
        
        try {
        
        System.out.println("Enter choice bet 1-5");
        int choice=sc.nextInt();
        
        if(choice==5) {
        	continueCalculating=false;
        	System.out.println("Exiting calculator");
        	break;
        }
         
        System.out.println("Enter first number");
        double num1=sc.nextDouble();
        
        System.out.println("Enter second number");
        double num2=sc.nextDouble();
        
        double result=0;
        boolean valiadOperation=true;
        String operation="";
        
        switch(choice) {
        
        	case 1:
        		result=CalMethods.add(num1, num2);
        		operation="addition";
        		break;
        		
        	case 2:
        		result=CalMethods.subtract(num1, num2);
        		operation="subtraction";
        		break;
        		
        	case 3:
        		result=CalMethods.multiply(num1, num2);
        		operation="multiplicationtion";
        		break;
        		
        	case 4:
        		
        		if(num2==0) {
        			System.out.println("Divide by zero is not allowed");
        			valiadOperation=false;
        			
        		}else {
        		result=CalMethods.divide(num1, num2);
        		}
        		operation="division";
        		break;
        		
        	default:
        		System.out.println("Invalid input");
        		valiadOperation=false;
        		break;
        }
        
        if(valiadOperation==true) {
        	
        
        	System.out.println("result of "+operation+"\nresult = "+result);
        }
        
        
        }catch(InputMismatchException e) {
        	System.out.println("Invalid input "+e.getMessage());
        	sc.next();
        }catch (ArithmeticException e) {
        	System.out.println("Divide by zero is not supported"+e.getMessage());
		}catch(Exception e) {
        	System.out.println("General Exception"+e.getMessage());
		}
        		
        }

    }
	
	}

