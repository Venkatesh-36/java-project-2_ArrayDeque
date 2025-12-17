package Project;
import java.util.Iterator;
public class TicketCounter {
	MyArrayDeque<Customer> customers = new MyArrayDeque<>();
	MyArrayDeque<Ticket> bookedTicket = new MyArrayDeque<>();
	MyArrayDeque<Ticket> cancelTicket = new MyArrayDeque<>();
	int totalSeats;
	int availableSeats;
	TicketCounter(int totalSeats){
		this.totalSeats = totalSeats;
		availableSeats = totalSeats;
	}
	public int getTotalSeats() {
		return totalSeats;
	}
	public int getavailableSeats() {
		return availableSeats;
	}
	public void addCustomer(String name,int seat,String type){
		Customer c = new Customer(name,seat,type);
		customers.addLast(c);
		processNext();
	}
	public void cancelTicket(String id) {
		if(bookedTicket.size() > 0) {
			Iterator <Ticket> it = bookedTicket.iterator();
			while(it.hasNext()) {
				Ticket c = it.next();
				if((c.ticketId).equals(id)) {
					availableSeats += c.getNumSeats();
					cancelTicket.addFirst(c);
					bookedTicket.removeLastOccurance(c);
					processNext();
					return;
				}
			}
		}
		else {
			System.out.println("No data");
		}
	}
	public String processNext() {
		if(customers.isEmpty()) {
			return "No data here";
		}
		MyArrayDeque <Customer> remain = new MyArrayDeque<>();
		while(!customers.isEmpty()) {
		   Customer c = customers.poll();
		   if(availableSeats >= c.getSeat()) {
				Ticket t = new Ticket(c);
				bookedTicket.addFirst(t);
				availableSeats -= c.getSeat();
		    }
		    else {
				remain.addLast(c);
			}
		}
		customers.addAll(remain);
		return "No Customer here";
	}
	public void showQueue() {
		Iterator<Customer> it = customers.iterator();
		while(it.hasNext()) {
			System.out.println(it.next().toString());
		}
	}
	public void bookedTicketHistory() {
		Iterator <Ticket> it = bookedTicket.iterator();
		while(it.hasNext()) {
			System.out.println(it.next().toString());
		}
	}
	public void cancelledTicketHistory() {
		Iterator <Ticket> it = cancelTicket.iterator();
		while(it.hasNext()) {
			System.out.println(it.next().toString());
		}
	}
}