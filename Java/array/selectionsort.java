//Selection Sort ascending order 
public class selectionsort {
    public static void main(String[] args) {
        int arr[] = {30, 40, 10, 60, 50};

        for(int i=0; i<arr.length-1; i++){
            int minindex = i;
            for(int j=i+1; j<arr.length; j++){
                if(arr[j]<arr[minindex]){
                    minindex = j;
                }
            }
            int swap = arr[i];
            arr[i] = arr[minindex];
            arr[minindex] = swap;
        }
        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
