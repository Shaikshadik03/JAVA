// // Write a Java program to calculate the Simple interest and the total amount 

// import java.util.Scanner;

// class Si{
//     public static void main(String args[]){
//         int principal_amount ; double time , rate_of_intrest, si, total;

//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter Principle Amount : ");
//         principal_amount = sc.nextInt();

//         System.out.print("Enter Time (in Years) : ");
//         time = sc.nextDouble();

//         System.out.print("Enter intrest : ");
//         rate_of_intrest = sc.nextDouble();

      

//         si = (principal_amount * time *rate_of_intrest)/100;

//         System.out.println("Intrest for "+ principal_amount + " in " + time +" Years " +" is "+si);


//         total = si + principal_amount;
//         System.out.println("Total Amount : "+ total);


//         sc.close();


//     }
// }







// Write a Java program to calculate the current bill of a consumer. 




import java.util.Scanner;

class Bill{
    public static void main(String args []){



        System.out.println("-----------------------------------------------------------------------------");
        System.out.println("-------------------------CURRENT BILL CALCULATOR-----------------------------");
        System.out.println("-----------------------------------------------------------------------------");


        int N_units , unit_amount ,Total_day , Total_Month ;

        Scanner sc = new Scanner(System.in);

        System.out.print("No Of Units Used Per Day : ");
        N_units = sc.nextInt();

        unit_amount = 5 ;


        System.out.println("One Unit cost : "+ unit_amount);


        Total_day = N_units * unit_amount ;
        System.out.println("Amount per a Day : "+Total_day);

        Total_Month = Total_day * 31 ;

        System.out.println("****************************************************************************");
        System.out.println("Amount per a Month : "+ Total_Month);
        System.out.println("****************************************************************************");



        sc.close();


    }
}