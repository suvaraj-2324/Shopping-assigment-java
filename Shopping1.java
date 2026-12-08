import java.util.*;

class Shopping1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int budget = 5000;
        int total = 0;

        while (total < budget) {

            System.out.println("Enter product name:");
            String name = sc.next();

            System.out.println("Enter product price:");
            int price = sc.nextInt();

            total = total + price;

            System.out.println("Product: " + name);
            System.out.println("Total amount: " + total);
        }

        if (total > budget) {
            System.out.println("Balance amount: " + (total - budget));
        }
        else {
            System.out.println("Purchase Successful");
        }
    }
}