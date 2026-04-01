import java.util.*;
class BankAccount{
    Scanner s1 = new Scanner(System.in);
    private String cname, actype, acno;
    private int bal;
    public String genAcno(){
        Random r1 = new Random();
        int a = r1.nextInt(1, 9);
        int b = r1.nextInt(1, 9);
        int c = r1.nextInt(1, 9);
        int d = r1.nextInt(1, 9);
        String acno="HDFC"+a+""+b+""+c+""+d;
		return acno;
    }
    public void setBalance() {
        if (actype.equalsIgnoreCase("Saving")) {
            bal = 5000;
        } else if (actype.equalsIgnoreCase("Current")) {
            bal = 10000;
        } else {
            bal = 15000;
        }
    }
    public void getOpenAccount() {
        acno = genAcno();
        System.out.println("Generated Account No: " + acno);
        System.out.println("Enter Customer name:");
        cname = s1.next();
        System.out.println("Enter Account type:");
        actype = s1.next();
        setBalance();
    }
    public void getEnquiry() {
        System.out.println("-----------Customer Details-------------");
        System.out.println("Account number: " + acno);
        System.out.println("Name: " + cname);
        System.out.println("Account type: " + actype);
        System.out.println("Balance: " + bal);
    }
    public void deposit() {
        System.out.println("Enter deposit amount:");
        int dpt = s1.nextInt();
        bal += dpt;
        System.out.println("Updated balance: " + bal);
    }
    public void withdrawal() {
        System.out.println("Enter withdrawal amount:");
        int amt = s1.nextInt();
        if (bal >= amt) {
            bal -= amt;
            System.out.println("Withdrawal successful. Balance: " + bal);
        } else {
            System.out.println("Insufficient balance");
        }
    }
    public String getAcno() {
        return acno;
    }
}
class MultiUserBankArraylist{
    public static void main(String[] args) {
        Scanner s1=new Scanner(System.in);
        ArrayList cust = new ArrayList();

        int k;
        do {
            System.out.println("--------------Main Menu--------------");
            System.out.println("1. Open Account");
            System.out.println("2. Account Enquiry");
            System.out.println("3. Deposit money");
            System.out.println("4. Withdrawal Money");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Exit");
            System.out.println("Enter your choice:");
            int ch = s1.nextInt();
            switch (ch){
                case 1:
                    BankAccount bb = new BankAccount();
                    bb.getOpenAccount();
                    cust.add(bb);
                    break;
                case 2:
                    int f = 0;
                    System.out.println("Enter account number:");
                    String acno = s1.next();
                    for (Object ob :cust) {
						BankAccount b1=(BankAccount)ob;
                        if (b1.getAcno().equalsIgnoreCase(acno)) {
                            f=1;
                            b1.getEnquiry();
                        }
                    }
                    if (f==0) {
                        System.out.println("Account not found");
                    }
                    break;
                case 3:
                    f = 0;
                    System.out.println("Enter account number:");
                    acno = s1.next();

                    for (Object ob : cust) {
                        BankAccount b1=(BankAccount)ob;
						if (b1.getAcno().equalsIgnoreCase(acno)) {
                            f = 1;
                            b1.deposit();
                        }
                    }
                    if (f == 0) {
                        System.out.println("Account not found");
                    }
                    break;
                case 4:
                    f = 0;
                    System.out.println("Enter account number:");
                    acno = s1.next();
                    for (Object ob : cust) {
                        BankAccount b1=(BankAccount)ob;
					    if (b1.getAcno().equalsIgnoreCase(acno)) {
                            f = 1;
                            b1.withdrawal();
                        }
                    }
                    if (f==0){
                        System.out.println("Account not found");
                    }
                    break;
                case 5:
                    System.out.println("----- All Account Details -----");
                    for (Object ob : cust) {
                        BankAccount b1=(BankAccount)ob;
					    b1.getEnquiry();
                        System.out.println("--------------------------------");
                    }
                case 6:
                    System.out.println("customer not found");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
            System.out.println("Do you want to continue....Press (0) for NO");
            k = s1.nextInt();
        } while (k != 0);
    }
}