// This is also an example of an encapsulation


import java.util.*;
class bank{
    private double bal;
    private int pass;
    public void deposite(double money){
        Scanner sc=new Scanner(System.in);
        pass=sc.nextInt();
        if(pass==123){
            bal=bal+money;
            System.out.println("Deposited money: "+ money);
            System.out.println("Total balance: "+ bal);
        }else{
            System.out.println("Invalide pass.....");
        }

    }public void withdrawl(double money){
        Scanner sc=new Scanner(System.in);
        pass=sc.nextInt();
        if(pass==123){
            bal=bal-money;
            System.out.println("Deposited money: "+ money);
            System.out.println("Total balance: "+ bal);
        }else{
            System.out.println("Invalide pass.....");
        }


    }public void check_bal(double money){
        Scanner sc=new Scanner(System.in);
        pass=sc.nextInt();
        if(pass==123){
            System.out.println("your balance is: "+bal);
        }

    }
}




public class banking {
    public static void main(String[] args) {
        bank b=new bank();
        int choice;
        System.out.println("1. Deposite money: ");
        System.out.println("2. Withdrawl money: ");
        System.out.println("3. Check balance: ");
        Scanner s=new Scanner(System.in);
        choice=s.nextInt();
        switch(choice){

            case 1: b.deposite(1000);
            break;
            case 2: b.withdrawl(5000);
            break;
            case 3: b.check_bal(10000);
            break;
        default:
            System.out.println("Invalide choice: ");
        }

    }
    
}
