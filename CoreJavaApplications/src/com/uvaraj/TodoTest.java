package com.uvaraj;

import java.util.ArrayList;

public class TodoTest {

	ArrayList<String> taskList=new ArrayList<String> ();
	AbstractTodo tm=new TodoMethod(taskList);
	public static void main(String[] args) {
		TodoTest todo=new TodoTest();
		TOdoApp.todoApplication(todo.taskList,todo.tm);
	}
}
