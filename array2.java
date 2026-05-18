public class array2 {
    public static void main(String[] args) {
        int[] arr = {2,5,4,6,7,6,8,9,0};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum=sum+arr[i];
            }
            int avg = sum/arr.length;
        System.out.println("Sum of array elements: " + sum );
        System.out.println("Average of array elements: " + avg);
    }
    
}
