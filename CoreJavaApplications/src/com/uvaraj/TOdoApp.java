package com.uvaraj;
import java.util.ArrayList;
import java.util.Scanner;

public class TOdoApp {

	public static void todoApplication(ArrayList<String> taskList,AbstractTodo tm) {
		Scanner sc=new Scanner(System.in);
		boolean running=true;
		int choice;
		while(running) {
			
			showMenu();
			try {
            System.out.print("Enter your choice: ");
             choice = Integer.parseInt(sc.nextLine());
			
             if(choice==6) {
            	 running=false;
            	 System.out.println("Exiting application. Goodbye!");
                 break;
             }
            
           
             String taskDesc ="";
            
           switch(choice) {
                
           case 1:
        	   System.out.println("Add task Description");
        	   taskDesc=sc.nextLine().trim();
        	   tm.addTask(taskDesc);
        	   
                 break;
                 
           case 2:
        	   System.out.println("Add task Description");
        	   taskDesc = sc.nextLine().trim();
        	   System.out.println("Do u want to view taskList");
        	      String viewList = sc.nextLine().trim();
        	     tm.addTask(taskDesc,viewList);
        	  
                 break;   
            
           case 3:
        	   System.out.println("View Task By Id"+"\nEnter task id");
        	   int taskIdForView=Integer.parseInt(sc.nextLine());
        	   tm.viewTaskById(taskIdForView);
        	
                 break;
                 
           case 4:
        	   System.out.println("View All Tasks");
        	    tm.viewAllTasks();
        	  
                 break;   
                 
           case 5:
        	   System.out.println("Remove Task by Id and view Tasks"+"\nEnter task id");
        	   int idForRemoveTask=Integer.parseInt(sc.nextLine());
        	     tm.removeTask(idForRemoveTask);
        	 
                 break;
                 
           default:
               System.out.println("Invalid choice. Please enter a number between 1 and 6.");
             
                
               }
			}catch (NumberFormatException e) {
	            System.out.println("Invalid input. Please enter a valid task number.");
	        }catch(Exception e) {
	        	System.out.println("General Exception"+e.getMessage());
			}
		}	
	}
	public static void showMenu() {
		System.out.println("\nTo-Do List Menu:");
        System.out.println("1. Add Task");
        System.out.println("2. Add Task and view Tasks");
        System.out.println("3. View single Task");
        System.out.println("4. View All Tasks");
        System.out.println("5. Remove Task");
        System.out.println("6. Exit");
	}
	
	
}
