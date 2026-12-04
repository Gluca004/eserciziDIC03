package dic03;

import java.util.ArrayList;

public class AttoriPreferiti {
	ArrayList<String> attori = new ArrayList<>();

        public void stampaLista() {
        	for (int i = 0; i < attori.size(); i++) {
    			System.out.println("* " + attori.get(i));
    		}
        }
    }
