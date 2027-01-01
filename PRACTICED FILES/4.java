// 4. Celsius to Fahrenheit
import java.util.Scanner;

class Fahrenheit{
    public static void main(String[] args){
        int celsius;
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter Celsius : ");
        celsius = sc.nextInt();

   
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;
        System.out.println(fahrenheit);
        sc.close();



    }
}