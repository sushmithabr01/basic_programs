import java.util.Scanner;
public class ElectricityAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0, highest = 0, highestMonth = 0;
        for (int i = 1; i <= 6; i++) {
            System.out.print("Enter units for month " + i + ": ");
            int units = sc.nextInt();
            total += units;
            if (i == 1 || units > highest) {
                highest = units;
                highestMonth = i;
            }
        }
        System.out.println("Total Consumption: " + total);
        System.out.println("Average Consumption: " + total / 6.0);
        System.out.println("Highest Consumption: " + highest);
        System.out.println("Highest Month: " + highestMonth);
        sc.close();
    }
}
