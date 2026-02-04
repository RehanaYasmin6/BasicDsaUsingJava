import java.util.Scanner;

public class lab1{
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter x1 ");
        int x1 = sc.nextInt();

        System.out.println("Enter x2 ");
        int x2 = sc.nextInt();
        
        System.out.println("Enter x3 ");
        int x3 = sc.nextInt();
        
        
        System.out.println("Enter y1 ");
        int y1 = sc.nextInt();
        System.out.println("Enter y1 ");
        int y2 = sc.nextInt();
        
        System.out.println("Enter y3 ");
        int y3 = sc.nextInt();
        
        System.out.println("Enter m1 ");
        int m1 = (y2-y1)/(x2-x1);
        int m2 = (y3-y2)/(x3-x2);

        if(m1==m2){
            System.out.println("THis is a straight line.");
        }
        else{
            System.out.println("This is not straight line.");
        }
    }
}