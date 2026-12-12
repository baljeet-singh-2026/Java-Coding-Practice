//Extra array ki help se reverse array banana 
public class extra_array {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50};
        int rev[] = new int[arr.length];

        int y = 0;
        for(int x=arr.length-1; x>=0; x--){
            rev[y]=arr[x];
            y++;
        }
        for(y=0; y<rev.length; y++)
            System.out.println(rev[y]);
    }
}
