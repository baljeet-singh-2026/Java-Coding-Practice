//Array ke first aur last elements swap karna 
public class swap {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50};
        int first = 0;
        int last = arr.length-1;

        int temp = arr[first];
            arr[first] = arr[last];
            arr[last] = temp;
        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
