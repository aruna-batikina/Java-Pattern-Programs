package patterns;
import java.util.Scanner;
public class downwardPyramid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int N=sc.nextInt();
		for(int i=N;i>=1;i--) {
			for(int j=0;j<=N-i;j++) {
				System.out.print(" ");
			}
			for(int k=1; k<=2*(i)-1;k++) {
				System.out.print("*");
			}
			
			System.out.println();
		}
		
		
	}

}
