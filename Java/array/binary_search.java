//Binary Search se array mein element find karna 
import java.util.Arrays;
public class binary_search {
    public static void main(String[] args) {
        int arr[] = {10,20,30,20,70,50,60};
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        int elm = 20;
        int start = 0;
        int end = arr.length-1;
        int index = -1;
        int count = 0;

        while(start<=end){
            int mid = start+(end-start)/2;

            if(arr[mid]==elm){
                index = mid;
                break;
            }else if(arr[mid]<elm){
                start = mid+1;
            }else{
                end = mid-1;
            }
        }
        if(index!=-1){
            System.out.println("Element fount index at : "+index);
        }else{
            System.out.println("Element not found.");
        }
    }
}
