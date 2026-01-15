import java.util.Scanner;

public class FindElementIndex {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter number to search: ");
        int d = sc.nextInt();

        int index = -1;

        for (int i = 0; i < n; i++) {
            if (a[i] == d) {
                index = i;
                break;
            }
        }

        System.out.println(index);
    }
}
