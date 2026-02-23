
public class Creation {

	public static class Node{
		int data;
		Node next;
		public Node(int data) {
			this.data=data;
			this.next=null;
		}
	}
	public static Node head;
	public static Node tail;
	
	public static void printLL() {
		if(head==null) {
			System.out.println("Linkedlist is Empty");
			return;
		}
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.data+"->");
			temp=temp.next;
		}
		System.out.println("null");
		
	}
	
	public static void insertFirst(int x) {
		Node newNode=new Node(x);
		if(head==null) {
			head=tail=newNode;
			return;
		}
		newNode.next=head;
		head=newNode;
	}
	
	public static void insertLast(int x) {
		Node newNode=new Node(x);
		if(head==null) {
			head=tail=newNode;
			return;
		}
		tail.next=newNode;
		tail=newNode;
	}
	
	public static void deleteFirst() {
		if(head==null) {
			System.out.println("Empty LinkedList ");
		}
		head=head.next;
	}
	
	public static void main(String[] args) {
		Creation ll=new Creation();
		ll.insertFirst(4);
		ll.insertFirst(8);
		ll.insertLast(2);
		printLL();
		deleteFirst();
		printLL();

		
	}

}
