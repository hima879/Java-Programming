package ARRAY;

public class Max {
    public static void main(String[] args){
        int[] arr = {1,4,23,9,24,0};
        System.out.println(max(arr));
        System.out.println(min(arr));
    }
     private static int max(int[] arr){
        int m = arr[0];
        for (int i = 1; i < arr.length; i++){
            if (m < arr[i]){
                m = arr[i];
            }
        }
         return m;
     }
    private static int min(int[] arr){
        int m = arr[0];
        for (int i = 1; i < arr.length; i++){
            if (m > arr[i]){
                m = arr[i];
            }
        }
        return m;
    }
}
