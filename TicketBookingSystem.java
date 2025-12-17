package Project;
import java.util.InputMismatchException;
import java.util.Scanner;
public class TicketBookingSystem {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		TicketCounter tc = new TicketCounter(100);
		tc.addCustomer("Varun", 10, "standard");
		tc.addCustomer("Kavin", 2, "standard");
		tc.addCustomer("Arun", 3, "deluxe");
		tc.addCustomer("Pavi", 1, "luxury");
		tc.addCustomer("John", 8, "deluxe");
		tc.addCustomer("Kaviya", 5, "luxury");
		tc.addCustomer("Venkat", 20, "standard");
		tc.addCustomer("Ram", 30, "standard");
		tc.addCustomer("Ravi", 15, "deluxe");
		tc.addCustomer("Murugan", 13, "luxury");
		tc.addCustomer("Priya", 20, "standard");
		tc.addCustomer("Vijay", 3, "deluxe");
		tc.addCustomer("Surya", 4, "luxury");
		tc.addCustomer("Ajith", 2, "standard");
		tc.addCustomer("Menaka", 4, "luxury");
		while(true) {
			System.out.println("Ticket Booking System : \n1.Book the Ticket.\n2.Cancel the Ticket.\n3.Show thw Queue.\n4.Booked History.\n5.Cancelled History.\n6.Exit.");
			int choice;
			while(true) {
				System.out.print("Enter Your Choice : ");
				try {
					choice = input.nextInt();
					break;
				}
				catch(InputMismatchException e) {
					System.out.println("Invalid data.");
					input.next();
				}
			}
			input.nextLine();
			if(choice == 1) {
				System.out.println("=====*****=====");
				System.out.print("Enter your Name : ");
				String name = input.nextLine();
				System.out.print("Enter the Seat Type : ");
				String type = input.nextLine();
				int seat;
				while(true) {
					System.out.print("Enter how many Seats are you Book : ");
					try {
						seat = input.nextInt();
						break;
					}
					catch(InputMismatchException e) {
						System.out.println("Invalid data.");
						continue;
					}
				}
				tc.addCustomer(name, seat, type);
				System.out.println("=====*****=====");
			}
			else if(choice == 2) {
				System.out.println("=====*****=====");
				System.out.print("Enter you Ticket ID : ");
				String id = input.nextLine();
				tc.cancelTicket(id);
				System.out.println("=====*****=====");
			}
			else if(choice ==3) {
				System.out.println("=====*****=====");
				System.out.println("Processing...");
				System.out.println("-----*****-----");
				tc.showQueue();
				System.out.println("=====*****=====");
			}
			else if(choice == 4) {
				System.out.println("=====*****=====");
				System.out.println("Booked history...");
				System.out.println("-----*****-----");
				tc.bookedTicketHistory();
				System.out.println("=====*****=====");
			}
			else if(choice == 5) {
				System.out.println("=====*****=====");
				System.out.println("cancelled History...");
				System.out.println("-----*****-----");
				tc.cancelledTicketHistory();
				System.out.println("=====*****=====");
			}
			else if(choice == 6) {
				System.out.println("Thank you for your visiting.");
				System.out.println("-----*****-----");
				break;
			}
			else {
				System.out.println("Wrong choice pls try again.");
			}
		}
	}
}