package h1;



public class H1_main {

	public static void main(String[] args) {
		
		int zone = 7;
		
		double base = 2.00;
		double price;
		double pauschal = 4.00;
		
		
		

		
switch (zone) {

case 1 : 
	
    price = base;
	
	System.out.println( "Zone 1: Basis Preis " + price + " €" );
	
	break;
	
case 2 : 
	
	price = base + 0.35;
	
	System.out.println( "Zone 2: Gesamter Preis " + price + " €" ) ;	
	
	break;
	
case 3:
	
case 4:	
	
	price = base + 0.50;
	
	System.out.println( "Zone " + zone + ": Gesamter Preis " + price + " €" ) ;
	
	break;
	
case 5 : 
	
	price = base + 0.70;
	
	System.out.println( "Zone 5: Gesamter Preis " + price + " €" );
	
	break;
	
case 6 : 
	
	price = pauschal;
	
	System.out.println( "Zone 6: Pauschal " + pauschal + " €" );
	
	break;
	
	
	default: price = pauschal;
	
	System.out.println( "Zone ab 6: Pauschal " + pauschal + " €" );
	
	break;
}
	}

}
