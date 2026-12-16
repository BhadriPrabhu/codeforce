import java.util.Scanner;

public class BBalancedArray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            if(n%4 == 0){
                System.out.println("YES");
                int sum = 0, j = 2;
                for(int i = 0; i < n/2; i++){
                    System.out.print(j+" ");
                    sum += j;
                    j += 2;
                }
                j = 1;
                for(int i = 0; i < n/2-1; i++){
                    System.out.print(j+" ");
                    sum -= j;
                    j += 2;
                }
                System.out.println(sum);
            }else System.out.println("NO");
        }
    }
}