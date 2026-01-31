package com.lib;

import java.util.HashMap;

public class LibraryManager {

	    private HashMap<String, Book> booksByIsbn = new HashMap<>(); 
	   
	    private HashMap<String, User> usersById = new HashMap<>(); 
	
	
	    public void addBook(Book book) {
	    	if(booksByIsbn.containsKey(book.getIsbn())) {
	    		 System.out.println("Error: Book with this ISBN already exists.");
	    	}else {
	    		booksByIsbn.put(book.getIsbn(), book);
	    		System.out.println("Book added: " + book.getTitle());
	    	}
	    }
	    
	    public void addUser(User user) {
	    	if(usersById.containsKey(user.getUserId())) {
	    		 System.out.println("Error: User with this Id already exists.");
	    	}else {
	    		usersById.put(user.getUserId(), user);
	    		System.out.println("user added: " + user.getName());
	    	}
	    }
	    
	    
	  
	    
	    public void checkOutBook(String isbn,String userId) {
	    	
	    	Book book=booksByIsbn.get(isbn);
	    	User user=usersById.get(userId);
	    	
	    	if(book==null || user == null) {
	    		System.out.println("Error: Book or User not found.");
	            return;
	    	}
	    	
	    	if(book.isAvailable()) {
	    		book.setAvailable(false);
	    		user.borrowBook(isbn);
	    		System.out.println("Checkout successful : "+book.getTitle()+" issued to : "+user.getName());
	    		
	    	}else {
	    		System.out.println("Error: The book is currently unavailable.");
	    	}	
	    	
	    }
	    
      public void returnBook(String isbn,String userId) {
	    	
	    	Book book=booksByIsbn.get(isbn);
	    	User user=usersById.get(userId);
	    	
	    	if(book==null || user == null) {
	    		System.out.println("Error: Book or User not found.");
	            return;
	    	}
	    	
	    	if(!book.isAvailable() && user.getBorrowedBooks().contains(isbn)) {
	    		book.setAvailable(true);
	    		user.returnBook(isbn);
	    		System.out.println("Return successful : "+book.getTitle()+" returned by : "+user.getName());
	    		
	    	}else {
	    		System.out.println("Error: Cannot return this book .");
	    	}	
	    	
	    }
	    
	    
	    public void listAllBooks() {
	    	  System.out.println("\n--- Library Books ---");
	    	if(booksByIsbn.isEmpty()) {
	    		System.out.println("No books in the library");
	    	}
	    		for (Book book : booksByIsbn.values()) {
					System.out.println(book);
				}
	    	
	    }
	    
	    
	    public void listAllUsers() {
	    	  System.out.println("\n--- Library Members ---");
	    	if(usersById.isEmpty()) {
	    		System.out.println("No user registered");
	    	}
	    		for (User user : usersById.values()) {
					System.out.println(user);
				
	    	}
	    }
	    
	    
	    
	    
}
