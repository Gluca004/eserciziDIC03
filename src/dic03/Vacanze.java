package dic03;

public class Vacanze {
	public int[] giorniVacanze;
	public int anniDiServizio;
	
	public void setVacanze() {
		giorniVacanze = new int[7];
		
		giorniVacanze[0] = 10;
		giorniVacanze[1] = 15;
		giorniVacanze[2] = 15;
		giorniVacanze[3] = 15;
		giorniVacanze[4] = 20;
		giorniVacanze[5] = 20;
		giorniVacanze[6] = 25;
	}
	
	public void mostraGiorniVacanze() {
		if (anniDiServizio > 6) {
			System.out.println("Hai diritto a " + giorniVacanze[6] + " giorni di ferie");
			
		} else if (anniDiServizio >= 0 && anniDiServizio < 6) {
			System.out.println("Hai diritto a " + giorniVacanze[anniDiServizio] + " giorni di ferie");
			
		} else {
			System.out.println("valore non valido");
			
		}
	}
}
