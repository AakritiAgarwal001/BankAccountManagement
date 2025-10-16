class BankAccount {
    private String name;
    private int accountNo;
    private double balance;

    public BankAccount(String name, int accountNo, double balance){
        this.name=name;
        this.accountNo=accountNo;
        this.balance=balance;
    }

    public void deposit(double amount){
        balance+=amount;
        System.out.println("Amount deposited. Current balance: "+balance);
    }

    public void withdraw(double amount){
        if(amount>balance) System.out.println("Insufficient balance!");
        else { balance-=amount; System.out.println("Amount withdrawn. Current balance: "+balance); }
    }

    public void display(){
        System.out.println("Account No: "+accountNo+"\nName: "+name+"\nBalance: "+balance);
    }
}
