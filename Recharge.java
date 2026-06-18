import java.util.Scanner;

public class Recharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double wallet = 50000 ;
        double s = wallet ;

        System.out.println("-----------------Available Packs-----------------");
        System.out.println("1. 1 months 399/-");
        System.out.println("2. 2 months 480/-");
        System.out.println("3. 3 months 590/-");
        System.out.println("4. 4 months 680");
        
        System.out.println("Enter Your Choise 1,2,3,4:"); 
        int ch = sc.nextInt();
        switch (ch){
            case 1 :
                s = wallet-399 ;
            System.out.println("Recharge Done Amount Deducted (399/-)");
            break ;

            case 2 :
                s = wallet - 480 ;
                System.out.println("Recharge Done Amount Deducted (480/-)");
                break ;

                case 3 :
                    s = wallet - 590 ;
                    System.out.println("Recharge Done Amount Deducted (590/-)");
                    break ;

                    case 4 : 
                    s = wallet - 690 ;
                    System.out.println("Recharge Done Amount Deducted (690/-)");
                    break ;

                    default:
                        System.out.println("No More Packs Available "); 
                        return;

                    }
        System.out.println("Amount Left in Wallet : " + s);            
        sc.close();

    }
}