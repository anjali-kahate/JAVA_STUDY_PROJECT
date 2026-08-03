package Daily_Program.Day2;

import java.util.Scanner;

public class CreateSimpleCalculatorUsingSwitch {
    public static void main(String[] args) {
        menu();
        calculation();
       
        // int n;
        // Scanner sc=new Scanner(System.in);
        // System.out.print("Enter Number = ");
        // n=sc.nextInt();

        // switch (n) {
        //     case 1:
        //         int n1,n2;
        //         Scanner sc1=new Scanner(System.in);
        //         System.out.println("Enter First Number=");
        //         n1=sc1.nextInt();
        //         System.out.println("Enter Secand Number=");
        //         n2=sc1.nextInt();
        //         // addition(n2, n2);
        //         int n3;
        //         n3=n1+n2;
        //         System.out.println("Addition of Two Number is "+n3);
        //         break;
        //     case 2:
        //         int n4,n5;
        //         Scanner sc2=new Scanner(System.in);
        //         System.out.println("Enter First Number=");
        //         n1=sc2.nextInt();
        //         System.out.println("Enter Secand Number=");
        //         n2=sc2.nextInt();
        //         int n6;
        //         n6=n1-n2;
        //         System.out.println("Subtraction of Two Number is "+n6);
        //         break;
        //     case 3:
        //         int n7,n8;
        //         Scanner sc3=new Scanner(System.in);
        //         System.out.println("Enter First Number=");
        //         n7=sc3.nextInt();
        //         System.out.println("Enter Secand Number=");
        //         n8=sc3.nextInt();
        //         int n9;
        //         n9=n7*n8;
        //         System.out.println("Subtraction of Two Number is "+n9);
        //         break;
        //     case 4:
        //         int m,l;
        //         Scanner sc4=new Scanner(System.in);
        //         System.out.println("Enter First Number=");
        //         m=sc4.nextInt();
        //         System.out.println("Enter Secand Number=");
        //         l=sc4.nextInt();
        //         int h;
        //         h=m%l;
        //         System.out.println("Subtraction of Two Number is "+h);
        //         break;
        //         case 5:
                   
        //         break;
        //     default:
        //         throw new AssertionError();
        //         // menu();
        // }
        menu();
        }
        public static void calculation(){
        int n;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number = ");
        n=sc.nextInt();

        switch (n) {
            case 1:
                int n1,n2;
                Scanner sc1=new Scanner(System.in);
                System.out.println("Enter First Number=");
                n1=sc1.nextInt();
                System.out.println("Enter Secand Number=");
                n2=sc1.nextInt();
                // addition(n2, n2);
                int n3;
                n3=n1+n2;
                System.out.println("Addition of Two Number is "+n3);
                break;
            case 2:
                int n4,n5;
                Scanner sc2=new Scanner(System.in);
                System.out.println("Enter First Number=");
                n1=sc2.nextInt();
                System.out.println("Enter Secand Number=");
                n2=sc2.nextInt();
                int n6;
                n6=n1-n2;
                System.out.println("Subtraction of Two Number is "+n6);
                break;
            case 3:
                int n7,n8;
                Scanner sc3=new Scanner(System.in);
                System.out.println("Enter First Number=");
                n7=sc3.nextInt();
                System.out.println("Enter Secand Number=");
                n8=sc3.nextInt();
                int n9;
                n9=n7*n8;
                System.out.println("Subtraction of Two Number is "+n9);
                break;
            case 4:
                int m,l;
                Scanner sc4=new Scanner(System.in);
                System.out.println("Enter First Number=");
                m=sc4.nextInt();
                System.out.println("Enter Secand Number=");
                l=sc4.nextInt();
                int h;
                h=m%l;
                System.out.println("Subtraction of Two Number is "+h);
                break;
                case 5:
                   
                break;
            default:
                throw new AssertionError();
                // menu();
        }
        }
        public static void menu(){
        System.out.println("********** Calculator ***********");
        System.out.println("1] Addition");
        System.out.println("2] Subtraction");
        System.out.println("3] Multiplication");
        System.out.println("4] Devision");
        System.out.println("5] Exit");
        }
        
        
    }
