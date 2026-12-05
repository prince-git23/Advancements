import java.util.*;
public class dowhile {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER NUMBERS FOR ADDITION");
        int n;
        do{
            System.out.println("ENTER THE FIRST NUMBER");
        int a=sc.nextInt();
            System.out.println("ENTER THE SECOND NUMBER");
        int b=sc.nextInt();
        int sum=a+b;
        System.out.println(sum);
        System.out.println("IF YOU Don't WANT TO CONTINUE ADDITION ENTER 0");
        n =sc.nextInt();
    }while(n!=0);
    
}
}
