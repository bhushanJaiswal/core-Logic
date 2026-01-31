package com.uvaraj;

import java.util.ArrayList;

public class TodoMethod extends AbstractTodo{

	ArrayList<String> taskList;
       TodoMethod(ArrayList<String> taskList){
	 this.taskList=taskList;
     }
	
	public void addTask(String taskDesc) {
		
		if(taskDesc.isEmpty()) {
	       System.out.println("Task description cannot be empty.");
		}else {
			taskList.add(taskDesc);
			
			 System.out.println("Task added = "+taskDesc);
		}
	}
	
	 public void addTask(String taskDesc,String viewList) {
		 
		 if(taskDesc.isEmpty()) {
		       System.out.println("Task description cannot be empty.");
		     
			}else {
				taskList.add(taskDesc);
				 System.out.println("Task added = "+taskDesc);
				 if(viewList.equalsIgnoreCase("yes")) {
					 viewAllTasks();
					 }
			  	}	 
	 }
	
	public void viewTaskById(int taskIdForView) {
		
		 if(taskList.isEmpty()) {
	    	   System.out.println("No tasks to display");
			 }else {
				 
				 int index=taskIdForView-1;				 
		      if(index>=0 && index<taskList.size()) {
		    	  System.out.println("Displaying available record");
			    System.out.println((index+1)+"."+taskList.get(index));
		     }else {
			System.out.println("No record available for given Id  = "+taskIdForView);
		    }
			 }
		}
	
	   public void viewAllTasks() {
		 
	       if(taskList.isEmpty()) {
	    	   System.out.println("No tasks to display");
			 }else {
				  System.out.println("Tasks to display");
		           for (int i = 0; i < taskList.size(); i++) {
			     System.out.println((i+1)+"."+taskList.get(i));
		       }
			 }
		   
		
		}
	
	
	
	public void removeTask(int idForRemoveTask) {
		
		
		 if(taskList.isEmpty()) {
	    	   System.out.println("No tasks to available to remove");
			 }else {
		        	 viewAllTasks();
		        	 
						int index=idForRemoveTask-1;
						if(index>=0 && index<taskList.size()) {
							String removedTask=taskList.remove(index);
							System.out.println("Task is Removed"+" \n"+removedTask);
						}else {
							System.out.println("No record available for given Id  = "+idForRemoveTask);
						}			
		}
		}
	
}
