//Array ko right rotate by 1 
public class rotateright {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50};
        int last = arr[arr.length-1];
        for(int i=arr.length-2; i>=0; i--){
            arr[i+1] = arr[i];
        }
        arr[0] = last;

        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
