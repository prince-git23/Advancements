import java.util.*;
public class patterns {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER ROWS");
        int rows=sc.nextInt();
        System.out.println("ENTER THE COLUMNS");
        int col=sc.nextInt();
        for(int i=0;i<rows;i++){
            for(int j=0;j<col;j++){
            System.out.print("*");
        }
        System.out.println();
    }
}
}