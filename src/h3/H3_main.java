package h3;

public class H3_main {
	public static void main(String[] args) {
		int max = 5;
		int fix = 2;
		int wartend = 2;
		boolean istVoll = false;
		
		istVoll = false;
		
		if(fix < max && wartend > 0) {
			if ( wartend + fix <= max) {
				fix = fix + wartend;
				wartend = 0;
				if (fix == max) istVoll = true;
				else istVoll = false;
			}
			else {
				wartend = wartend - (max - fix);
				fix = max;
				istVoll = true;
			}
		}
		else if(fix == max) istVoll = true;
		
		System.out.println("max: " + max);
		System.out.println("fix: " + fix);
		System.out.println("wartend: " + wartend);
		System.out.println("istVoll: " + istVoll);
	}

}
