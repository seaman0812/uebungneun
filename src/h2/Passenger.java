package h2;

public class Passenger {

	private String name;
	private int planned, visited;
	private boolean ticket;
	
	public Passenger(String name, int planned, boolean ticket) {
		this.name = name;
		this.planned = planned;
		this.ticket = ticket;
		this.visited = 0;
	}
	
	public int getPlanned() {
		return this.planned;
	}
	
	public int getVisited() {
		return this.visited;
	}
	
	public void setPlanned (int i) {
		this.planned = i;
	}
	
	public void setVisited(int i) {
		this.visited = i;
	}
	
	public boolean getTicket() {
		return this.ticket;
	}
	
	public String getName() {
		return this.name;
	}
	
}
