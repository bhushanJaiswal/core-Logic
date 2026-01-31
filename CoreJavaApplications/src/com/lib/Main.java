package com.lib;

import java.util.Scanner;

public class Main {


	public static void libraryManagementSystem() {
		
		
		Scanner sc= new Scanner(System.in);
		int choice;
		boolean contineuOperation=true;
		LibraryManager lm=new LibraryManager();
		
		
		while(contineuOperation) {
			showMenu();
			
			try {
			System.out.println("Enter your choice between 1-7");
			choice=Integer.parseInt(sc.nextLine());
			
			if(choice==7) {
				contineuOperation=false;
				System.out.println("Exiting application Good Bye");
				break;
			}
			
			
			
			
			
			
			switch(choice) {
			
			case 1:
	        	   System.out.println("Add Book");
	        	   System.out.println("Enter Book Details");
	        	   System.out.println("Enter Book title");
	        	   String bookTitle=sc.nextLine();
	        	   System.out.println("Enter name of author");
	        	   String authorName=sc.nextLine();
	        	   System.out.println("Enter book isbn");
	        	   String bookIsbn1=sc.nextLine();
	        	   
	        	   Book book=new Book(bookTitle,authorName,bookIsbn1);
	        	   lm.addBook(book);
	        	   
	                 break;
	                 
	           case 2:
	        	   System.out.println("Register User");
	        	   System.out.println("Enter User Details");
	        	   System.out.println("Enter User name");
	        	   String userName=sc.nextLine();
	        	   System.out.println("Enter User Id");
	        	   String userId1=sc.nextLine();
	        	   
	        	   User user=new User(userName,userId1);
	        	    lm.addUser(user);
	        	  
	                 break;   
	            
	           case 3:
	        	   System.out.println("Borrow book");
	        	   System.out.println("Enter book isbn");
	        	   String bookIsbn2=sc.nextLine();
	        	   System.out.println("Enter user id");
	        	   String userId2=sc.nextLine();
	        	   
	        	   lm.checkOutBook(bookIsbn2, userId2);
	        	
	                 break;
	                 
	           case 4:
	        	   System.out.println("Return book");
	        	   System.out.println("Enter book isbn");
	        	   String bookIsbn3=sc.nextLine();
	        	   System.out.println("Enter user id");
	        	   String userId3=sc.nextLine();
	        	   lm.returnBook(bookIsbn3, userId3);
	        	  
	                 break;   
	                 
	           case 5:
	        	   System.out.println("View List all available books in library");
	        	   lm.listAllBooks();
	        	 
	                 break;
	            
	           case 6:
	        	   System.out.println("View List all registered users in library");
	        	   lm.listAllUsers();
	        	 
	                 break;     
	                 
	                 
	           default:
	               System.out.println("Invalid choice. Please enter a number between 1 and 7.");
			     
			
			
			
			
			}
			
			
			}catch(NumberFormatException e) {
				System.out.println("NumberFormatException :- "+e.getMessage());
			}catch(Exception e) {
				System.out.println("Error :- "+e.getMessage());
			}
			
		}
		
		
		
		
		
	}
	
	static void showMenu(){
		System.out.println("------- Library Management System ---------");
		System.out.println("------- Select Option from Below Menu ---------");
		
		System.out.println("1. Add new Book to Library");
		System.out.println("2. Register new User in Library");
		System.out.println("3. Borrow book from Library");
		System.out.println("4. Return book in Library");
		System.out.println("5. Check available books in Library");
		System.out.println("6. Check registered in Library");
		System.out.println("7. Exit");
	}
	
	
	

	
}



