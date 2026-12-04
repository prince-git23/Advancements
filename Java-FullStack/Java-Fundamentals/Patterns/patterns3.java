import java.util.*;
public class patterns3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER ROWS");
        int rows=sc.nextInt();
        for(int i=0;i<rows;i++){
            for(int j=0;j<rows-i;j++){
            System.out.print("*");
        }
        System.out.println();
    }
    
    // ALTERNATE
    
    for(int i=1;i<=rows;i++){
            for(int j=1;j<=rows-i;j++){
            System.out.print("*");
        }
        System.out.println();
    }
}
}