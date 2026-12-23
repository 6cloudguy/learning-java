import java.util.*;

class Acc{
    private double bal;

    Acc(){
        bal=500;
    }

    double getbal(){
        return bal;
    }

    void dep(double bal){
        if(bal>0){
            this.bal=this.bal+bal;
        }else{
            System.out.println("Cant deposit negative balance!!");
        }
    }
    void wdw(double bal){
        if(bal<0){
            System.out.println("Cant withdraw negative balance!!");
        }else if(this.bal>=bal){
            this.bal=this.bal-bal;
        }else{
            System.out.println("Insufficient balance!!");
        }
    }
}
public class bank{
    public static void main(String as[]){
        Scanner sc=new Scanner(System.in);
        int i=1;
        double amt;
        Acc ac=new Acc();
        while(i!=4){
            System.out.print("\n________\n\n1-Check bal\n2-Withdraw\n3-Deposit\n4-Exit\nEnter op: ");
            i=sc.nextInt();
            switch(i){
                case 1: System.out.print("Balance: "+ac.getbal());break;
                case 2: System.out.print("Enter amount: ");
                        ac.wdw(sc.nextDouble());
                        break;
                case 3: System.out.print("Enter amount: ");
                        ac.dep(sc.nextDouble());
                        break; 
                default: break;
            }
        }
    }
}