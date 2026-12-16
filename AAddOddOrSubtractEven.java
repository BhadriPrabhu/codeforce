import java.util.Scanner;

public class AAddOddOrSubtractEven{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int test = sc.nextInt();
        while(test-- > 0){
            int a = sc.nextInt(), b = sc.nextInt(), c = 0;
            if(a > b){
                if((a-b)%2 == 0) c++;
                else c += 2;
            }else if(a < b){
                if((b-a)%2 == 1) c++;
                else c += 2;
            }
            System.out.println(c);
        }
    }
}