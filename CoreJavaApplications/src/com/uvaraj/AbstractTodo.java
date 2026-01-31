package com.uvaraj;


public abstract class AbstractTodo {

	 public abstract void addTask(String taskDesc);
	 
	 public abstract void addTask(String taskDesc,String viewList);
	 
	 public abstract void viewTaskById(int taskId);
		
	 public abstract void viewAllTasks();
	
	 public abstract void removeTask(int idForRemoveTask);
}
