import java.util.*;
class lab11{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int N = sc.nextInt();
        int ans = 0 ;
        while(N>0){
            int r = N%10;
             N = N/10;
            ans = ans * 10 +r;
        }
        System.out.println(ans);
    }
}
