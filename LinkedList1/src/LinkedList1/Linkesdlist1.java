package LinkedList1;

public class Linkesdlist1 {
	static class node{
		int data;
		node next;
		
		node(int d){
			this.data = d;
			this.next = null;
		}
	}
	
	static node addAtHead(node head,int val) {
		node newNode = new node(val);
		if(head == null) {
			return newNode;
		}
		newNode.next=head;
		head = newNode;
		return head;
	}
	
	static node addAttail(node head,int val) {
		node newNode = new node(val);
		if(head==null) {
			return newNode;
		}
		node temp = head;
		while(temp.next!=null) {
			temp=temp.next; 
		}
		temp.next=newNode;
		return head;
	}
	static node addAtPos(node head,int val,int pos) {
		node newNode = new node(val);
		if (pos==1) {
			return addAtHead(head, val);
		}
		node temp = head;
		for (int i=1;i<=pos-2;i++) {
			temp =temp.next;
			
		}
		newNode.next = temp.next;
		temp.next = newNode;
		return head;
	}
	static node delAtHead(node head) {
		if(head == null) {
			return null;
		}
		head=head.next;
		return head;
		
	}
	static node delAtTail(node head) {
		if(head == null){
		return null;
		}
		node temp=head;
		while(temp.next.next!=null) {
			temp = temp.next;
		}
		temp.next = null;
		return head;
	}
	static node delAtPos(node head,int pos) {
		if(pos==1) {
			return null;
		}
		node temp = head;
		for(int i=1;i<=pos-2;i++) {
			temp = temp.next;
		}
		if(temp.next!=null)
		temp.next= temp.next.next;
		return head;
	}
	static node delWithData(node head, int key) {
		if(head==null || head.next ==null && head.data!=key) {
			return head;
		}
		if(head.data==key) {
			return head.next;
		}
		node temp=head;
		while(temp.next!=null && temp.next.data!=key) {
			temp=temp.next;
		}
		if(temp.next!=null) {
			temp.next=temp.next.next;
		}
		return head;
		
	}
	static node updateAtHead(node head,int pos,int val) {
		if(pos==1) {
			head.data=val;
		}
		node temp=head;
		for(int i=0;i<pos-2;i++) {
			temp=temp.next;
		}
		temp.next.data= val;
		return head;
	}
	static void printlist(node head) {
		if(head==null) {
		return;
		}
		node temp=head;
		while(temp!=null) {
			System.out.print(temp.data+",");
			temp=temp.next;
		}
	}
	static node findMiddle(node head) {
		if(head==null){
			return null;
		}
		node turtle=head;
	    node rabbit=head;
	    while(rabbit.next.next!=null && turtle.next!=null) {
	    	turtle=turtle.next;
	    	rabbit=rabbit.next.next;
	    }
	    return(turtle);
	}
	static boolean detect_cycle(node head) {
		if(head==null) {
			return false;
		}
		node turtle=head;
	    node rabbit=head;
	    while(turtle.next!=null && rabbit.next.next!=null) {
	    	turtle=turtle.next;
	    	rabbit=rabbit.next.next;
	    	if(turtle==rabbit) {
		    	return true;
		    }
	    }
	    return false;
		
	}
	static node start_cycle(node head) {
		if(head==null) {
			return null;
		}
		node turtle=head;
	    node rabbit=head;
	    while(turtle.next!=null && rabbit.next.next!=null) {
	    	turtle=turtle.next;
	    	rabbit=rabbit.next.next;
	    	if(turtle==rabbit) {
		    	turtle = head;
		    	while(turtle!=rabbit) {
		    		turtle=turtle.next;
		    		rabbit=rabbit.next;
		    	}
		    	return turtle;
		    }
	    }
	    return head;
	 
		
	}

	

	public static void main(String[] args) {
		node head1 = new node (10);
		head1.next = new node(20);
		head1.next.next=new node(30);
		head1.next.next.next=new node(40);
		head1.next.next.next.next=head1.next.next;
		System.out.println(detect_cycle(head1));
		node st = start_cycle(head1);
		System.out.println(start_cycle(st).data);
		
//		node head = addAtHead(null,10);
//		head = addAttail(head,20);
//		head = addAttail(head,30);
//		head = addAttail(head,40);
//		head = addAttail(head,50);
//		head = delAtHead(head);
//		head = delAtPos(head,2);
//		
//		printlist(head);
//		head=addAtPos(head,11,3);
//		System.out.println();
//		printlist(head);
//		node middle = findMiddle(head);
//		System.out.println("middle element"+middle.data);
		
		
		// TODO Auto-generated method stub

	}

}
