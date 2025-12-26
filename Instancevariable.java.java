class Bank {
    String bankName;
    String accountHolder;
    long accountNumber;
    String accountType;
    double balance;
    Bank(String bankName, String accountHolder,
         long accountNumber, String accountType, double balance) {
        this.bankName = bankName;
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    public static void main(String[] args){
        Bank b = new Bank("SBI","Yuavshree",123456789,"Business account",7000.05);
        System.out.println("Bank Name: "+ b.bankName);
        System.out.println("Account Holder: "+ b.accountHolder);
        System.out.println("Account Number: "+ b.accountNumber);
        System.out.println("Account Type: "+ b.accountType);
        System.out.println("Balance: "+ b.balance);
    }
}
