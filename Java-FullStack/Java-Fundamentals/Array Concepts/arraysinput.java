import java.util.*;

public class arraysinput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array:");
        int n=sc.nextInt();
        int a[] =new int[n];
        System.out.println("Enter elements:");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("Elements:");
        for(int i=0;i<n;i++){
            System.out.print(a[i]+ " ");
        }
        
    }
    
}
