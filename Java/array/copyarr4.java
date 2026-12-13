//Arrays.copyOfRange() method ki help se array copy krna.
import java.util.Arrays;
public class copyarr4 {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50};
        int copy[] = Arrays.copyOfRange(arr,2,4);
        System.out.println(Arrays.toString(copy));
    }
}
