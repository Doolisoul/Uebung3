package p3;

public class P3_main {
	public static void main(String[] args) {
		int betrag = -4;
		if (betrag<0) betrag = betrag * -1;
		System.out.println(betrag);
		
		System.out.println();
		
		int quadrat = 7;
		quadrat = quadrat * quadrat;
		System.out.println(quadrat);
		
		System.out.println();
		
		int a = 8;
		if (a%2 == 1) System.out.println("Zahl ist ungerade");
		else System.out.println("Zahl ist gerade");
		
	}

}
