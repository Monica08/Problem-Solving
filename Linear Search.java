Linear Search 


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input array size
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        // Create array
        int[] arr = new int[n];

        // Input array elements
        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input element to search
        System.out.print("Enter the element to search: ");
        int element = sc.nextInt();

        boolean found = false;

        // Linear Search
        for (int i = 0; i < n; i++) {
            if (arr[i] == element) {
                System.out.println("Element found at index: " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Element not found");
        }

        sc.close();
    }
}



(or)


public class Main {
    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5,6,66,7,8,88,7};

        boolean flag = false;
        int element = 88;

        for (int i = 0; i < arr.length; i++) {
            if (element == arr[i]) {
                System.out.println("Element found at index: " + i);
                flag = true;
                break;
            }
        }

        if (flag == false) {
            System.out.println("Element is not found");
        }
    }
}