package dic03;

import java.util.ArrayList;

public class AttoriPreferiti {
	ArrayList<String> attori = new ArrayList<>();

    	public void replaceAttore(String attore) {
    		attori.remove(attore);
            attori.add(attore);
        }

        public void stampaLista() {
                System.out.println(attori);
        }
    }
