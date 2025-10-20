package patterns;
import java.util.Scanner;
public class LowerrightAngleTriangleWithTwoSymbol {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		int N=sc.nextInt();
		for(int i=1;i<=N;i++) {
			 for(int j=1;j<=i;j++) {
				 if(j%2==1) {
					 System.out.print("*");
				 }else {
					 System.out.print("#");
				 }
			 }
		System.out.println();
		}
		
		
	}

}
