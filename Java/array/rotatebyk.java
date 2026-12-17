//Array ko left rotate by K positions
public class rotatebyk {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50};
        int k = 2;
        int n = arr.length;
        k = k%n;

        int arr1[] = new int[n];
        for(int i=0; i<n; i++){
            arr1[i] = arr[(i+k)%n];
        }
        
        for(int i=0; i<n; i++){
            arr[i] = arr1[i];
        }
        
        for(int i=0; i<n; i++){
            System.out.println(arr[i]);
        }
    }
}
