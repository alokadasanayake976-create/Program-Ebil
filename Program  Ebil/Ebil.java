import java.util.*;
class Ebil{
	public static void main(String args[]){
		Scanner input=new Scanner(System.in);
		System.out.println("========================================================================");
		System.out.println();
		System.out.println("                           Welcome To Ebil                              ");
		System.out.println();
		System.out.println("========================================================================");
		
		System.out.print("Enter Customer Phone Number= ");
		String Cus_no=input.nextLine();
		
		//~ System.out.println();
		System.out.println();
		
		System.out.print("Enter Customer Name= ");
		String Cus_name=input.nextLine();
		
		System.out.println();
		
		System.out.println("========================================================================");
		
		
		System.out.println("(Below is our market panel)");
		System.out.println();
		
		System.out.println("Basmathi Qty(1kg)        =Rs 250.0");
		   System.out.println();
		
		System.out.println("Dhal Qty( 1 kg)          =Rs 180.0");
			System.out.println();
		
		System.out.println("Sugar Qty(1 kg)          =Rs 150.0");
			System.out.println();
		
		System.out.println("Highland Qty(1 liter)    =Rs 1200.0");
			System.out.println();
		
		System.out.println("Yoghurt Qty(1)           =Rs 50.0");
			System.out.println();
		
		System.out.println("Flour Qty(1 kg)          =Rs 120.0 ");
			System.out.println();
		
		System.out.println("Soap Qty(1Bar)           =Rs 160.0");
			System.out.println();
			System.out.println();
		    System.out.println();
		    
		    System.out.println("(Choose What you need form below)");
		    System.out.println();
		    System.out.println();
		    
		System.out.print("How many Kilos of Basmathi you   need   : ");
		int bas=input.nextInt();
		   System.out.println();
		
		System.out.print("How many Kilos of Dhal you  cneed       : ");
		int dhal=input.nextInt();
			System.out.println();
		
		System.out.print("How many Kilos of Sugar you  need       : ");
		int sugar=input.nextInt();
			System.out.println();
		
		System.out.print("How many packets of Highland you need   : ");
	    int highL=input.nextInt();
			System.out.println();
		
		System.out.print("How many Yoghurt you need               : ");
	    int yog=input.nextInt();
			System.out.println();
		
		System.out.print("How many Kilos of Flour you need        : ");
		int flour=input.nextInt();
			System.out.println();
		
		System.out.print("How many Soap you need                  : ");
	    int soap=input.nextInt();
	    
	    double pb=bas*250;
	    double pd=dhal*180;
	    double ps=sugar*150;
	    double ph=highL*1200;
	    double py=yog*50;
	    double pf=flour*120;
	    double pso=soap*160;
	    
        double total=pb+pd+ps+ph+py+pf+pso;
        
        double dis=total*10/100;
        
        double price=total-dis;
		
	    System.out.println("+-----------------------------------------------------------------------+");
		System.out.println("|	                                                                |");
		System.out.println("|	                                                                |");
		System.out.println("|	                           Ebil                                 |");
		System.out.println("|	                  95,manana Road,Horana                         |");
		System.out.println("|	                                                                |");
		System.out.println("+-----------------------------------------------------------------------+");
		System.out.printf("|                    #Tel     : %-40s|\n", Cus_no);
		System.out.printf("|                    #Name    : %-40s|\n", Cus_name);
		System.out.println("+----------------+-----------------+-----------------+------------------+");
		System.out.println("|    Type        |        Qut      |    unit price   |      price       |");   
		System.out.println("+----------------+-----------------+-----------------+------------------+");
        System.out.printf("| %-14s | %15d | %15s | %16.1f |\n", "#Basmathi", bas," 250.0", pb);
        //System.out.println("+----------------+-----------------+-----------------+------------------+");
        System.out.printf("| %-14s | %15d | %15s | %16.1f |\n", "#Dhal    ",dhal,"180.0",pd);
		System.out.printf("| %-14s | %15d | %15s | %16.1f |\n", "#Sugar   ",sugar,"150.0",ps);
		System.out.printf("| %-14s | %15d | %15s | %16.1f |\n", "#HighLand",highL,"1200.0",ph);
		System.out.printf("| %-14s | %15d | %15s | %16.1f |\n", "#Yoghurt ",yog,"50.0",py);
		System.out.printf("| %-14s | %15d | %15s | %16.1f |\n", "#Flour   ",flour,"120.0",pf);
		System.out.printf("| %-14s | %15d | %15s | %16.1f |\n", "Soap     ",soap,"160.0",pso); 
		System.out.println("|                |                 |                 |                  |");
		System.out.println("+----------------+-----------------+-----------------+------------------+");
		System.out.printf("| %-14s   %15s | %15s | %16.1f |\n", "", "", "Total", total);
		System.out.println("|                                  +-----------------+------------------+");
		System.out.printf("| %-14s   %15s | %15s | %16.1f |\n", "", "", "Discount(10%)",dis);
		System.out.println("|                                  +-----------------+------------------+");
		System.out.printf("| %-14s   %15s | %15s | %16.1f |\n", "", "", "Price",price);
		System.out.println("+----------------------------------+-----------------+------------------+");
		
		System.out.println();
		System.out.println();
		System.out.println();
		
		System.out.print("How much paid by the customer :");
		double cash=input.nextInt();//cash=amount given by the customer 
		
		int change=(int)(cash-price);
		
		
		
		System.out.println();
		System.out.println();
		
		System.out.println("+----------------+----------------+");
		System.out.printf("|%-15s | %15.1f|\n","Net Amount",price);
		System.out.println("+----------------+----------------+");
		System.out.printf("|%-15s | %15.1f|\n","Cash",cash);
		System.out.println("+----------------+----------------+");
		System.out.printf("|%-15s | %15d|\n","Change",change);
		System.out.println("+----------------+----------------+");
		
		System.out.println();
		System.out.println();
		System.out.println();
		int a,b,c,d,e,f,g,h,i,j,k;
		
		a=change/5000;
		change=change%5000;
		
		b=change/2000;
		change=change%2000;
		
		c=change/1000;
		change=change%1000;
		
		d=change/500;
		change=change%500;
		
		e=change/100;
		change=change%100;
		
		f=change/50;
		change=change%50;
		
		g=change/20;
		change=change%20;
		
		h=change/10;
		change=change%10;
		
		i=change/5;
		change=change%5;
		
		j=change/2;
		change=change%2;
		
		k=change/1;
		change=change%1;
		
		int nn=h+i+j+k;//nn=number of notes
		int nc=a+b+c+d+e+f+g;//nc=number of coins
		
		System.out.println("+----------------+----------------+");
		System.out.println("|    Value       |        No      |");
		System.out.println("+----------------+----------------+");
		System.out.printf("|%-15s | %15d|\n","Rs.5000",a);
		System.out.println("|----------------|----------------|");
		System.out.printf("|%-15s | %15d|\n","Rs.2000",b);
		System.out.println("|----------------|----------------|");
		System.out.printf("|%-15s | %15d|\n","Rs.1000",c);
		System.out.println("|----------------|----------------|");
		System.out.printf("|%-15s | %15d|\n","Rs.500",d);
		System.out.println("|----------------|----------------|");
		System.out.printf("|%-15s | %15d|\n","Rs.100",e);
		System.out.println("|----------------|----------------|");
		System.out.printf("|%-15s | %15d|\n","Rs.50",f);
		System.out.println("|----------------|----------------|");
		System.out.printf("|%-15s | %15d|\n","Rs.20",g);
		System.out.println("|----------------|----------------|");
		System.out.printf("|%-15s | %15d|\n","Rs.10",h);
		System.out.println("|----------------|----------------|");
		System.out.printf("|%-15s | %15d|\n","Rs.5",i);
		System.out.println("|----------------|----------------|");
		System.out.printf("|%-15s | %15d|\n","Rs.2",j);
		System.out.println("|----------------|----------------|");
		System.out.printf("|%-15s | %15d|\n","Rs.1",k);
		System.out.println("+----------------+----------------+");
		
		System.out.println();
		 
		System.out.println("+----------------+----------------+");  
		System.out.printf("|%-15s | %15d|\n","No of Notes",nn);
		System.out.println("+----------------+----------------+");
		System.out.printf("|%-15s | %15d|\n","No of coins",nc);
		System.out.println("+----------------+----------------+");
		
		System.out.println();
		System.out.println();
		
		System.out.println("================================================");
		System.out.println();
		System.out.println("       Thank you for shoping with us....        ");
		System.out.println();
		System.out.println("================================================");
		
		 
		
		
	}	
} 


