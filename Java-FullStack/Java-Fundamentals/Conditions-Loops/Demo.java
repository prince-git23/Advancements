import java.util.*;
class Demo {

    public static void main(String []args)  {
        Scanner sc= new Scanner(System.in);
        System.out.println("ENTER FIRST NUMBER:");
        int a=sc.nextInt();
        System.out.println("ENTER THE SECOND NUMBER:");
        int b=sc.nextInt();
        int sum= a+ b;
        System.out.println(sum);
        sc.close();
    }
} 