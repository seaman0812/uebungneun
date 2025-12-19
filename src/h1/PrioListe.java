package h1;

import java.util.ArrayList;

public class PrioListe {

	private ArrayList<Patient> myList = new ArrayList<>();
	
	
public void addPatient(Patient p) {
	
	if (myList.size()==0) {
		myList.add(p);
	}
	else {
	for (int i=0; i< myList.size(); i++) {
		Patient c = myList.get(i);
		if (p.getPrio() < c.getPrio()) {
			myList.add(i, p);
			break;
		}
	}
	Patient f = myList.get(myList.size()-1);
	if (p.getPrio() > f.getPrio()) myList.addLast(p);
	}
}

public Patient getNextPatient() {
	Patient r = myList.getFirst();
	myList.removeFirst();
	return r;
	}
	
public int getPosition(Patient p) {	
	System.out.println(myList.indexOf(p));
	return myList.indexOf(p);	
}
	
}
