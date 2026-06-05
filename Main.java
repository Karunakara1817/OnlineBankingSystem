import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();
        TransactionDAO transactionDAO =
                new TransactionDAO();

        System.out.println("Username:");
        String username = sc.nextLine();

        System.out.println("Password:");
        String password = sc.nextLine();

        User user =
                userDAO.login(username,password);

        if(user == null) {
            System.out.println("Login Failed");
            return;
        }

        System.out.println("Welcome "
                + user.getUsername());

        while(true) {

            System.out.println("\n1.Check Balance");
            System.out.println("2.Transfer Funds");
            System.out.println("3.Exit");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    System.out.println(
                            "Balance: ₹" +
                            userDAO.getBalance(
                                    user.getUserId()));
                    break;

                case 2:

                    System.out.print(
                            "Receiver ID: ");
                    int receiver =
                            sc.nextInt();

                    System.out.print(
                            "Amount: ");
                    double amount =
                            sc.nextDouble();

                    boolean status =
                            transactionDAO.transferFunds(
                                    user.getUserId(),
                                    receiver,
                                    amount);

                    if(status)
                        System.out.println(
                                "Transfer Successful");
                    else
                        System.out.println(
                                "Transfer Failed");

                    break;

                case 3:
                    System.exit(0);
            }
        }
    }
}