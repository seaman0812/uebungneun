package h2;

import java.util.ArrayList;

public class Bus {

	private ArrayList<Passenger> passengers;
	
	public Bus() {
		passengers= new ArrayList<Passenger>();
	}
	
	public void enterBus(Passenger p) {
	passengers.addLast(p);
	}	
	
	private void exitBus() {
		for (int i=0;i<passengers.size();i++) {
			Passenger e = passengers.get(i);
			if(e.getPlanned()==e.getVisited()) {
				passengers.remove(e);
			}	
		}	
	}
	
	public void nextStop(Passenger[] boarding) {
		for (int i= 0; i<passengers.size();i++) {
			Passenger p = passengers.get(i);
			p.setVisited(p.getVisited()+1);
		}
		exitBus();
		for (int i = 0;i<boarding.length;i++) {
			Passenger p = boarding[i];
			passengers.addLast(p);
		}	
	}
	
	public void nextStop() {
		for (int i= 0; i<passengers.size();i++) {
			Passenger p = passengers.get(i);
			p.setVisited(p.getVisited()+1);
		}
		exitBus();	
	}
	
	public ArrayList<Passenger> findPassengersWithoutTickets() {
		ArrayList<Passenger> gotKicked = new ArrayList<>();
		for (int i= 0; i<passengers.size();i++) {
			Passenger p = passengers.get(i);
			if (p.getTicket()== false) {
				gotKicked.addLast(p);
				passengers.remove(p);
				i= i-1;
			}
		}
		return gotKicked;
	}
	
	public void transferPassengers(Bus otherBus, String[] passengerNames) {
		for (int i= 0; i<passengerNames.length; i++) {
			for(int j =0; j< passengers.size();j++) {
				Passenger p = passengers.get(j); 
				if (p.getName()== passengerNames[i]) {
				otherBus.enterBus(p);
				passengers.remove(p);
				}
			}
		}
		
	}
	
	public void output() {
		for(int i=0;i< passengers.size();i++) {
			Passenger p = passengers.get(i);
			String name = p.getName();
			int planned = p.getPlanned();
			int visited = p.getVisited();
			boolean ticket = p.getTicket();
			System.out.println("Passenger: " + name+", Planed: "+planned+", Visited: "+visited+ ", ticket: "+ticket);
		}
		System.out.println();
	}
	
}
