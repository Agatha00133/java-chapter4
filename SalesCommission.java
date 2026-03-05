public class SalesCommission {

    public static void main(String[] args) {
   Scanner input = new Scanner(System.in);

        System.out.println("Enter item values sold (enter -1 to finish):");
        double itemValuesSold = input.nextDouble();

        double totalSales = 0.0;

       while (true) {
            System.out.print("Enter item value: ");
            double itemValue = input.nextDouble();

            if (itemValue == -1) {
                break;
            }

            totalSales += itemValue;
        }

      
        double earnings = 200 + (0.09 * totalSales);

  
        System.out.printf("\nTotal Sales: $%.2f%n", totalSales);
        System.out.printf("Weekly Earnings: $%.2f%n", earnings);

    
    }
}
