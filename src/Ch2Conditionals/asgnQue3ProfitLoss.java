package Ch2Conditionals;

import java.util.Scanner;

public class asgnQue3ProfitLoss {
    public static void main(String[] args) {
        //Q.3. Design a Java program that calculates and prints whether a transaction results in a profit, loss, or break-even based on the cost price and selling price.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter cost price: ");
        float cost = sc.nextFloat();
        System.out.print("Enter selling price: ");
        float sell = sc.nextFloat();
        if(sell > cost){
            System.out.println("The transaction is a profit.");
        } else if (cost > sell) {
            System.out.println("The transaction is a loss.");
        } else {
            System.out.println("The trasaction is a break-even.");
        }
    }
}
