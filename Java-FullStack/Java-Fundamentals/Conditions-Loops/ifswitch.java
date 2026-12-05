import java.util.*;
public class ifswitch {
    public static void main( String []args){
        System.out.println("ENTER NUMBER");
        Scanner sc=new Scanner(System.in);
        int a= sc.nextInt();
        if (a== 1){
            System.out.println("Hello");
        }
        else if(a == 2){
            System.out.println("Namaste");
        }
        else if(a == 3){
            System.out.println("Bonjour");
        }
        else{
            System.out.println("INVALID INPUT");
        }

    }
}
