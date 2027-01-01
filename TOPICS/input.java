// import scanner

import java.util.Scanner;

class Input{
    public static void main(String[] args){

        int a,b ;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter A value : ");
        a = sc.nextInt();

        System.out.print("Enter B value : ");
        b = sc.nextInt();

        int c = a + b ;

        System.out.print("Addition of A & B : "+c);

        sc.close();




    }
}