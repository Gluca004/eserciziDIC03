package dic03;

public class Vacanze {
	public int[] giorniVacanze;
	public int anniDiServizio;
	
	public void setVacanze() {
		giorniVacanze = new int[4];
		
		giorniVacanze[0] = 10;
		giorniVacanze[1] = 15;
		giorniVacanze[2] = 20;
		giorniVacanze[3] = 25;
	}
	
	public void mostraGiorniVacanze() {
		if (anniDiServizio >= 1 && anniDiServizio < 4) {
			if (anniDiServizio == 1) {
				System.out.println("Lavori da: " + anniDiServizio + " anno");
				System.out.println("Hai diritto a: " + giorniVacanze[1] + " giorni di ferie");
			} else {
				System.out.println("Lavori da: " + anniDiServizio + " anni");
				System.out.println("Hai diritto a: " + giorniVacanze[1] + " giorni di ferie");
			}
		} else if (anniDiServizio >= 4 && anniDiServizio <= 5 ) {
			System.out.println("Lavori da: " + anniDiServizio + " anni");
			System.out.println("Hai diritto a: " + giorniVacanze[2] + " giorni di ferie");
		} else if (anniDiServizio > 5) {
			System.out.println("Lavori da: " + anniDiServizio + " anni");
			System.out.println("Hai diritto a: " + giorniVacanze[3] + " giorni di ferie");
		} else {
			System.out.println("Lavori da: " + anniDiServizio + " anni");
			System.out.println("Hai diritto a: " + giorniVacanze[0] + " giorni di ferie");
		}
	}
}
