// System.arraycopy() ki help se array copy
public class copyarray3 {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50};
        int copy[] = new int[8];
        System.arraycopy(arr, 2, copy, 3, 2);

        for(int i=0; i<copy.length; i++){
            System.out.println(copy[i]);
        }
    }
}
