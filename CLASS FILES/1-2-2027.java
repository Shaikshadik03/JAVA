// Write a Java program to calculate the Simple interest and the total amount 

import java.util.Scanner;

class Si{
    public static void main(String args[]){
        int principal_amount ; double time , rate_of_intrest, si, total;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principle Amount : ");
        principal_amount = sc.nextInt();

        System.out.print("Enter Time (in Years) : ");
        time = sc.nextDouble();

        System.out.print("Enter intrest : ");
        rate_of_intrest = sc.nextDouble();

      

        si = (principal_amount * time *rate_of_intrest)/100;

        System.out.println("Intrest for "+ principal_amount + " in " + time +" Years " +" is "+si);


        total = si + principal_amount;
        System.out.println("Total Amount : "+ total);


        sc.close();


    }
}