//Reversal technique se array ko right rotate by K positions
public class rotate2 {
static void revers(int arr[], int start, int end){
    while(start<end){
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
        start++;
        end--;
    }
}    
public static void main(String[] args) {
    int arr[] = {10, 20, 30, 40, 50};
    int k = 2;
    int n = arr.length;

    revers(arr, 0, n-1);
    revers(arr, 0, k-1);
    revers(arr, k, n-1);

    for(int i=0; i<n; i++){
        System.out.println(arr[i]);
    }
}
}
