import java.util.Scanner;
public class Twosum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[4];
        int target = 9;
        System.out.println("Enter 4 numbers:");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] + a[j] == target) {
                    System.out.println("Position: " + i + " and " + j);
                }
            }
        }
        sc.close();
    }
}
