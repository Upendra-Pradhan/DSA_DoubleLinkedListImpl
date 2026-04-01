package com.jspider.DoublyLinkedList;

public class DoublyLinkedList {
	DoubleNode head;
	DoubleNode tail;
	int size;
	
	public DoubleNode createDLL(int nodevalue) {
		DoubleNode node=new DoubleNode();
		node.value=nodevalue;
		
		node.next=null;
		node.prev=null;
		
		head=node;
		tail=node;
		size=1;
		return head;
	}
	
	public void insert(int nodevalue, int location) {
		DoubleNode node = new DoubleNode();
		node.value=nodevalue;
		
		if(head==null) {
			createDLL(nodevalue);
			return;
		}
		
		if(location==0) {
			
		  node.prev=null;            //newNode.next=head
		  node.next=head;           //head.prev=newNode
		  head.prev=node;          //head=newNode
		  head=node;
		  size++;
			
		}
		else if(location>=size) {
			node.next=null;
			node.prev=tail;
			tail.next=node;
			tail=node;
			size++;
		}
		else {

	        DoubleNode tempNode = head;

	        for (int i = 0; i < location - 1; i++) {
	            tempNode = tempNode.next;
	            
	        }

	        tempNode.next = tempNode.next.next;
	        tempNode.next.prev = tempNode;
	        size--;
	    }
	}
	
	public void traverse() {
		DoubleNode tempNode=head;
		
		while(tempNode != null) {
			System.out.print(tempNode.value+" ");
			tempNode=tempNode.next;
		}
		System.out.println();
	}
	
	public void delete() {
		head=null;
		tail=null;
		System.out.println("Delete the DoubleLinkedList");
	}
	
	public void delete(int location) {
		if(head==null) {
			System.out.println("The DLL Does't Exist");
			return;
		}
		if(location==0) {
			
			if(size==1) {
				head=null;
				tail=null;
				size--;
			}
			else {
				head=head.next;
				head.prev=null;
				size--;
				
			}
			
		}
		else if(location>=size-1) {
			if(size==1) {
				head=null;
				tail=null;
				size--;
			}
			else {
				tail=tail.prev;
				tail.next=null;
				
			}
			size--;
		}
		else {
			DoubleNode tempNode=head;
			for(int i=0; i<location-1; i++) {
				tempNode=tempNode.next;
			}
			tempNode.next=tempNode.next.next;
			tempNode.next.prev=tempNode;
			size--;
			
		}
	}

}
