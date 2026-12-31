// 3. Area and perimeter of a rectangle
// ans > We need to take input as area and perimeter, meaning we need to take length and breadth for the rectangle, 
// and then we need to write the formula for area and perimeter. Then we need to print those using `System.out.println`. 

import java.util.Scanner;


class Rectangle{
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter length: ");
        double length = scanner.nextDouble();
        System.out.print("Enter breadth: ");
        double breadth = scanner.nextDouble();
        double area = length * breadth;
        double perimeter = 2*(length +breadth);
        System.out.println("Area of rectangle: " + area);
        System.out.println("Perimeter of rectangle: " + perimeter);
        scanner.close();

    }
}