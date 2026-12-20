package Ch17OOPS;

class Account{
    //Data security
    private double balance;

    //Methods: public
    public double getBalance(double balance){
        //Withdrawing money

        return 0.0f;
    }

    //Methods: public
    public double setBalance(double balance){
        //Perform authentication
        boolean result = validate("sachin","sachin123");
        //Depositing money
        if (result == true){
            //Deposit money
            this.balance = this.balance + balance;
            System.out.println("Credited to the account.");
        } else {
            //Throw a meaningful message to user.
            System.out.println("Invalid username or password try again");
        }
        return 0.0f;
    }

    //Method: private
    private boolean validate(String username, String password){
        //Logic for authentication
        return username.equalsIgnoreCase("sachin") && password.equals("sachin123") ? true : false;
        //return true;
    }

}

public class testApp {
    public static void main(String[] args) {
        Account acc = new Account();
        acc.setBalance(1000.0);
    }
}
