import java.util.Scanner;

public class CClosestToTheRight{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        // int[] que = new int[k];
        for(int i = 0; i < k; i++){
            int val = sc.nextInt();
            int left = 0, right = arr.length-1;
            boolean found = false;
            while(left <= right){
                int mid = right+(left-right)/2;
                if(arr[mid] < val){
                    left = mid+1;
                }else{
                    if(right == 0) break;
                    right = mid-1;
                }
            }
            System.out.println(left+1);
        }
    }
}