import java.util.Arrays;
import java.util.Scanner;

public class Assignment3 {

    static Scanner sc = new Scanner(System.in);

    // 1. Accept 10 numbers and display them
    static int[] acceptArray() {
        int[] arr = new int[10];

        System.out.println("Enter 10 numbers:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        return arr;
    }

    // 2. Calculate sum of all elements
    static void sum(int[] arr) {
        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        System.out.println("Sum = " + sum);
    }

    // 3. Calculate average
    static void average(int[] arr) {
        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        double avg = (double) sum / arr.length;
        System.out.println("Average = " + avg);
    }

    // 4. Find largest element
    static void largest(int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Largest = " + max);
    }

    // 5. Find smallest element
    static void smallest(int[] arr) {
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("Smallest = " + min);
    }

    // 6. Count even and odd numbers
    static void evenOdd(int[] arr) {
        int even = 0, odd = 0;

        for (int num : arr) {
            if (num % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("Even = " + even);
        System.out.println("Odd = " + odd);
    }

    // 7. Count positive, negative and zero values
    static void positiveNegativeZero(int[] arr) {
        int positive = 0, negative = 0, zero = 0;

        for (int num : arr) {
            if (num > 0) {
                positive++;
            } else if (num < 0) {
                negative++;
            } else {
                zero++;
            }
        }

        System.out.println("Positive = " + positive);
        System.out.println("Negative = " + negative);
        System.out.println("Zero = " + zero);
    }

    // 8. Print array in reverse order
    static void reverse(int[] arr) {
        System.out.println("Reverse array:");

        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    // 9. Search for an element
    static void search(int[] arr) {
        System.out.print("Enter number to search: ");
        int key = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                System.out.println("Element found at index " + i);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Element not found");
        }
    }

    // 10. Find second largest distinct element
    static void secondLargest(int[] arr) {
        int max = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > max) {
                second = max;
                max = num;
            } else if (num < max && num > second) {
                second = num;
            }
        }

        if (second == Integer.MIN_VALUE) {
            System.out.println("Second largest distinct element not found");
        } else {
            System.out.println("Second largest = " + second);
        }
    }

    // 11. Find second smallest distinct element
    static void secondSmallest(int[] arr) {
        int min = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for (int num : arr) {
            if (num < min) {
                second = min;
                min = num;
            } else if (num > min && num < second) {
                second = num;
            }
        }

        if (second == Integer.MAX_VALUE) {
            System.out.println("Second smallest distinct element not found");
        } else {
            System.out.println("Second smallest = " + second);
        }
    }

    // 12. Count frequency of a given number
    static void frequency(int[] arr) {
        System.out.print("Enter number: ");
        int key = sc.nextInt();

        int count = 0;

        for (int num : arr) {
            if (num == key) {
                count++;
            }
        }

        System.out.println("Frequency = " + count);
    }

    // 13. Copy one array into another
    static void copyArray(int[] arr) {
        int[] copy = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            copy[i] = arr[i];
        }

        System.out.println("Copied array: " + Arrays.toString(copy));
    }

    // 14. Merge two arrays
    static void mergeArrays(int[] arr) {
        System.out.println("Enter size of second array:");
        int n = sc.nextInt();

        int[] second = new int[n];

        System.out.println("Enter second array elements:");
        for (int i = 0; i < n; i++) {
            second[i] = sc.nextInt();
        }

        int[] merged = new int[arr.length + second.length];

        for (int i = 0; i < arr.length; i++) {
            merged[i] = arr[i];
        }

        for (int i = 0; i < second.length; i++) {
            merged[arr.length + i] = second[i];
        }

        System.out.println("Merged array: " + Arrays.toString(merged));
    }

    // 15. Find duplicate elements
    static void findDuplicates(int[] arr) {
        System.out.println("Duplicate elements:");

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            boolean alreadyPrinted = false;

            for (int k = 0; k < i; k++) {
                if (arr[k] == arr[i]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (alreadyPrinted) {
                continue;
            }

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.print(arr[i] + " ");
                    found = true;
                    break;
                }
            }
        }

        if (!found) {
            System.out.print("No duplicates found");
        }

        System.out.println();
    }

    // 16. Remove duplicates into a new array
    static void removeDuplicates(int[] arr) {
        int[] temp = new int[arr.length];
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            boolean duplicate = false;

            for (int j = 0; j < count; j++) {
                if (arr[i] == temp[j]) {
                    duplicate = true;
                    break;
                }
            }

            if (!duplicate) {
                temp[count] = arr[i];
                count++;
            }
        }

        int[] result = Arrays.copyOf(temp, count);

        System.out.println("Array without duplicates: "
                + Arrays.toString(result));
    }

    // 17. Sort array in ascending order
    static void ascending(int[] arr) {
        int[] a = arr.clone();

        for (int i = 0; i < a.length - 1; i++) {
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }

        System.out.println("Ascending: " + Arrays.toString(a));
    }

    // 18. Sort array in descending order
    static void descending(int[] arr) {
        int[] a = arr.clone();

        for (int i = 0; i < a.length - 1; i++) {
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] < a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }

        System.out.println("Descending: " + Arrays.toString(a));
    }

    // 19. Find common elements between two arrays
    static void commonElements(int[] arr) {
        System.out.println("Enter size of second array:");
        int n = sc.nextInt();

        int[] second = new int[n];

        System.out.println("Enter second array:");
        for (int i = 0; i < n; i++) {
            second[i] = sc.nextInt();
        }

        System.out.println("Common elements:");

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            boolean exists = false;
            boolean alreadyPrinted = false;

            for (int k = 0; k < i; k++) {
                if (arr[k] == arr[i]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (alreadyPrinted) {
                continue;
            }

            for (int j = 0; j < second.length; j++) {
                if (arr[i] == second[j]) {
                    exists = true;
                    break;
                }
            }

            if (exists) {
                System.out.print(arr[i] + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.print("No common elements");
        }

        System.out.println();
    }

    // 20. Move all zeros to the end
    static void moveZeros(int[] arr) {
        int[] a = arr.clone();
        int index = 0;

        for (int num : a) {
            if (num != 0) {
                a[index] = num;
                index++;
            }
        }

        while (index < a.length) {
            a[index] = 0;
            index++;
        }

        System.out.println("After moving zeros: "
                + Arrays.toString(a));
    }

    // 21. Rotate array to the left by one position
    static void rotateLeft(int[] arr) {
        int[] a = arr.clone();

        int first = a[0];

        for (int i = 0; i < a.length - 1; i++) {
            a[i] = a[i + 1];
        }

        a[a.length - 1] = first;

        System.out.println("Left rotation: " + Arrays.toString(a));
    }

    // 22. Rotate array to the right by one position
    static void rotateRight(int[] arr) {
        int[] a = arr.clone();

        int last = a[a.length - 1];

        for (int i = a.length - 1; i > 0; i--) {
            a[i] = a[i - 1];
        }

        a[0] = last;

        System.out.println("Right rotation: " + Arrays.toString(a));
    }

    // 23. Find missing number in a sequence (1 to n)
    static void missingNumber(int[] arr) {
        int n = arr.length + 1;

        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int num : arr) {
            actualSum += num;
        }

        System.out.println("Missing number = "
                + (expectedSum - actualSum));
    }

    // 24. Find pairs whose sum equals a target
    static void pairSum(int[] arr) {
        System.out.print("Enter target sum: ");
        int target = sc.nextInt();

        System.out.println("Pairs:");

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println(arr[i] + " + "
                            + arr[j] + " = " + target);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No pairs found");
        }
    }

    // Main method
    public static void main(String[] args) {

        int[] arr = acceptArray();

        System.out.println("Original Array: "
                + Arrays.toString(arr));

        sum(arr);                    // 2
        average(arr);                // 3
        largest(arr);                // 4
        smallest(arr);               // 5
        evenOdd(arr);                // 6
        positiveNegativeZero(arr);   // 7
        reverse(arr);                // 8
        search(arr);                 // 9
        secondLargest(arr);          // 10
        secondSmallest(arr);         // 11
        frequency(arr);              // 12
        copyArray(arr);              // 13
        mergeArrays(arr);            // 14
        findDuplicates(arr);         // 15
        removeDuplicates(arr);      // 16
        ascending(arr);              // 17
        descending(arr);             // 18
        commonElements(arr);         // 19
        moveZeros(arr);              // 20
        rotateLeft(arr);             // 21
        rotateRight(arr);            // 22
        missingNumber(arr);          // 23
        pairSum(arr);                // 24

        sc.close();
    }
}
