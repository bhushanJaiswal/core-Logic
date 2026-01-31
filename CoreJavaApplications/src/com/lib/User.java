package com.lib;

import java.util.ArrayList;
import java.util.List;

public class User {

	private String name;
	private String userId;
	private List<String> borrowedBooks;
	public User(String name, String userId) {
		super();
		this.name = name;
		this.userId = userId;
		this.borrowedBooks = new ArrayList<>();
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public List<String> getBorrowedBooks() {
		return borrowedBooks;
	}

	
	
	 public void borrowBook(String isbn) {
		 borrowedBooks.add(isbn);
	 }
	 
	 public void returnBook(String isbn) {
		 borrowedBooks.remove(isbn);
	 }
	
	 @Override
	    public String toString() {
	        return "User ID: " + userId + ", Name: " + name + ", Borrowed Books Count: " + borrowedBooks.size();
	    }
	
	
}
