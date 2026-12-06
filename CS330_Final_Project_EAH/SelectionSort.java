import java.util.Scanner;
import java.util.Arrays;
public class SelectionSort{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] A = RandomIntegers.generateArray(n);

        long comparisons = sort(A);
        System.out.println(Arrays.toString(A));
        System.out.println("Basic Operation Count: " + comparisons);
        scanner.close();
    }

    public static long sort(int[] A){
        int n = A.length;
        long comparisons=0;

        for(int i=0;i<=n-2;i++){
            int min=i;
            for(int j=i+1; j<=n-1;j++){
                comparisons++;
                if(A[j]< A[min]){
                    min = j;
                }
            }
            int temp = A[i];
            A[i] = A[min];
            A[min] = temp;
        }
        return comparisons;
    }
}
