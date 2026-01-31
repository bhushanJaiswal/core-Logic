package com.lib;

public class Test2 {
	public static void main(String[] args) {
		
		
		
	String str="Bhushan Jaiswal hi am bad";
	
		String[] word=str.split(" ");
		
		for (int i = 0; i < word.length; i++) {
			
				String s1=word[i].trim().substring(0, 1).toUpperCase()+word[i].trim().substring(1, word[i].length()).toLowerCase();
				
				System.out.print(s1+" ");
			
		}
		
	}
	
	
}
//bhu //hus// ush// sha //han //an