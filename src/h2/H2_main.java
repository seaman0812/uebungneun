package h2;

public class H2_main {
public static void main(String[] args) {
	
	Bus b1 = new Bus();
	Bus b2 = new Bus();
	
	Passenger a = new Passenger("A",4,true);
	Passenger b = new Passenger("B",5,false);
	Passenger c = new Passenger("C",2,false);
	Passenger d = new Passenger("D",7,true);
	Passenger e = new Passenger("E",1,true);
	Passenger[] p= new Passenger [] {c,d,e};
	
	String[] s = {"A","E"};
	
	b1.enterBus(a);
	b1.enterBus(b);
	//b1.enterBus(c);
	//b1.enterBus(d);
	//b1.enterBus(e);
	
	b1.output();
	
	b1.nextStop(p);
	//b1.nextStop();
	
	b1.output();
	
	b1.findPassengersWithoutTickets();
	
	b1.output();
	
	b1.transferPassengers(b2, s);
	
	b1.output();
	
	b2.output();
	
	b2.nextStop();
	
	b2.output();
	
}
}
