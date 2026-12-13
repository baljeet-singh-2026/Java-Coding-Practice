//clone ki help se copy array banana.
public class copyarr1 {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50};
        int copy[] = arr.clone();

        for(int i=0; i<copy.length; i++){
            System.out.println(arr[i]);
        }
    }
}
