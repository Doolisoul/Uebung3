package h1;

public class H1_main {
	public static void main(String[] args) {
		double guthaben = -100;
		double monEingang = 200;
		int rating = -2;
		boolean warnhinweis = false;
		boolean negativ = true;
		
		double monEingangBetrag;
		double guthabenBetrag;
		
		
		if (guthaben < 0) negativ = true;
		else if (guthaben > 0) {
			rating = rating + 3;
			negativ = false;
		}
		else {
			rating = rating + 2;
			negativ = false;
		}
		
		if (monEingang < 0) monEingangBetrag = monEingang * -1;
		else monEingangBetrag = monEingang;
		
		if (guthaben < 0) guthabenBetrag = guthaben * -1;
		else guthabenBetrag = guthaben;
		
		if (guthaben < 0 && monEingangBetrag > guthabenBetrag) rating = rating + 1;
		else if (guthaben < 0 && monEingangBetrag < guthabenBetrag) rating = rating - 1;
		
		if (guthaben < 0 && monEingangBetrag < guthabenBetrag && rating < 0) warnhinweis = true;
		else warnhinweis = false;
		
		System.out.println(rating);
		System.out.println(negativ);
		System.out.println(warnhinweis);
		
		
	}
}
