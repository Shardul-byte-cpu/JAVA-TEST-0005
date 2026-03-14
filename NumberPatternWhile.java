import java.util.Scanner;

public class NumberPatternWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows:");
        int totalRows = sc.nextInt(); 
        System.out.println("Enter the starting number:");
        int num = sc.nextInt();
        int row = 1;
        while (row <= totalRows) {
            int count = 1;
            while (count <= row) {
                System.out.print(num + " ");
                num++;
                count++;
            }
            System.out.println();
            row++;
        }
        sc.close();
    }
}
