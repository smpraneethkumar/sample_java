4

import java.util.Scanner;

public class Creating_tables {

	public static void main(String[] args) {
		
//		for(int a = 1; a<=10;a++) {
//			System.out.println("2 X "+a+" = "+(a*2)); 
////			2*1=2
//		}
		
		Scanner scan = new Scanner(System.in);
		System.out.println("enter how tables you want");
		
		int m = scan.nextInt();
		for(int s= 1;s<=m;s++) {
			
			for(int z = 1; z<=10;z++) {
				System.out.println(s+ " X "+z+" = "+z*s); 
//				2*1=2
				
			}
			
		}
		
			
	}

}
