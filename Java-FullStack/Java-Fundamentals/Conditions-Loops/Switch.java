import java.util.*;
public class Switch{
    public static void main( String []args){
        System.out.println("ENTER NUMBER");
        Scanner sc=new Scanner(System.in);
        int a= sc.nextInt();
    switch(a){
        case 1:
            System.out.println("HELLO");
            break;
        case 2:
            System.out.println("NAMASTE");
            break;
        case 3:
            System.out.println("BONJOUR");
            break;
        default:
            System.out.println("INVALID INPUT");    
    }
}
}
