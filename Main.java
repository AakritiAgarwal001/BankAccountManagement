import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Name: "); String name = sc.nextLine();
        System.out.print("Enter Account No: "); int acc = sc.nextInt();
        System.out.print("Enter initial balance: "); double bal = sc.nextDouble();

        BankAccount account = new BankAccount(name, acc, bal);
        int choice;
        do{
            System.out.println("\n1. Deposit  2. Withdraw  3. Display  4. Exit");
            System.out.print("Enter choice: "); choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.print("Enter deposit amount: "); account.deposit(sc.nextDouble()); break;
                case 2:
                    System.out.print("Enter withdraw amount: "); account.withdraw(sc.nextDouble()); break;
                case 3:
                    account.display(); break;
                case 4:
                    System.out.println("Exiting..."); break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while(choice!=4);
        sc.close();
    }
}
