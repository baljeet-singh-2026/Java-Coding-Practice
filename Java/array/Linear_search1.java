// Linear Search se element ka index find karna 
public class Linear_search1 {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50};
        int num = 20;
        int index = -1;

        for(int i=0; i<arr.length; i++){
            if(arr[i]==num){
                index = i;
                break;
            }
        }
        if(index>=0){
            System.out.println("Element found index at: "+index);
        }else{
            System.out.println("Element not found.");
        }
    }
}
