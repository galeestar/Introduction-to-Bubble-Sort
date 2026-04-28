//1. Start
//2. Take an array of elements
//3. Repeat for (n - 1) passes:
// a. Compare the first element with the next element
// b. If the first element is greater, swap them
// c. Move to the next pair
//4. After each pass, the largest element moves to the end
//5. Repeat until the array is sorted
//6. Stop
public class BubbleSortExample {
    
// Method to perform Bubble Sort
public static void bubbleSort(int[] arr) {
    int n = arr.length;
    
    for (int i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - i -1; j++) {
            
            // Compare adjacent elements
            if (arr[j] > arr[j + 1]) {
                // Swap them
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
}

// Method to print array
public static void printArray(int[] arr) {
    for (int num : arr) {
        System.out.println(num + " ");
    }
    System.out.println();
}

public static void main(String[] args) {
    int[] numbers = {5, 2, 9, 1, 5, 6};
    
    System.out.println("Original array: ");
    printArray(numbers);
    
    bubbleSort(numbers);
    
    System.out.println("Sorted Array");
    printArray(numbers);
}

}
