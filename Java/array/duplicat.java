//Array ke duplicate elements find karna
public class duplicat {
public static void main(String[] args) {
    int arr[] = {10,20,30,20,30,50,60,50};

    for(int i=0; i<arr.length; i++){
        for(int j=i+1; j<arr.length; j++){
            if(arr[i]==arr[j]){
                System.out.println("Duplicate No. : "+arr[i]);
               }
            }
        }
    }    
}
