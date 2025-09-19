//Imports a Scanner on a code
import java.util.Scanner;

//Initiates the class
class Main {
    public static void main(String[] args) {
        
        //Initiates and declares the Scanner with the variable named input
        Scanner input = new Scanner(System.in); 
        
        //Declares the message is inputted into a variable uses input.nextLine()
        System.out.print("Enter Customer Name: " );
        String FirstName = input.nextLine();
        
        //Declares the message is inputted into a variable with decimal place uses input.nextDouble()
        System.out.print("Enter  price of item 1: ");
        double PriceItem1 = input.nextDouble();
        
        //Declares the message is inputted into a variable with a integer uses input.nextInt()
        System.out.print("Enter quantity of item 1: ");
        int QuantityItem1 = input.nextInt();
        
        //Declares the message is inputted into a variable with decimal place uses input.nextDouble()
        System.out.print("Enter price of item 2: ");
        double PriceItem2 = input.nextDouble();
        
        //Declares the message is inputted into a variable with a integer uses input.nextInt()
        System.out.print("Enter quantity of item 2: ");
        int QuantityItem2 = input.nextInt();
        
        //Declares the message is inputted into a variable with decimal place uses input.nextDouble()
        System.out.print("Enter price of item 3: ");
        double PriceItem3 = input.nextDouble();
        
        //Declares the message is inputted into a variable with a integer uses input.nextInt()
        System.out.print("Enter quantity of item 3: ");
        int QuantityItem3 = input.nextInt();
        
        //Declares the message is inputted into a variable with decimal place uses input.nextDouble()
        System.out.print("Enter cash given by customer: ");
        double CashGiven = input.nextDouble();
        
        //Declares the variable named PriceQuantity equals to PriceItem1 multiply to QuantityItem1
        double PriceQuantity1 = (PriceItem1 * QuantityItem1);
        
        //Declares the variable named PriceQuantity equals to PriceItem2 multiply to QuantityItem2
        double PriceQuantity2 = (PriceItem2 * QuantityItem2);
        
        //Declares the variable named PriceQuantity equals to PriceItem3 multiply to QuantityItem3
        double PriceQuantity3 = (PriceItem3 * QuantityItem3);
        
        //Declares the variable named SubTotal equals to the total of PriceQuantity1, PriceQuantity2, and PriceQuantity3
        double SubTotal = (PriceQuantity1 + PriceQuantity2 + PriceQuantity3);
        
        //Declares the variable named Vat, along with a given number
        double Vat = (SubTotal * 0.12);
        
        //Declares the variable named Total, adds the two previous values together
        double Total = (SubTotal + Vat);
        
        //Declares the variable named Vat, substacts the two previous values together
        double Change = (CashGiven - Total);
        
        //Print for extra whitespace
        System.out.println("          ");
        
        //Print out the start of the receipt, Print out and read the variable FirstName, Print out dashes, Print out and read the variable PriceQuantity1 and PriceQuantity2 and PriceQuantity3, Print out dashes, Print out and reads the variable Subtotal,Print out and reads the variable VAT (12%), Print out and reads the variable TOTAL, Print out and reads the variable Cash, Print out and reads the variable Change, Print out the end of the receipt.
        System.out.println("======= GROCERY RECEIPT =======");
        System.out.println("Customer Name: " + FirstName);
        System.out.println("--------------------------------");
        System.out.println("Item 1: " + PriceQuantity1);
        System.out.println("Item 2: " +  PriceQuantity2);
        System.out.println("Item 3: " + PriceQuantity3);
        System.out.println("--------------------------------");
        System.out.println("Subtotal: " + SubTotal);
        System.out.println("VAT (12%): " + Vat);
        System.out.println("TOTAL: " + Total);
        System.out.println("Cash: " + CashGiven);
        System.out.println("Change: " + Change);
        System.out.println("========== THANK YOU! ==========");
        
        
        //Closed the Scanner
        input.close();
        
    }
}