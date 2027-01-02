import java.util.Scanner;

class Area{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r ;    
        Double pi,area;

        System.out.print("Enter Radius Of Circle : ");
        r = sc.nextInt();
        pi = 3.14;
        area = pi * r * r ;
        System.out.println("Area Of Circle : " + area);


        sc.close();
        
    }
}