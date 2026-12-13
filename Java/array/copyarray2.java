//arrays.copyof() method ki help se array copy krna.
import java.util.Arrays;
public class copyarray2 {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50};
        int copy[] = Arrays.copyOf(arr,3);

        System.out.println(Arrays.toString(copy));
    }
}
