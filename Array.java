public class Array {
    public static void main(String[] args) {
        int[] arr = new int[5];

        // Insert elements
        for(int i = 0; i < arr.length; i++) {
            arr[i] = (i+1) * 10;  // Example values
        }

        // Display elements
        System.out.println("Array Elements:");
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
