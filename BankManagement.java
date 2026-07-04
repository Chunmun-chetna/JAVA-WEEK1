import java.util.Scanner;
public class BankManagement{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double balance=0;
        int choice;
       
        
        do{
            System.out.println("\n----BANK MANAGEMENT SYSTEM----");
            System.out.println("1.Deposit");
            System.out.println("2.Withdraw");
            System.out.println("3.Check Balance");
            System.out.println("4.Exit");
            System.out.print("Enter your choice:");

            choice=sc.nextInt();

             

            switch(choice){
                case 1:System.out.print("Enter amount to deposit:");
                double deposit=sc.nextDouble();
                
                if(deposit>0){
                    balance=balance+deposit;
                    System.out.println("Deposited Successfully!");

                }else{
                    System.out.println("Invalid amount!");
                }
                break;

                case 2:System.out.println("Enter amount to withdraw:");
                double withdraw=sc.nextDouble();

                if(withdraw>0 && withdraw<=balance){
                    balance=balance-withdraw;
                    System.out.println("Withdrawal Successful:");
                }else{
                    System.out.println("Insufficient Balance or Invalid Amount!");
                }
                break;

                case 3:System.out.println("Current balance:$"+ balance);
                break;

                case 4:System.out.println("Thank you for using our Bank System!");
                break;

                default:System.out.println("Invalid choice!Please try again.");
            }
            

        }while(choice !=4);
        sc.close();

    }
}
