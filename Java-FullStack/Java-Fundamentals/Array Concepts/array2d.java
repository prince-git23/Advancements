import java.util.*;
public class array2d {
 public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter no. of rows:");
    int rows=sc.nextInt();
    System.out.println("Enter no. of columns:");
    int col=sc.nextInt();
    System.out.println("Enter elements:");
    int a[][] =new int[rows][col];
    for(int i=0;i<rows;i++){
        for(int j=0;j<col;j++){
            a[i][j]=sc.nextInt();
        }
    }
    System.out.println("Displaying elements:");
    for(int i=0;i<rows;i++){
        for(int j=0;j<col;j++){
            System.out.print(a[i][j] + " ");
        }
        System.out.println();
    }
 }   
}
