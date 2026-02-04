import java.util.*;
public class lab4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int d = sc.nextInt();
        System.out.println(a);
        int last = a;
        for(int i=1 ; i<=5; i++){
            a = a+d;
            System.out.println(a);
        }
    }  
}
