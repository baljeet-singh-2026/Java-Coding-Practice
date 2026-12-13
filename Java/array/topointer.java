//Two-pointer technique se original array ko in-place reverse karna 
public class topointer {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50};
        int left = 0;
        int right = arr.length-1;
        
        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left ++;
            right--;
        }
        for(int i=0; i<arr.length; i++){
            System.out.println("array: "+arr[i]);
        }
    }
}
