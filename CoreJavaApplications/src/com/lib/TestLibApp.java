package com.lib;

import java.util.Scanner;

public class TestLibApp {
	
	
	public static void main(String[] args) {
		
		 String str1="namam";
		 String str2="manan";
			 boolean flag=false;
			 
			  for (int i = 0; i < str1.length(); i++) {
				  int count1=0;
				  int count2=0;
				 
				for (int j = 0; j < str2.length(); j++) { 
					if(str1.charAt(i)==str1.charAt(j)) {
						count1++;//2
					}
					if(str1.charAt(i)==str2.charAt(j)) {
						count2++;//1
					}
				}
				if(count1==count2) {
					flag=true;
					continue;
				}else
				{
					flag=false;
					
				}
			
			}
		    if(flag)
		    {
		    	System.out.println("anagram");
		    }else {
		    	System.out.println("not anagram");
		    }
	}

}
//binding data + hiding data