package Project;
public class Ticket {
	String ticketId;
	String customerName;
	int seatBooked;
	String type;
	static int num = 100;
	Ticket(Customer c){
		customerName = c.getName();
		seatBooked = c.getSeat();
		this.type = c.getType();
		ticketId = "ZS"+num++;
	}
	public String getTicketID() {
		return ticketId;
	}
	public String toString() {
		return "\nTicket ID : "+ticketId+"\nCustomer Name : "+customerName+"\t|\tSeats Booked : "+seatBooked+"\t|\tSeat Type : "+type+"\n";
	}
	public int getNumSeats() {
		return seatBooked;
	}
}