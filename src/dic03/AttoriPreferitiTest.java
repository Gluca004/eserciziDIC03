package dic03;

public class AttoriPreferitiTest {

	public static void main(String[] args) {
		AttoriPreferiti mieiAttori = new AttoriPreferiti();
		
		mieiAttori.attori.add("Leonardo DiCaprio");
		mieiAttori.attori.add("Brad Pitt");
		mieiAttori.attori.add("Tom cruise");
		mieiAttori.attori.add("Bradley Cooper");
		mieiAttori.attori.add("Emma Stone");
		
		for (int i = 0; i < mieiAttori.attori.size(); i++) {
		}
		
		mieiAttori.stampaLista();
		
		System.out.println();
		
		mieiAttori.attori.remove("Leonardo DiCaprio");
		mieiAttori.attori.add(3, "Leonardo DiCaprio");
		
		for (int i = 0; i < mieiAttori.attori.size(); i++) {
		}
		
		mieiAttori.stampaLista();
		
	}

	}
