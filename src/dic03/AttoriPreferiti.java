package dic03;

import java.util.ArrayList;

public class AttoriPreferiti {
	ArrayList<String> attori = new ArrayList<>();

    	public void addAttore(String attore) {
            attori.add(attore);
        }

        public void rimuoviAttore(String attore) {
            attori.remove(attore);
        }

        public void stampaLista() {
                System.out.println(attori);
        }
    }
