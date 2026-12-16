import java.util.Scanner;

public class ABinarySearch{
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
                if(arr[mid] == val){
                    System.out.println("YES");
                    found = true;
                    break;
                }else if(arr[mid] < val){
                    left = mid+1;
                }else{
                    right = mid-1;
                }
            }
            if(!found) System.out.println("NO");
        }
    }
}