package codingChallange.com;

class BookMyShow{
	int total_tickets = 20;
	
	synchronized void bookYourMovieTickets(int tickets, String name) {
		if(tickets <= total_tickets) {
			System.out.println("Congratulations!!Your "+ tickets +" tickets has been booked mr/mr : "+ name) ;
			total_tickets = total_tickets - tickets;
			System.out.println("Available Tickets " + total_tickets);
		}
		else {
			System.err.println("Sold Out/ House Full");
			System.err.println("Available Tickets " + total_tickets);
		}
	}
	
}

class Customer extends Thread{
	String customerName;
	int tickets;
	BookMyShow bms;
	
	public Customer(String customerName, int tickets, BookMyShow bms) {
		this.customerName = customerName;
		this.tickets = tickets;
		this.bms = bms;
	}
	
	public void run() {
		bms.bookYourMovieTickets(tickets, customerName);
	}
}

public class BookMyShowDemo {
    static BookMyShow bms = new BookMyShow();
     public static void main(String[] args) {
    	 System.out.println("Welcome to Gautam Theatre!! ");
    	 
     Customer c1 = new Customer("Jagannath", 6, bms);
     c1.start();
     
     Customer c2 = new Customer("Mani", 6, bms);
     c2.start();
     
     Customer c3 = new Customer("Sanker", 6, bms);
     c3.start();
     
     Customer c4 = new Customer("Gopi", 6, bms);
     c4.start();
     
	}

}

