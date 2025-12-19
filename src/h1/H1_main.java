package h1;

public class H1_main {
public static void main (String[] args) {

	PrioListe p = new PrioListe();
	Patient a = new Patient("seaman",1);
	Patient b = new Patient ("oggy",3);
	Patient c = new Patient ("matti",7);
	Patient d = new Patient ("matzekatze", 5);
	
	p.addPatient(b);
	p.addPatient(d);
	p.addPatient(a);
	p.addPatient(c);
	
	p.getPosition(a);
	p.getPosition(b);
	p.getPosition(c);
	p.getPosition(d);
	
	p.getNextPatient();
	p.getNextPatient();
	p.getNextPatient();
	
	p.getPosition(a);
	p.getPosition(b);
	p.getPosition(c);
	p.getPosition(d);
}
}
