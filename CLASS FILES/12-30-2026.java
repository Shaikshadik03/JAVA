// Write a Java program to calculate the total marks and percentage of a student for five subjects. Each subject has a maximum of 100 marks. Subjects are Telugu, English, Math, Science, Social. 

class Student_Result{
    public static void main(String args[]){
        int T = 99 , E = 98 , M = 75 , Sc = 89 , S = 100;
        float Total = T + E + M + Sc + S;
        System.out.println("Total marks are "+Total);

        float Percent = (Total / 500)* 100;
        System.out.println("Percentage of his student is equal to "+Percent+"%");

        
    }
}


