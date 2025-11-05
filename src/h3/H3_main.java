package h3;

public class H3_main {

	public static void main(String[] args) {
		int max = 12;
		int fix = 7; 
		int wartend = 99;
		boolean istVoll;
		if(max == fix) {
			istVoll = true;
		}
		else istVoll = false; //bis hier alles deklaration und initialisierung ;)
		
		
		
		
		if(!(istVoll) && (wartend>0)) {
			if(fix+wartend>max) {
				wartend = wartend-(max-fix);
				fix=max;
				
			}
			else {
				fix=fix+wartend;
			    wartend = 0;
			}
			    
			
			
			if(max==fix) {
				istVoll = true;
			}
			else {
				istVoll = false;
			}
		}                               // Ende des gesamten if blocks
		

	
		System.out.println(fix+" "+wartend + " "+istVoll);
}
}
