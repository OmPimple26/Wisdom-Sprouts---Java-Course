import java.util.*;

public class Assignment4 {

    public static void main(String[] args) {

        // 1. Convert two arrays into HashMap
        int[] keys = {1, 2, 3, 4};
        String[] values = {"Java", "Python", "C++", "JavaScript"};

        HashMap<Integer, String> map1 = new HashMap<>();

        for (int i = 0; i < keys.length; i++) {
            map1.put(keys[i], values[i]);
        }

        System.out.println("1. Two Arrays to HashMap: " + map1);


        // 2. Store student names and marks
        HashMap<String, Integer> students = new HashMap<>();

        students.put("Om", 85);
        students.put("Rahul", 90);
        students.put("Amit", 75);
        students.put("Priya", 95);

        System.out.println("\n2. Student Records: " + students);


        // 3. Search student marks using name
        String searchName = "Om";

        if (students.containsKey(searchName)) {
            System.out.println("\n3. " + searchName + " Marks: "
                    + students.get(searchName));
        } else {
            System.out.println("\n3. Student not found");
        }


        // 4. Update student marks
        students.put("Om", 92);

        System.out.println("\n4. Updated Marks: " + students);


        // 5. Remove a student record
        students.remove("Rahul");

        System.out.println("\n5. After Removing Rahul: " + students);


        // 6. Display all students and marks
        System.out.println("\n6. All Students:");

        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " = "
                    + entry.getValue());
        }


        // 7. Find the highest marks
        int highest = Collections.max(students.values());

        System.out.println("\n7. Highest Marks: " + highest);


        // 8. Find the lowest marks
        int lowest = Collections.min(students.values());

        System.out.println("\n8. Lowest Marks: " + lowest);


        // 9. Count frequency of array elements
        int[] arr = {1, 2, 2, 3, 3, 3, 4, 4, 4, 4};

        HashMap<Integer, Integer> frequency = new HashMap<>();

        for (int num : arr) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        System.out.println("\n9. Element Frequency: " + frequency);


        // 10. Find duplicate array elements
        System.out.print("\n10. Duplicate Elements: ");

        for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.print(entry.getKey() + " ");
            }
        }


        // 11. Find unique elements in an array
        System.out.print("\n\n11. Unique Elements: ");

        for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.print(entry.getKey() + " ");
            }
        }


        // 12. Merge two arrays and count frequencies
        int[] arr1 = {1, 2, 3, 2};
        int[] arr2 = {3, 4, 5, 2};

        HashMap<Integer, Integer> mergedFrequency = new HashMap<>();

        for (int num : arr1) {
            mergedFrequency.put(num,
                    mergedFrequency.getOrDefault(num, 0) + 1);
        }

        for (int num : arr2) {
            mergedFrequency.put(num,
                    mergedFrequency.getOrDefault(num, 0) + 1);
        }

        System.out.println("\n\n12. Merged Array Frequencies: "
                + mergedFrequency);


        // 13. Find the first non-repeating element
        int[] arr3 = {4, 5, 1, 2, 1, 4, 5};

        HashMap<Integer, Integer> freq2 = new HashMap<>();

        for (int num : arr3) {
            freq2.put(num, freq2.getOrDefault(num, 0) + 1);
        }

        for (int num : arr3) {
            if (freq2.get(num) == 1) {
                System.out.println("\n13. First Non-Repeating Element: "
                        + num);
                break;
            }
        }


        // 14. Count frequency of each character in a string
        String str = "programming";

        HashMap<Character, Integer> charFrequency = new HashMap<>();

        for (char ch : str.toCharArray()) {
            charFrequency.put(ch,
                    charFrequency.getOrDefault(ch, 0) + 1);
        }

        System.out.println("\n14. Character Frequency: "
                + charFrequency);


        // 15. Find two most frequent numbers in an array
        int[] arr4 = {1, 2, 2, 3, 3, 3, 4, 4, 4, 4};

        HashMap<Integer, Integer> freq3 = new HashMap<>();

        for (int num : arr4) {
            freq3.put(num, freq3.getOrDefault(num, 0) + 1);
        }

        List<Map.Entry<Integer, Integer>> list =
                new ArrayList<>(freq3.entrySet());

        list.sort((a, b) ->
                b.getValue().compareTo(a.getValue()));

        System.out.println("\n15. Two Most Frequent Numbers:");

        for (int i = 0; i < Math.min(2, list.size()); i++) {
            System.out.println(list.get(i).getKey()
                    + " -> " + list.get(i).getValue());
        }


        // 16. Find common elements between two arrays
        int[] a = {1, 2, 3, 4, 5};
        int[] b = {3, 4, 5, 6, 7};

        HashSet<Integer> set = new HashSet<>();

        for (int num : a) {
            set.add(num);
        }

        System.out.print("\n16. Common Elements: ");

        HashSet<Integer> common = new HashSet<>();

        for (int num : b) {
            if (set.contains(num)) {
                common.add(num);
            }
        }

        System.out.println(common);


        // 17. Find pair whose sum equals target
        int[] arr5 = {2, 7, 11, 15};
        int target = 9;

        HashMap<Integer, Integer> pairMap = new HashMap<>();

        System.out.println("\n17. Pair with Target Sum:");

        boolean pairFound = false;

        for (int num : arr5) {
            int complement = target - num;

            if (pairMap.containsKey(complement)) {
                System.out.println(complement + " + " + num
                        + " = " + target);
                pairFound = true;
                break;
            }

            pairMap.put(num, 1);
        }

        if (!pairFound) {
            System.out.println("Pair not found");
        }


        // 18. Student Marks Management System
        HashMap<String, Integer> marks = new HashMap<>();

        marks.put("Om", 85);
        marks.put("Amit", 90);
        marks.put("Priya", 95);

        System.out.println("\n18. Student Management System");

        System.out.println("All Students: " + marks);

        // Add student
        marks.put("Rahul", 80);

        // Update marks
        marks.put("Om", 95);

        // Search student
        System.out.println("Om Marks: " + marks.get("Om"));

        // Remove student
        marks.remove("Amit");

        // Display all
        System.out.println("Final Student Records: " + marks);


        // 19. Product Inventory using HashMap
        HashMap<String, Integer> inventory = new HashMap<>();

        inventory.put("Laptop", 10);
        inventory.put("Mobile", 20);
        inventory.put("Keyboard", 15);

        System.out.println("\n19. Product Inventory");

        // Add product
        inventory.put("Mouse", 25);

        // Update product quantity
        inventory.put("Laptop", 8);

        // Search product
        String product = "Mobile";

        if (inventory.containsKey(product)) {
            System.out.println(product + " Quantity: "
                    + inventory.get(product));
        }

        // Remove product
        inventory.remove("Keyboard");

        // Display inventory
        System.out.println("Final Inventory: " + inventory);


        // 20. Employee ID and Employee Details Management
        HashMap<Integer, String> employees = new HashMap<>();

        // Add employees
        employees.put(101, "Om Pimple");
        employees.put(102, "Rahul Patil");
        employees.put(103, "Amit Sharma");

        System.out.println("\n20. Employee Management System");

        // Search employee
        int employeeId = 102;

        if (employees.containsKey(employeeId)) {
            System.out.println("Employee Found: "
                    + employees.get(employeeId));
        } else {
            System.out.println("Employee Not Found");
        }

        // Update employee details
        employees.put(102, "Rahul Deshmukh");

        // Remove employee
        employees.remove(103);

        // Display all employees
        System.out.println("All Employees:");

        for (Map.Entry<Integer, String> entry :
                employees.entrySet()) {

            System.out.println("ID: " + entry.getKey()
                    + ", Name: " + entry.getValue());
        }
    }
}
