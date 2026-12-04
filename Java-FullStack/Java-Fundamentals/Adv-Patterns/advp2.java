import java.util.Scanner;

public class advp2 {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("ENTER THE NUMBER OF ROWS:");
        int rows =sc.nextInt();
        for(int i=1; i<=rows; i++){
            for(int j=1;j<=rows-i; j++){
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++){
                System.out.print(i + " ");
            }
            System.out.println();
        }
        
    }
}

