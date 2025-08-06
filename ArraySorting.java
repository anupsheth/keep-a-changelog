import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;

/**
 * Comprehensive Java Array Sorting Examples
 * Demonstrates various sorting techniques and algorithms
 */
public class ArraySorting {
    
    public static void main(String[] args) {
        System.out.println("=== Java Array Sorting Examples ===\n");
        
        // Example arrays for demonstration
        int[] intArray = {64, 34, 25, 12, 22, 11, 90};
        String[] stringArray = {"banana", "apple", "cherry", "date", "elderberry"};
        Integer[] integerArray = {5, 2, 8, 1, 9, 3};
        
        // 1. Built-in sorting methods
        demonstrateBuiltInSorting(intArray.clone(), stringArray.clone(), integerArray.clone());
        
        // 2. Custom sorting with Comparator
        demonstrateCustomSorting(integerArray.clone(), stringArray.clone());
        
        // 3. Manual sorting algorithms
        demonstrateSortingAlgorithms(intArray.clone());
        
        // 4. Sorting objects
        demonstrateObjectSorting();
    }
    
    /**
     * Demonstrates built-in Java sorting methods
     */
    public static void demonstrateBuiltInSorting(int[] intArray, String[] stringArray, Integer[] integerArray) {
        System.out.println("1. BUILT-IN SORTING METHODS");
        System.out.println("============================");
        
        // Sort primitive int array
        System.out.println("Original int array: " + Arrays.toString(intArray));
        Arrays.sort(intArray);
        System.out.println("Sorted int array: " + Arrays.toString(intArray));
        
        // Sort String array
        System.out.println("\nOriginal String array: " + Arrays.toString(stringArray));
        Arrays.sort(stringArray);
        System.out.println("Sorted String array: " + Arrays.toString(stringArray));
        
        // Sort Integer array (wrapper class)
        System.out.println("\nOriginal Integer array: " + Arrays.toString(integerArray));
        Arrays.sort(integerArray);
        System.out.println("Sorted Integer array: " + Arrays.toString(integerArray));
        
        // Sort in descending order using Collections.reverseOrder()
        Arrays.sort(integerArray, Collections.reverseOrder());
        System.out.println("Sorted Integer array (descending): " + Arrays.toString(integerArray));
        
        System.out.println();
    }
    
    /**
     * Demonstrates custom sorting using Comparator
     */
    public static void demonstrateCustomSorting(Integer[] integerArray, String[] stringArray) {
        System.out.println("2. CUSTOM SORTING WITH COMPARATOR");
        System.out.println("==================================");
        
        // Sort integers in descending order using lambda
        System.out.println("Original Integer array: " + Arrays.toString(integerArray));
        Arrays.sort(integerArray, (a, b) -> b.compareTo(a));
        System.out.println("Sorted (descending with lambda): " + Arrays.toString(integerArray));
        
        // Sort strings by length
        System.out.println("\nOriginal String array: " + Arrays.toString(stringArray));
        Arrays.sort(stringArray, Comparator.comparing(String::length));
        System.out.println("Sorted by length: " + Arrays.toString(stringArray));
        
        // Sort strings by length (descending), then alphabetically
        Arrays.sort(stringArray, Comparator.comparing(String::length).reversed().thenComparing(String::compareTo));
        System.out.println("Sorted by length (desc) then alphabetically: " + Arrays.toString(stringArray));
        
        System.out.println();
    }
    
    /**
     * Demonstrates manual sorting algorithms
     */
    public static void demonstrateSortingAlgorithms(int[] array) {
        System.out.println("3. MANUAL SORTING ALGORITHMS");
        System.out.println("=============================");
        
        // Bubble Sort
        int[] bubbleArray = array.clone();
        System.out.println("Original array: " + Arrays.toString(bubbleArray));
        bubbleSort(bubbleArray);
        System.out.println("Bubble Sort result: " + Arrays.toString(bubbleArray));
        
        // Selection Sort
        int[] selectionArray = array.clone();
        selectionSort(selectionArray);
        System.out.println("Selection Sort result: " + Arrays.toString(selectionArray));
        
        // Insertion Sort
        int[] insertionArray = array.clone();
        insertionSort(insertionArray);
        System.out.println("Insertion Sort result: " + Arrays.toString(insertionArray));
        
        // Quick Sort
        int[] quickArray = array.clone();
        quickSort(quickArray, 0, quickArray.length - 1);
        System.out.println("Quick Sort result: " + Arrays.toString(quickArray));
        
        // Merge Sort
        int[] mergeArray = array.clone();
        mergeSort(mergeArray, 0, mergeArray.length - 1);
        System.out.println("Merge Sort result: " + Arrays.toString(mergeArray));
        
        System.out.println();
    }
    
    /**
     * Demonstrates sorting custom objects
     */
    public static void demonstrateObjectSorting() {
        System.out.println("4. SORTING CUSTOM OBJECTS");
        System.out.println("==========================");
        
        List<Person> people = new ArrayList<>();
        people.add(new Person("John", 25));
        people.add(new Person("Alice", 30));
        people.add(new Person("Bob", 20));
        people.add(new Person("Carol", 35));
        
        System.out.println("Original list: " + people);
        
        // Sort by age
        people.sort(Comparator.comparing(Person::getAge));
        System.out.println("Sorted by age: " + people);
        
        // Sort by name
        people.sort(Comparator.comparing(Person::getName));
        System.out.println("Sorted by name: " + people);
        
        // Sort by age descending, then by name
        people.sort(Comparator.comparing(Person::getAge).reversed().thenComparing(Person::getName));
        System.out.println("Sorted by age (desc) then name: " + people);
        
        System.out.println();
    }
    
    // ============ SORTING ALGORITHM IMPLEMENTATIONS ============
    
    /**
     * Bubble Sort Algorithm
     * Time Complexity: O(n²)
     * Space Complexity: O(1)
     */
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap elements
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    
    /**
     * Selection Sort Algorithm
     * Time Complexity: O(n²)
     * Space Complexity: O(1)
     */
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            // Swap the found minimum element with the first element
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }
    
    /**
     * Insertion Sort Algorithm
     * Time Complexity: O(n²)
     * Space Complexity: O(1)
     */
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            
            // Move elements greater than key one position ahead
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }
    
    /**
     * Quick Sort Algorithm
     * Time Complexity: O(n log n) average, O(n²) worst case
     * Space Complexity: O(log n)
     */
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }
    
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);
        
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        
        return i + 1;
    }
    
    /**
     * Merge Sort Algorithm
     * Time Complexity: O(n log n)
     * Space Complexity: O(n)
     */
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }
    
    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        
        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];
        
        System.arraycopy(arr, left, leftArray, 0, n1);
        System.arraycopy(arr, mid + 1, rightArray, 0, n2);
        
        int i = 0, j = 0, k = left;
        
        while (i < n1 && j < n2) {
            if (leftArray[i] <= rightArray[j]) {
                arr[k] = leftArray[i];
                i++;
            } else {
                arr[k] = rightArray[j];
                j++;
            }
            k++;
        }
        
        while (i < n1) {
            arr[k] = leftArray[i];
            i++;
            k++;
        }
        
        while (j < n2) {
            arr[k] = rightArray[j];
            j++;
            k++;
        }
    }
}

/**
 * Simple Person class for demonstrating object sorting
 */
class Person {
    private String name;
    private int age;
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    @Override
    public String toString() {
        return name + "(" + age + ")";
    }
}