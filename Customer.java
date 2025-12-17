package Project;
public class Customer {
	String name;
	int seatRequired;
	String type;
	Customer(String name,int seat,String type){
		this.name = name;
		seatRequired = seat;
		this.type = type;
	}
	public String toString() {
		return "Customer Name : "+name+"\t|\tSeats Required : "+seatRequired+"\t|\tSeat Type : "+type;
	}
	public String getName() {
		return name;
	}
	public int getSeat() {
		return seatRequired;
	}
	public String getType() {
		return type;
	}
}