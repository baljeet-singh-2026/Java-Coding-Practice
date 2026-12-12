//Linear search s elements k all occurrance find krna
public class linear_search {
    public static void main(String[] args){
        int arr[] = {1,2,3,4,5,6,2,3,4,5,6,3,4,5,6,4,5,6,5,6,6};
        int num = 6;
        int count = 0;
        System.out.println("Number is = 6");
        System.out.println("Element found index at: ");
        for(int i=0; i<arr.length; i++){
            if(arr[i]==num){
                count++;
                System.out.println(i);
            }
        }
        if(count>0){
            System.out.println("all occurance:"+count);
        }else{
            System.out.println("Element not found:");
        }
    }
}
