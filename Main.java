package com.jspider.DoublyLinkedList;

public class Main {
	public static void main(String[] args) {
	    DoublyLinkedList dl=new DoublyLinkedList();

		dl.createDLL(10);
		
		dl.insert(100,1);
		dl.insert(200, 2);
		dl.insert(300,3);
		System.out.println("Insert Completed");
		dl.traverse();
		
		dl.delete(1);
		System.out.println("After Deleting Second Node: ");
		dl.traverse();
		
		dl.delete(10);
		System.out.println("After Deleting Last Node: ");
		dl.traverse();
		
		dl.delete(2);
		System.out.println("After Deleting Middle Node: ");
		dl.traverse();

	}

}
