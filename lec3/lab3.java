import java.util.Scanner;
public class lab3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n>=300 && n<=460){
            System.out.println("The prize is MacBook.");
            if(n>=381 && n<=380){
                System.out.println("Mode1: M1 Mac");
            }else{
                System.out.println("Mode2: M2 Mac");
            }
        }
        else if(n>=200 && n<=280){
            System.out.println("The prize is Kurkure.");
            if(n>=200 && n <= 240){
                System.out.println("Flavor : Chilli kurkure");
            }else{
                System.out.println("Flavor : Onion Kurkure");
            }
        }else if(n>=1100 && n<=1500){
            System.out.println("The prize is Cycle.");
            if(n>=1100 && n<= 1300){
                System.out.println("Brand: Avon Cycle");
            }else{
                    System.out.println("Brand: Hero Cycle");
                }
        }else if(n>=50 && n<=80){
            System.out.println("The prize is Bike.");
            if(n>=50 && n<= 6){
                System.out.println("MOdel : Bullet");
            }else{
                System.out.println("Model: Rajdoot");
            }
        }else{
            System.out.println("Better luck next time.");
        }
    }
}
